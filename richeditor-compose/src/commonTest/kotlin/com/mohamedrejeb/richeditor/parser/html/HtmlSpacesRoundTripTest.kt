package com.mohamedrejeb.richeditor.parser.html

import com.mohamedrejeb.richeditor.model.RichTextState
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Spaces a student typed must survive saving (toHtml) and loading (setHtml). HTML collapses runs of spaces
 * and drops leading ones, so the writer protects the significant ones as &nbsp; and the reader turns them
 * back into normal spaces.
 */
class HtmlSpacesRoundTripTest {

    private fun roundTrip(text: String): String {
        val html = RichTextState().apply { setText(text) }.toHtml()
        return RichTextState().setHtml(html).annotatedString.text
    }

    @Test
    fun `a double space survives`() = assertEquals("a  b", roundTrip("a  b"))

    @Test
    fun `a run of spaces survives`() = assertEquals("a     b", roundTrip("a     b"))

    @Test
    fun `a leading space survives`() = assertEquals(" abc", roundTrip(" abc"))

    @Test
    fun `trailing spaces survive`() = assertEquals("abc  ", roundTrip("abc  "))

    @Test
    fun `spaces read back as normal spaces, not non-breaking ones`() =
        assertEquals("a  b".toList(), roundTrip("a  b").toList())

    @Test
    fun `single spaces stay plain in the saved HTML`() {
        val html = RichTextState().apply { setText("one two three") }.toHtml()
        assertEquals("<p>one two three</p>", html)
    }

    @Test
    fun `a double space across a bold boundary survives`() {
        val state = RichTextState().setHtml("<p>a <b>&nbsp;b</b></p>")
        val back = RichTextState().setHtml(state.toHtml())
        assertEquals("a  b", back.annotatedString.text)
    }

    @Test
    fun `every paragraph keeps its own spaces`() {
        val original = RichTextState().apply { setText(" first  line\n  second") }
        val back = RichTextState().setHtml(original.toHtml())
        assertEquals(2, back.richParagraphList.size)
        assertEquals(original.annotatedString.text, back.annotatedString.text)
    }

    @Test
    fun `formatting whitespace in hand-written HTML is still ignored`() {
        val state = RichTextState().setHtml("<p>\n    Hello\n    world\n</p>")
        assertEquals("Hello world", state.annotatedString.text.trim())
    }
}
