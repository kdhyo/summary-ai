package dev.rss.summary.summaryai.model

import java.time.LocalDateTime

data class FeedDTO(
    val id: Long? = null,
    val url: String,
    val rssUrl: String? = null,
    val siteMapUrl: String? = null,
    val title: String? = null,
    val category: String? = null,
    val language: String? = null,
    val active: Boolean = false,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)

data class FeedItemDTO(
    val id: Long? = null,
    val guid: String,
    val title: String? = null,
    val link: String? = null,
    val summary: String? = null,
    val content: String? = null,
    val author: String? = null,
    val contentHtml: String? = null,
    val publishedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)
