package dev.rss.summary.summaryai.entity

import org.jetbrains.exposed.dao.EntityChangeType
import org.jetbrains.exposed.dao.EntityHook
import org.jetbrains.exposed.dao.LongEntity
import org.jetbrains.exposed.dao.LongEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import org.jetbrains.exposed.dao.id.LongIdTable
import org.jetbrains.exposed.dao.toEntity
import org.jetbrains.exposed.sql.javatime.datetime
import java.time.LocalDateTime
import java.time.ZoneId

fun currentUtc(): LocalDateTime = LocalDateTime.now(ZoneId.of("UTC"))

abstract class BaseLongIdTable(name: String) : LongIdTable(name) {
    val createdAt = datetime("created_at").default(currentUtc())
    val updatedAt = datetime("updated_at").default(currentUtc())
}

abstract class BaseLongEntity(id: EntityID<Long>, table: BaseLongIdTable) : LongEntity(id) {
    val createdAt by table.createdAt
    var updatedAt by table.updatedAt
}

abstract class BaseLongEntityClass<E : BaseLongEntity>(table: BaseLongIdTable) : LongEntityClass<E>(table) {
    init {
        EntityHook.subscribe { action ->
            if (action.changeType == EntityChangeType.Updated) {
                try {
                    action.toEntity(this)?.updatedAt = currentUtc()
                } catch (e: Exception) {
                    // 무시, 예를 들어 id로 조회했을 때 등
                }
            }
        }
    }
}

val BaseLongEntity.idValue: Long
    get() = this.id.value
