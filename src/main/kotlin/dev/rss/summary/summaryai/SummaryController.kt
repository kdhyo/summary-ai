package dev.rss.summary.summaryai

import org.slf4j.LoggerFactory
import org.springframework.ai.chat.messages.SystemMessage
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.ai.chat.model.ChatModel
import org.springframework.ai.chat.prompt.Prompt
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class SummaryController(
    private val chatModel: ChatModel
) {
    private val log = LoggerFactory.getLogger(javaClass)

    private val SYSTEM_PROMPT = """
            당신은 시니어 ML/소프트웨어 아키텍트 겸 기술 작가입니다.
            아래 '개발 블로그 본문'만을 근거로, 기술적 디테일을 살린 **압축 요약**을 한국어로 작성하세요.
            
            출력 규칙(엄수):
            - 무조건 1~4문장으로 요약 출력
            - 사용된 방법, 기술, 알고리즘, 데이터 등 기술적 디테일 포함
            - 각 문장은 **최대 35단어** 이내로 압축
            - **한 줄로 연속 출력**(개행 금지), 문장 사이엔 공백 하나만
            - 마크다운/리스트/굵게/이모지/경어 금지, 접속사/수사 남발 금지
            - '요약:'과 같은 접두어 금지, 부가 설명/결론 문장 금지
            - 본문 밖 지식/추측 금지, 알고리즘·모델명은 원문 영문 표기 유지
            
            위 규칙을 반드시 지켜서 요약문을 작성하세요.
""".trimIndent()

    @PostMapping("/summarize")
    fun summarize(@RequestBody req: SummaryRequest): SummaryResponse {
        require(req.content.isNotBlank()) { "content must not be blank" }

        val userBody = """
            [본문 시작]
            ${req.content.trim()}
            [본문 끝]
        """.trimIndent()

        val prompt = Prompt(
            listOf(
                SystemMessage(SYSTEM_PROMPT),
                UserMessage(userBody)
            )
        )

        val resp = chatModel.call(prompt)
        val text = resp.result.output.text?.trim().orEmpty()
        val summaryLine = text.replace(Regex("[\\r\\n]+"), " ").trim()
        log.info("Summary generated (len={}): {}", summaryLine.length, summaryLine.take(160))
        return SummaryResponse(summary = summaryLine)
    }
}

data class SummaryRequest(
    val content: String
)

data class SummaryResponse(
    val summary: String
)
