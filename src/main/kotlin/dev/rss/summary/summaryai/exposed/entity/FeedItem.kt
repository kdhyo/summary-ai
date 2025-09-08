package dev.rss.summary.summaryai.exposed.entity

import dev.rss.summary.summaryai.entity.BaseLongEntity
import dev.rss.summary.summaryai.entity.BaseLongEntityClass
import dev.rss.summary.summaryai.exposed.table.FeedItemTable
import org.jetbrains.exposed.dao.id.EntityID

class FeedItem(id: EntityID<Long>) : BaseLongEntity(id, FeedItemTable) {
    companion object : BaseLongEntityClass<FeedItem>(FeedItemTable)

    val guid by FeedItemTable.guid
    val title by FeedItemTable.title
    val link by FeedItemTable.link
    val summary by FeedItemTable.summary
    val content by FeedItemTable.content
    val author by FeedItemTable.author
    val contentHtml by FeedItemTable.contentHtml

    val publishedAt by FeedItemTable.publishedAt
}
