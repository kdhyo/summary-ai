package dev.rss.summary.summaryai.repository

import dev.rss.summary.summaryai.exposed.entity.Feed
import dev.rss.summary.summaryai.exposed.table.FeedTable
import dev.rss.summary.summaryai.model.FeedDTO
import org.jetbrains.exposed.sql.insertAndGetId
import org.jetbrains.exposed.sql.update
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class FeedRepository {

    @Transactional
    fun upsertByRssOrUrl(feedDTO: FeedDTO): FeedDTO {
        val feed = Feed.find { FeedTable.siteUrl eq feedDTO.url }.singleOrNull()

        if (feed != null) {
            // update
            val update = FeedTable.update({ FeedTable.id eq feed.id }) {
                it[siteUrl] = feedDTO.url
                it[rssUrl] = feedDTO.rssUrl!!
                it[siteMapUrl] = feedDTO.siteMapUrl!!
                it[title] = feedDTO.title!!
                it[category] = feedDTO.category!!
                it[language] = feedDTO.language!!
                it[active] = feedDTO.active
            }
            return Feed.findById(feed.id)!!.toModel()
        }

        // insert
        val id = FeedTable.insertAndGetId {
            it[siteUrl] = feedDTO.url
            it[rssUrl] = feedDTO.rssUrl!!
            it[siteMapUrl] = feedDTO.siteMapUrl!!
            it[title] = feedDTO.title!!
            it[category] = feedDTO.category!!
            it[language] = feedDTO.language!!
            it[active] = feedDTO.active
        }

        return Feed.findById(id)!!.toModel()
    }

    private fun Feed.toModel(): FeedDTO {
        return FeedDTO(
            id = this.id.value,
            url = this.url,
            rssUrl = this.rssUrl,
            siteMapUrl = this.siteMapUrl,
            title = this.title,
            category = this.category,
            language = this.language,
            active = this.active,
            createdAt = this.createdAt,
            updatedAt = this.updatedAt
        )
    }
}
