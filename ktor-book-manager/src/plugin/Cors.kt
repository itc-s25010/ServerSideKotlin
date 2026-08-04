package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.plugin

import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.cors.routing.CORS

fun Application.configureCors() {
    install(CORS) {
        // 許可する HTTPメソッド(GET/POST以外に追加したいもの)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowMethod(HttpMethod.Options)

        // 許可する HTTPヘッダー
        allowHeader(HttpHeaders.ContentType)

        // 許可するオリジン
        allowHost("localhost:8081")
        allowHost("127.0.0.1:8081")

        // Cookie の許可
        allowCredentials = true
    }
}