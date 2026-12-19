package com.mohamedrejeb.richeditor.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.TextUnit
import com.mohamedrejeb.richeditor.paragraph.type.OrderedListStyleType
import com.mohamedrejeb.richeditor.paragraph.type.UnorderedListStyleType

public class RichTextConfig internal constructor(
    private val updateText: () -> Unit,
) {
    public var linkColor: Color = Color.Blue
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    public var linkTextDecoration: TextDecoration = TextDecoration.Underline
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    public var codeSpanColor: Color = Color.Unspecified
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    public var codeSpanBackgroundColor: Color = Color.Transparent
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    public var codeSpanStrokeColor: Color = Color.LightGray
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /** Font of inline code. `null` keeps the surrounding text's font. */
    public var codeSpanFontFamily: FontFamily? = null
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /** Size of inline code, usually in `em` so it follows the surrounding text. Unspecified keeps its size. */
    public var codeSpanFontSize: TextUnit = TextUnit.Unspecified
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /** CSS-style font features of inline code, for example `"calt" 0` to keep `--` as two dashes. */
    public var codeSpanFontFeatureSettings: String? = null
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * `true` fits the box behind inline code to the code text instead of the whole line height, so boxes on
     * neighbouring lines do not touch when the line spacing is generous.
     */
    public var codeSpanFitBoxToText: Boolean = false
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /** Corner radius of the box behind inline code. Unspecified keeps the span's own radius. */
    public var codeSpanCornerRadius: TextUnit = TextUnit.Unspecified
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The indent for ordered lists.
     */
    public var orderedListIndent: Int = DefaultListIndent
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The indent for unordered lists.
     */
    public var unorderedListIndent: Int = DefaultListIndent
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The indent for both ordered and unordered lists.
     *
     * This property is a shortcut for setting both [orderedListIndent] and [unorderedListIndent].
     */
    public var listIndent: Int = DefaultListIndent
        get() {
            if (orderedListIndent == unorderedListIndent)
                field = orderedListIndent

            return field
        }
        set(value) {
            field = value
            orderedListIndent = value
            unorderedListIndent = value
        }

    /**
     * The prefixes for unordered lists items.
     *
     * The prefixes are used in order if the list is nested.
     *
     * For example, if the list is nested twice, the first prefix is used for the first level,
     * the second prefix is used for the second level, and so on.
     *
     * If the list is nested more than the number of prefixes, the last prefix is used.
     *
     * The default prefixes are `•`, `◦`, and `▪`.
     */
    public var unorderedListStyleType: UnorderedListStyleType = DefaultUnorderedListStyleType
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    public var orderedListStyleType: OrderedListStyleType = DefaultOrderedListStyleType
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The line height for ordered lists.
     */
    public var orderedListLineHeight: TextUnit = DefaultListLineHeight
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The line height for unordered lists.
     */
    public var unorderedListLineHeight: TextUnit = DefaultListLineHeight
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The line height for both ordered and unordered lists.
     *
     * This property is a shortcut for setting both [orderedListLineHeight] and [unorderedListLineHeight].
     */
    public var listLineHeight: TextUnit = DefaultListLineHeight
        get() {
            if (orderedListLineHeight == unorderedListLineHeight)
                field = orderedListLineHeight

            return field
        }
        set(value) {
            field = value
            orderedListLineHeight = value
            unorderedListLineHeight = value
        }

    /**
     * The line height style for ordered lists.
     */
    public var orderedListLineHeightStyle: LineHeightStyle? = DefaultListLineHeightStyle
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The line height style for unordered lists.
     */
    public var unorderedListLineHeightStyle: LineHeightStyle? = DefaultListLineHeightStyle
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * The line height style for both ordered and unordered lists.
     *
     * This property is a shortcut for setting both [orderedListLineHeightStyle] and [unorderedListLineHeightStyle].
     */
    public var listLineHeightStyle: LineHeightStyle? = DefaultListLineHeightStyle
        get() {
            if (orderedListLineHeightStyle == unorderedListLineHeightStyle)
                field = orderedListLineHeightStyle

            return field
        }
        set(value) {
            field = value
            orderedListLineHeightStyle = value
            unorderedListLineHeightStyle = value
        }

    /**
     * The spacing between consecutive list items.
     */
    public var listItemSpacing: TextUnit = DefaultListItemSpacing
        set(value) {
            if (field == value) return
            field = value
            updateText()
        }

    /**
     * Whether to preserve the style when the line is empty.
     * The line can be empty when the user deletes all the characters
     * or when the user presses `enter` to create a new line.
     *
     * Default is `true`.
     */
    public var preserveStyleOnEmptyLine: Boolean = true

    /**
     * Whether to exit the list when pressing Enter on an empty list item.
     * When true, pressing Enter on an empty list item will convert it to a normal paragraph.
     * When false, pressing Enter on an empty list item will create a new list item.
     *
     * Default is `true`.
     */
    public var exitListOnEmptyItem: Boolean = true
}

internal const val DefaultListIndent = 38

internal val DefaultListLineHeight: TextUnit = TextUnit.Unspecified

internal val DefaultListItemSpacing: TextUnit = TextUnit.Unspecified

internal val DefaultListLineHeightStyle: LineHeightStyle =
    LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = LineHeightStyle.Trim.None,
    )

internal val DefaultUnorderedListStyleType =
    UnorderedListStyleType.from("•", "◦", "▪")

internal val DefaultOrderedListStyleType: OrderedListStyleType =
    OrderedListStyleType.Multiple(
        OrderedListStyleType.Decimal,
        OrderedListStyleType.LowerRoman,
        OrderedListStyleType.LowerAlpha,
    )
