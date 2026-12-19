package com.mohamedrejeb.richeditor.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.mohamedrejeb.richeditor.model.RichTextState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CodeSpanStyleTest {
    private val style = CodeSpanStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = 0.86.em,
        fontFeatureSettings = "\"calt\" 0, \"liga\" 0",
        textColor = Color.Black,
        backgroundColor = Color.Black.copy(alpha = 0.1f),
        strokeColor = Color.Transparent,
        cornerRadius = 4.sp,
        fitBoxToText = true,
    )

    private fun stateWithCode(): RichTextState =
        RichTextState().apply { setHtml("<p>Run <code>python3</code> now</p>") }

    @Test
    fun inlineCodeIsDrawnWithTheProvidedFontSizeAndFeatures() {
        val state = stateWithCode()
        state.config.applyCodeSpanStyle(style)

        val codeStart = state.annotatedString.text.indexOf("python3")
        val code = state.annotatedString.spanStyles.single { it.start == codeStart }.item
        assertEquals(FontFamily.Monospace, code.fontFamily)
        assertEquals(0.86.em, code.fontSize)
        assertEquals("\"calt\" 0, \"liga\" 0", code.fontFeatureSettings)
        assertEquals(Color.Black, code.color)
    }

    @Test
    fun inlineCodeTakesTheProvidedColorsCornerRadiusAndFit() {
        val config = RichTextState().config
        config.applyCodeSpanStyle(style)

        assertEquals(Color.Black.copy(alpha = 0.1f), config.codeSpanBackgroundColor)
        assertEquals(Color.Transparent, config.codeSpanStrokeColor)
        assertEquals(4.sp, config.codeSpanCornerRadius)
        assertTrue(config.codeSpanFitBoxToText)
    }

    @Test
    fun withoutAProvidedStyleInlineCodeKeepsTheLibraryLook() {
        val state = stateWithCode()
        state.config.applyCodeSpanStyle(null)

        assertNull(state.config.codeSpanFontFamily)
        assertEquals(Color.LightGray, state.config.codeSpanStrokeColor)
        assertFalse(state.config.codeSpanFitBoxToText)
        val codeStart = state.annotatedString.text.indexOf("python3")
        val code = state.annotatedString.spanStyles.single { it.start == codeStart }.item
        assertNull(code.fontFamily)
    }

    @Test
    fun theStyleIsOnlyDrawnAndNeverSavedIntoTheHtml() {
        val state = stateWithCode()
        state.config.applyCodeSpanStyle(style)

        val html = state.toHtml()
        assertTrue("<code>python3</code>" in html, html)
        assertFalse("font-family" in html, html)
        assertFalse("font-size" in html, html)
    }
}
