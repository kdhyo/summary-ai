package dev.rss.summary.summaryai.repository

import dev.rss.summary.summaryai.exposed.entity.FeedItem
import dev.rss.summary.summaryai.exposed.table.FeedItemTable
import dev.rss.summary.summaryai.exposed.table.FeedTable
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.update
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class FeedItemRepository {
    @Transactional
    fun findNotVectorizedByFeedId(feedId: Long, limit: Int): List<FeedItem> {
        val resultRows = FeedItemTable.selectAll()
            .where { (FeedItemTable.feed eq feedId) and (FeedItemTable.isVectorized eq false) }
            .limit(limit)

        return FeedItem.wrapRows(resultRows).toList()
    }

    @Transactional
    fun markVectorized(ids: Set<Long>) {
        if (ids.isEmpty()) return

        FeedItemTable.update({ FeedItemTable.id inList ids }) {
            it[isVectorized] = true
        }
    }

    data class FeedItemJoinDTO(
        val id: Long,
        val feedId: Long,
        val title: String,
        val link: String,
        val content: String,
        val published: java.time.LocalDateTime,
        val url: String,
        val company: String,
        val feedCategory: String,
        val language: String
    )

    @Transactional
    fun findNotVectorizedByFeedIdJoined(feedId: Long, limit: Int): List<FeedItemJoinDTO> {
        return (FeedItemTable innerJoin FeedTable)
            .select(
                FeedItemTable.id, FeedItemTable.feed, FeedItemTable.title, FeedItemTable.link,
                FeedItemTable.content, FeedItemTable.published,
                FeedTable.siteUrl, FeedTable.title, FeedTable.category, FeedTable.language
            )
            .where {
                (FeedItemTable.feed eq feedId) and (FeedItemTable.isVectorized eq false)
            }
            .orderBy(FeedItemTable.id, SortOrder.DESC)
            .limit(limit)
            .map { row ->
                FeedItemJoinDTO(
                    id = row[FeedItemTable.id].value,
                    feedId = row[FeedItemTable.feed].value,
                    title = row[FeedItemTable.title],
                    link = row[FeedItemTable.link],
                    content = row[FeedItemTable.content],
                    published = row[FeedItemTable.published],
                    url = row[FeedTable.siteUrl],
                    company = row[FeedTable.title],
                    feedCategory = row[FeedTable.category],
                    language = row[FeedTable.language],
                )
            }
    }
}
