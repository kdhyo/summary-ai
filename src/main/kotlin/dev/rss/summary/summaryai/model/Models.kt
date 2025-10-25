package dev.rss.summary.summaryai.model

import dev.rss.summary.summaryai.entity.idValue
import dev.rss.summary.summaryai.exposed.entity.FeedItem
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

data class FeedItemDto(
    val id: Long,
    val feedId: Long,
    val guid: String?,
    val link: String,
    val title: String?,
    val summary: String?,
    val content: String?,
    val author: String?,
    val published: LocalDateTime?,
    val isVectorized: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)

fun FeedItem.toDto() = FeedItemDto(
    id = idValue,
    feedId = feed.value,
    guid = guid,
    link = link,
    title = title,
    summary = summary,
    content = content,
    author = author,
    published = published,
    isVectorized = isVectorized,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
