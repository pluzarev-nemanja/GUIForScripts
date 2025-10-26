package com.nemanjapluzarev.presentation.editor.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import com.nemanjapluzarev.presentation.editor.model.HighlightRule
import com.nemanjapluzarev.presentation.editor.model.HighlightRule.Companion.defaultRules
import com.nemanjapluzarev.presentation.editor.model.HighlightRule.Companion.defaultStyles
import com.nemanjapluzarev.presentation.editor.model.KotlinTokenType

fun String.highlightKotlin(
    rules: List<HighlightRule> = defaultRules
): AnnotatedString {
    if (this.isEmpty()) return AnnotatedString("")

    val combined = rules.joinToString(separator = "|") { "(${it.pattern})" }
    val regex = combined.toRegex(RegexOption.MULTILINE)

    val builder = AnnotatedString.Builder()
    var lastIndex = 0

    val matches = regex.findAll(this)
    for (match in matches) {
        val start = match.range.first
        val end = match.range.last + 1

        if (start > lastIndex) {
            builder.append(this.substring(lastIndex, start))
        }

        var matchedRule: HighlightRule? = null
        for (gIndex in 1..rules.size) {
            val group = match.groups[gIndex]
            if (group != null && group.value.isNotEmpty()) {
                matchedRule = rules[gIndex - 1]
                break
            }
        }

        val tokenText = this.substring(start, end)
        val style = matchedRule?.style ?: defaultStyles[KotlinTokenType.DEFAULT] ?: SpanStyle()

        builder.pushStyle(style)
        builder.append(tokenText)
        builder.pop()

        lastIndex = end
    }

    if (lastIndex < this.length) {
        builder.append(this.substring(lastIndex))
    }

    return builder.toAnnotatedString()
}