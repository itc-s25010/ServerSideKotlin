package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.routes

import io.ktor.http.HttpStatusCode
import io.ktor.resources.Resource
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.principal
import io.ktor.server.resources.get
import io.ktor.server.routing.Route
import io.ktor.server.resources.post
import io.ktor.server.response.respond
import io.ktor.server.sessions.clear
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User

@Resource("/login")
class Login

@Resource("/logout")
class Logout

fun Route.userRouts(){
    authenticate("user-login"){
        post<Login>{
            val principal: User = call.principal()
                ?: return@post call.respond(HttpStatusCode.Unauthorized)
            call.sessions.set(principal)
            call.respond(HttpStatusCode.OK)
        }
    }

    get<Logout>{
        call.sessions.clear<User>()
        call.respond(HttpStatusCode.OK)
    }
}