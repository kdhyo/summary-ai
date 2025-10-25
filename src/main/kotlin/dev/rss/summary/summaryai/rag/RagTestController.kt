package dev.rss.summary.summaryai.rag

import dev.rss.summary.summaryai.model.FeedItemDto
import dev.rss.summary.summaryai.model.toDto
import dev.rss.summary.summaryai.repository.FeedItemRepository
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class RagTestController(
    private val feedItemRepository: FeedItemRepository,
    private val ragService: RagService,
    private val rssRagService: RssRagService,
) {
    private val logger = KotlinLogging.logger {}
    @GetMapping("/summary/{feedId}")
    fun test(@PathVariable feedId: Long): List<FeedItemDto> {
        return feedItemRepository.findNotVectorizedByFeedId(feedId, 20).map { it.toDto() }
    }

    @GetMapping("/rag")
    fun add() {
//        for (i in 1L..2L) {
//            ragService.addDocument(i)
//        }
            ragService.addDocument(1)

        logger.info { "RAG indexing completed." }
    }

    @GetMapping("rag/chat")
    fun chat(@RequestBody request: ChatRequest): String? {
        return rssRagService.askTechLinks(request.question)
    }

    data class ChatRequest(val question: String)
}
