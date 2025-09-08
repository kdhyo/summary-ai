package dev.rss.summary.summaryai.exposed.table

import dev.rss.summary.summaryai.entity.BaseLongIdTable
import org.jetbrains.exposed.sql.javatime.datetime

object FeedItemTable : BaseLongIdTable("feed_items") {
    val guid = varchar("guid", 1000).uniqueIndex()
    val title = varchar("title", 1000).nullable()
    val link = varchar("link", 2000).nullable()
    val summary = text("summary").nullable()
    val content = text("content").nullable()
    val author = varchar("author", 50).nullable()
    val contentHtml = text("content_html").nullable()

    val publishedAt = datetime("published_at").nullable()
}
