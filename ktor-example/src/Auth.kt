package jp.ac.it_college.std.s25010.kotlin.ktor.example

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.UserIdPrincipal
import io.ktor.server.auth.basic

fun Application.configureAuth() {
    install(Authentication) {
        basic("auth-basic") {
            realm = "BASIC Authentication example"
            validate { credentials ->
                if (credentials.name == "user" && credentials.password == "password") {
                    UserIdPrincipal(credentials.name)
                }else{
                    null
                }
            }
        }
    }
}