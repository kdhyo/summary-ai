package dev.rss.summary.summaryai.rag

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor
import org.springframework.ai.chat.prompt.PromptTemplate
import org.springframework.ai.vectorstore.SearchRequest
import org.springframework.ai.vectorstore.VectorStore
import org.springframework.stereotype.Service

@Service
class RssRagService(
    private val chatClient: ChatClient,
    private val vectorStore: VectorStore,
    private val promptTemplate: PromptTemplate
) {
    fun askTechLinks(userQuery: String, topK: Int = 10): String {
        // 1. Search for relevant documents
        val searchRequest = SearchRequest.builder()
            .query(userQuery)
            .topK(topK)
            .similarityThreshold(0.4)
            .build()
        val similarDocuments = vectorStore.similaritySearch(searchRequest)

        // 2. If no documents are found, return a specific message.
        if (similarDocuments.isEmpty()) {
            return "관련 정보를 찾을 수 없습니다."
        }


        // 3. Create the context string from the documents
        val context = similarDocuments.joinToString("\n---\n") { doc ->
            val title = doc.metadata["title"] ?: "제목 없음"
            val url = doc.metadata["url"] ?: "URL 없음"
            """
            Title: $title
            URL: $url
            Content: ${doc.text}
            """.trimIndent()
        }

        // 4. Create the prompt and call the AI model
        val prompt = promptTemplate.create(mapOf(
            "query" to userQuery,
            "context" to context
        ))

        chatClient.prompt()
            .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
            .messages()


        return chatClient.prompt(prompt).call().content().orEmpty()
    }
}

