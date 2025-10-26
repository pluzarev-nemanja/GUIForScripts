package com.nemanjapluzarev.presentation.editor.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight

data class HighlightRule(
    val type: KotlinTokenType,
    val pattern: Regex,
    val style: SpanStyle
) {
    companion object {
        val defaultStyles: Map<KotlinTokenType, SpanStyle> = mapOf(
            KotlinTokenType.KEYWORD to SpanStyle(
                color = Color(0xFFBB86FC),
                fontWeight = FontWeight.Bold
            ),
            KotlinTokenType.STRING to SpanStyle(color = Color(0xFF98C379)),
            KotlinTokenType.TRIPLE_STRING to SpanStyle(color = Color(0xFF98C379)),
            KotlinTokenType.NUMBER to SpanStyle(color = Color(0xFFE5C07B)),
            KotlinTokenType.LINE_COMMENT to SpanStyle(
                color = Color(0xFF5C6370),
                fontWeight = FontWeight.Normal
            ),
            KotlinTokenType.BLOCK_COMMENT to SpanStyle(color = Color(0xFF5C6370)),
            KotlinTokenType.ANNOTATION to SpanStyle(color = Color(0xFF61AFEF)),
            KotlinTokenType.TYPE to SpanStyle(color = Color(0xFF56B6C2)),
            KotlinTokenType.IDENTIFIER to SpanStyle(color = Color.Unspecified),
            KotlinTokenType.DEFAULT to SpanStyle(color = Color.Unspecified)
        )
        val defaultRules: List<HighlightRule> = listOf(
            HighlightRule(
                KotlinTokenType.TRIPLE_STRING,
                "\"\"\"[\\s\\S]*?\"\"\"".toRegex(),
                defaultStyles[KotlinTokenType.TRIPLE_STRING]!!
            ),
            HighlightRule(
                KotlinTokenType.STRING,
                "\"(?:\\\\.|[^\"\\\\])*\"".toRegex(),
                defaultStyles[KotlinTokenType.STRING]!!
            ),
            HighlightRule(
                KotlinTokenType.BLOCK_COMMENT,
                "/\\*[\\s\\S]*?\\*/".toRegex(),
                defaultStyles[KotlinTokenType.BLOCK_COMMENT]!!
            ),
            HighlightRule(
                KotlinTokenType.LINE_COMMENT,
                "//.*?$".toRegex(),
                defaultStyles[KotlinTokenType.LINE_COMMENT]!!
            ),
            HighlightRule(
                KotlinTokenType.ANNOTATION,
                "@[A-Za-z_][A-Za-z0-9_]*".toRegex(),
                defaultStyles[KotlinTokenType.ANNOTATION]!!
            ),
            HighlightRule(
                KotlinTokenType.KEYWORD,
                "\\b(?:fun|val|var|if|else|for|when|return|class|interface|object|import|package|private|public|protected|internal|abstract|sealed|data|inline|lateinit|override|const|suspend|enum)\\b".toRegex(),
                defaultStyles[KotlinTokenType.KEYWORD]!!
            ),
            HighlightRule(
                KotlinTokenType.NUMBER,
                "\\b\\d+(?:\\.\\d+)?\\b".toRegex(),
                defaultStyles[KotlinTokenType.NUMBER]!!
            ),
            HighlightRule(
                KotlinTokenType.TYPE,
                "\\b[A-Z][A-Za-z0-9_]*\\b".toRegex(),
                defaultStyles[KotlinTokenType.TYPE]!!
            ),
            HighlightRule(
                KotlinTokenType.IDENTIFIER,
                "\\b[a-zA-Z_][A-Za-z0-9_]*\\b".toRegex(),
                defaultStyles[KotlinTokenType.IDENTIFIER] ?: SpanStyle(color = Color.Unspecified)
            )
        )
    }
}
