package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.plugin

import de.mkammerer.argon2.Argon2Factory
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.plugins.di.*
import io.ktor.server.response.*
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service.UserService
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.RoleType
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User

fun Application.configureAuthentication() {
    val service: UserService by dependencies
    val argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id)

    install(Authentication) {
        // ログインに関する設定
        form("user-login") {
            userParamName = "email"
            passwordParamName = "pass"

            validate { credentials ->
                val user = service.findByEmail(credentials.name)
                user?.let {
                    if (argon2.verify(it.password, credentials.password.toCharArray())) {
                        it
                    } else {
                        null
                    }
                }
            }

            challenge { call.respond(HttpStatusCode.Unauthorized) }
        }

        // ログイン済みかどうかの認証設定
        session<User>("user-session") {
            validate { credentials -> credentials }
            challenge { call.respond(HttpStatusCode.Unauthorized) }
        }

        // ログイン済みで 'ADMIN' ロールかどうかの認証設定
        session<User>("admin-session") {
            validate { credentials ->
                credentials.takeIf { it.roleType == RoleType.ADMIN }
            }

            challenge { call.respond(HttpStatusCode.Forbidden) }
        }
    }
}