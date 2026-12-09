package com.mohamedrejeb.richeditor.parser.html

/**
 * Removes extra spaces from the given input. Because in HTML, extra spaces are ignored as well as new lines.
 *
 * Non-breaking spaces are not collapsed: the writer uses them to protect spaces that were typed on purpose
 * (double, leading and trailing ones). They become normal spaces only after collapsing, because they were
 * typed as normal spaces.
 *
 * @param input the input to remove extra spaces from.
 * @return the input without extra spaces.
 */
internal fun removeHtmlTextExtraSpaces(input: String, trimStart: Boolean = false): String {
    return input
        .replace('\n', ' ')
        .replace("\\s+".toRegex(), " ")
        .let {
            if (trimStart)
                it.trimStart { char -> char == ' ' }
            else
                it
        }
        .replace('\u00A0', ' ')
}

/**
 * HTML inline elements.
 *
 * @see <a href="https://www.w3schools.com/html/html_blocks.asp">HTML blocks</a>
 */
internal val htmlInlineElements = setOf(
    "a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "inline", "input",
    "kbd", "label", "map", "object", "q", "samp", "script", "select", "small", "span", "strong", "sub", "sup",
    "textarea", "time", "tt", "var"
)

/**
 * HTML block elements.
 *
 * @see <a href="https://www.w3schools.com/html/html_blocks.asp">HTML blocks</a>
 */
internal val htmlBlockElements = setOf(
    "address", "article", "aside", "blockquote", "canvas", "dd", "div", "dl", "fieldset", "figcaption",
    "figure", "footer", "form", "h1", "h2", "h3", "h4", "h5", "h6", "header", "hgroup", "hr", "li", "main", "nav",
    "noscript", "ol", "p", "pre", "section", "table", "tfoot", "ul", "video"
)

/**
 * HTML elements that should be skipped.
 */
internal val skippedHtmlElements = setOf(
    "html",
    "head",
    "meta",
    "title",
    "style",
    "script",
    "noscript",
    "link",
    "base",
    "template",
)

internal const val BrElement = "br"