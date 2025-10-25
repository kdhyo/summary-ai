package dev.rss.summary.summaryai.rag

import dev.rss.summary.summaryai.repository.FeedItemRepository
import io.github.oshai.kotlinlogging.KotlinLogging
import org.jsoup.Jsoup
import org.springframework.ai.document.Document
import org.springframework.ai.transformer.splitter.TokenTextSplitter
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.net.URI

@Service
@Transactional
class RagService(
    private val feedItemRepository: FeedItemRepository,
    private val textSplitter: TokenTextSplitter,
    private val vectorStore: VectorStore,
) {
    private val logger = KotlinLogging.logger {}

    companion object {
        private const val BATCH_SIZE = 50
    }

    fun addDocument(feedId: Long) {
        while (true) {
            val items = feedItemRepository.findNotVectorizedByFeedIdJoined(feedId, BATCH_SIZE)
            if (items.isEmpty()) break

            val successIds = mutableSetOf<Long>()

            items.forEach { item ->
                try {
                    val plain = normalizeContent(item.content)
                    if (plain.isBlank()) {
                        logger.info { "${"Skip empty content: id={}"} ${item.id}" }
                        successIds += item.id
                        return@forEach
                    }

                    val domain = runCatching { URI(item.link).host?.lowercase()?.removePrefix("www.") }.getOrNull().orEmpty()
                    val publisher = item.company.trim()
                    val publishedAt = item.published.toEpochSecond(java.time.ZoneOffset.UTC)

                    val metadata = mapOf(
                        "feedId" to item.feedId,
                        "feedItemId" to item.id,
                        "title" to item.title,
                        "url" to item.link,
                        "publishedAt" to publishedAt,
                        "feedUrl" to item.url,
                        "company" to publisher,
                        "domain" to domain,
                        "feedCategory" to item.feedCategory,
                        "language" to item.language,
                    )

                    val document = Document(plain, metadata)

                    val splitter: List<Document> = textSplitter.apply(listOf(document))

                    vectorStore.add(splitter)

                    successIds += item.id
                } catch (e: Exception) {
                    logger.warn { "${"Vectorize failed. id={} url={} msg={}"} ${arrayOf<Any?>(item.id, item.link, e.message, e)}" }
                }

            }

            if (successIds.isNotEmpty()) {
                feedItemRepository.markVectorized(successIds)
            }
        }
    }

    private fun normalizeContent(htmlOrText: String): String {
        val text = Jsoup.parse(htmlOrText).text()
        return text.replace(Regex("\\s+"), " ").trim()
    }
}
