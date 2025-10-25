package dev.rss.summary.summaryai.exposed.table

import dev.rss.summary.summaryai.entity.BaseLongIdTable
import org.jetbrains.exposed.sql.javatime.datetime

object FeedItemTable : BaseLongIdTable("feed_item") {
    val feed = reference("feed_id", FeedTable).index()
    val guid = varchar("guid", 1000).nullable().uniqueIndex()
    val link = varchar("link", 2000).uniqueIndex()
    val title = varchar("title", 1000)
    val summary = text("summary").nullable()
    val content = text("content")
    val author = varchar("author", 50).nullable()

    val published = datetime("published")
    val isVectorized = bool("is_vectorized").default(false).index()
}
