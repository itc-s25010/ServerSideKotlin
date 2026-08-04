package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.plugin

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.di.annotations.Property
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.sessions.SessionStorageMemory
import io.ktor.server.sessions.Sessions
import io.ktor.server.sessions.cookie
import io.ktor.server.sessions.maxAge
import io.valkey.JedisPool
import io.valkey.JedisPoolConfig
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User
import kotlin.time.Duration.Companion.hours

fun Application.configureSession(){
    val connection: JedisPool by dependencies
    install(Sessions){
        cookie<User>("book_manager_session", SessionStorageMemory()) {
            cookie.path = "/"
            cookie.maxAge = 1.hours
            cookie.extensions["SameSite"] = "lax"
        }
    }
}

fun createValkeyConnection(
    @Property("valkey.host") host: String,
    @Property("valkey.port") port: Int,
): JedisPool {
    val config = JedisPoolConfig().apply {
        maxTotal = 32
        maxIdle = 32
        minIdle = 16
    }
    return JedisPool(config, host, port)
}