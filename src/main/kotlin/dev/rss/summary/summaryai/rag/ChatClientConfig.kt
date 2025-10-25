package dev.rss.summary.summaryai.rag

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.prompt.PromptTemplate
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.ai.transformer.splitter.TokenTextSplitter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ChatClientConfig {

    @Bean
    fun customPromptTemplate(): PromptTemplate {
        return PromptTemplate(
            """
            {query}

            아래는 참고할 수 있는 관련 글 목록입니다.

            ---
            {context}
            ---

            위 글들의 내용을 바탕으로 질문에 대해 답변해주세요.

            규칙:
            1. 각 글의 내용과 함께 반드시 URL을 포함하여 답변해주세요.
            2LAGU 규칙:
            1. 각 글의 내용과 함께 반드시 URL을 포함하여 답변해주세요.
            2. 답변은 각 글을 구분하여 명확하게 나열해주세요.
            3. 만약 참고할 글이 없다면, "관련 정보를 찾을 수 없습니다."라고 답변해주세요.
            4. 글의 제목(title)과 URL, 그리고 내용을 요약해서 보여주세요. 형식은 "Title: [제목]
URL: [URL]
Summary: [내용 요약]" 와 같이 해주세요.
            """
        )
    }

    @Bean
    fun chatClient(
        chatModel: OllamaChatModel
    ): ChatClient {
        return ChatClient.builder(chatModel).build()
    }

    @Bean
    fun textSplitter(): TokenTextSplitter {
        return TokenTextSplitter()
    }
}
