package com.mohamedrejeb.richeditor.ui

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import com.mohamedrejeb.richeditor.model.RichTextConfig

/**
 * How inline code (`<code>`) looks in every rich text below a [LocalCodeSpanStyle] provider.
 *
 * The app sets it once, for example per theme, instead of configuring each [RichTextConfig]. It is applied at
 * render time only: the stored HTML keeps a plain `<code>` tag.
 *
 * The box behind the code is drawn, not laid out: it cannot push the neighbouring words away, so keep its
 * padding small.
 */
@Immutable
public data class CodeSpanStyle(
    val fontFamily: FontFamily? = null,
    /** Usually in `em`, so the code follows the size of the text around it. */
    val fontSize: TextUnit = TextUnit.Unspecified,
    /** CSS-style font features, for example `"calt" 0` so a ligature font keeps `--` as two dashes. */
    val fontFeatureSettings: String? = null,
    val textColor: Color = Color.Unspecified,
    val backgroundColor: Color = Color.Transparent,
    val strokeColor: Color = Color.LightGray,
    val cornerRadius: TextUnit = TextUnit.Unspecified,
    /** `true` fits the box to the code text instead of the whole line height. */
    val fitBoxToText: Boolean = false,
)

/** `null` (the default) keeps the library's own look: an outlined box in the text's font. */
public val LocalCodeSpanStyle: ProvidableCompositionLocal<CodeSpanStyle?> =
    staticCompositionLocalOf { null }

/** Copies [style] into this config; `null` leaves the config as it is. */
internal fun RichTextConfig.applyCodeSpanStyle(style: CodeSpanStyle?) {
    if (style == null) return
    codeSpanFontFamily = style.fontFamily
    codeSpanFontSize = style.fontSize
    codeSpanFontFeatureSettings = style.fontFeatureSettings
    codeSpanColor = style.textColor
    codeSpanBackgroundColor = style.backgroundColor
    codeSpanStrokeColor = style.strokeColor
    codeSpanCornerRadius = style.cornerRadius
    codeSpanFitBoxToText = style.fitBoxToText
}
