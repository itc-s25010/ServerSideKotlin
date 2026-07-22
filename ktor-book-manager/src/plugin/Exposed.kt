package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.plugin

import io.ktor.server.application.Application
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.BookTable
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.RentalTable
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.UserTable
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction


fun Application.configureDatabase() {
    val url = environment.config.property("database.url").getString()
    val user = environment.config.property("database.user").getString()
    val password = environment.config.property("database.password").getString()

    Database.connect(
        url = "jdbc:$url",
        user = user,
        password = password
    )
    transaction {
        SchemaUtils.create(BookTable, UserTable, RentalTable)
    }
}