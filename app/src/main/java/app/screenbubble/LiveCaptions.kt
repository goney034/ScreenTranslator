package app.screenbubble

/** Pure helpers for the live subtitle mode (no Android classes, so they are unit-testable). */

/** Vertical band (top, bottom in px) where YouTube draws captions. */
internal fun captionBand(width: Int, height: Int, density: Float): Pair<Int, Int> =
    if (width > height) {
        (height * 0.55f).toInt() to height // fullscreen: captions sit at the bottom
    } else {
        // portrait: 16:9 player under the status bar
        // shortcut: assumes the standard YouTube layout; add a draggable region if other players are needed
        0 to minOf(height, (48 * density).toInt() + width * 9 / 16)
    }

/** Keeps the last two text-like OCR lines (captions are the lowest text in the band). */
internal fun cleanCaption(lines: List<String>): String =
    lines.map { it.trim() }
        .filter { line -> line.count { it.isLetter() } >= 2 }
        .takeLast(2)
        .joinToString(" ")

private fun normalize(s: String) = s.lowercase().filter { it.isLetterOrDigit() }

/** False for empty text, OCR punctuation jitter, or a caption that only lost words. */
internal fun isNewCaption(previous: String, current: String): Boolean {
    val now = normalize(current)
    return now.length >= 2 && !normalize(previous).contains(now)
}

internal fun captionPrompt(previous: String, previousFa: String, current: String): String = """
You translate live English YouTube auto-captions into Persian (Farsi).
The captions roll: the current text may repeat words of the previous one and may stop mid-sentence.
Translate the meaning of the current text into natural spoken Persian (محاوره‌ای) with Persian word order and correct نیم‌فاصله.
Fix obvious speech-recognition mistakes from context. Keep product names and code terms in English. Do not repeat what the previous translation already said.
Reply with the Persian subtitle only, at most two short lines.
Previous English: $previous
Previous Persian: $previousFa
Current English: $current
""".trim()
