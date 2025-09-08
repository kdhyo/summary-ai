package dev.rss.summary.summaryai

import dev.rss.summary.summaryai.model.FeedDTO
import org.springframework.http.HttpHeaders
import org.springframework.http.client.reactive.ReactorClientHttpConnector
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import reactor.netty.http.client.HttpClient
import java.time.Duration

@Service
class RssIngestService(
    private val feedRepo: FeedRepository,
) {
    private val webClient: WebClient = WebClient.builder()
        .clientConnector(
            ReactorClientHttpConnector(
                HttpClient.create()
                    .followRedirect(true)
                    .responseTimeout(Duration.ofSeconds(15))
            )
        )
        .defaultHeader(HttpHeaders.USER_AGENT, "rss-bot/1.0 (+https://example)")
        .build()

    fun addOrUpdateFeed(req: FeedDTO): FeedDTO =
        feedRepo.upsertByRssOrUrl(req)
}
