package dsl

import dsl.Member.id
import org.jetbrains.exposed.v1.core.StdOutSqlLogger
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

fun main() {
    Database.connect(
        url = "jdbc:postgresql://127.0.0.1:5432/exposed_example",
        driver = "org.postgresql.Driver",
        user = "exposed",
        password = "kotlin+exposed"
    )

    transaction {
        addLogger(StdOutSqlLogger)

        SchemaUtils.create(Member)

        val id = Member.insert {
            it[name] = "Kotlin"
        } get Member.id
        println("Inserted id:$id")
    }

    val member = Member.selectAll()
        .where { Member.id eq id }
        .single()
    println("id: ${member[Member.id]}")
    println("name: ${member[Member.name]}")
}