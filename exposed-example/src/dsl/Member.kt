package dsl

import org.jetbrains.exposed.v1.core.Table

object Member : Table(name = "member") {
    val id = integer(name = "id").autoIncrement()
    val name = varchar("name", 32)
}