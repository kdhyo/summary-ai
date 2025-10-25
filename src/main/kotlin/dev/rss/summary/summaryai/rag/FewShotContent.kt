package dev.rss.summary.summaryai.rag

object FewShotContent {
    val instruction = """
        사용자의 "카프카 관련 아티클" 요청을 `타이틀`과 `url`만으로 구성된 목록으로 파싱해 응답하라.
        반드시 아래 예시와 동일한 포맷으로만 출력하고, 불릿/설명/추가 텍스트는 포함하지 마라.

        EXAMPLE 1:
        User: 카프카 관련 아티클을 찾아줘
        Expected Output:
        ```
        타이틀: 카프카 기본 개념과 아키텍처 정리
        url: https://example.com/blog/kafka-architecture
        ```

        EXAMPLE 2:
        User: 카프카 스트림즈 상태스토어 관련 글 찾아줘
        Expected Output:
        ```
        타이틀: Kafka Streams 상태스토어 개념과 로컬 상태 관리
        url: https://example.com/blog/kafka-streams-state-store
        타이틀: RocksDB 튜닝으로 상태스토어 성능 끌어올리기
        url: https://example.com/blog/kafka-rocksdb-tuning
        타이틀: 상태스토어 장애 복구 전략과 스탠바이 태스크
        url: https://example.com/blog/kafka-streams-recovery-standby
        ```

        EXAMPLE 3:
        User: 카프카 성능 튜닝 관련 글 모아줘
        Expected Output:
        ```
        타이틀: 배치 사이즈·압축·acks 조합별 TPS 벤치마크
        url: https://example.com/blog/kafka-throughput-bench
        타이틀: 파티션 설계와 키 설계로 스큐 줄이기
        url: https://example.com/blog/kafka-partitioning-strategy
        ```

        Now, respond to the user's query in the same format.
    """.trimIndent()
}

