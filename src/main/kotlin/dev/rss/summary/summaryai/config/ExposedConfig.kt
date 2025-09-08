package dev.rss.summary.summaryai.config

import dev.rss.summary.summaryai.exposed.table.FeedItemTable
import dev.rss.summary.summaryai.exposed.table.FeedTable
import org.jetbrains.exposed.spring.SpringTransactionManager
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.transactions.transactionManager
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.transaction.annotation.EnableTransactionManagement
import java.sql.Connection
import javax.sql.DataSource

@Configuration
@EnableTransactionManagement
class ExposedConfig {
    @Bean
    fun database(dataSource: DataSource): Database {
        val db = Database.connect(dataSource)
        db.transactionManager.defaultIsolationLevel = Connection.TRANSACTION_SERIALIZABLE
        return db
    }

    @Bean(name = ["transactionManager"])
    @Primary
    fun exposedTransactionManager(dataSource: DataSource): SpringTransactionManager {
        return SpringTransactionManager(dataSource)
    }

    @Bean
    fun initSchema(database: Database) = ApplicationRunner {
        transaction(database) {
            SchemaUtils.create(FeedTable, FeedItemTable)
        }
    }
}
