package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.routes

import io.ktor.http.HttpStatusCode
import io.ktor.resources.Resource
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.receive
import io.ktor.server.resources.delete
import io.ktor.server.routing.Route
import io.ktor.server.routing.application
import io.ktor.server.resources.post
import io.ktor.server.resources.put
import io.ktor.server.response.respond
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service.AdminBookService
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Book
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.RegisterBookRequest
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.UpdateBookRequest

@Resource("/admin/book")
class AdminBook {
    @Resource("/register")
    class Register(val parent: AdminBook)

    @Resource("/update")
    class Update(val parent: AdminBook)

    @Resource("/delete/{id}")
    class Delete(val parent: AdminBook, val id: ULong)
}

fun Route.adminBookRoutes() {
    val service: AdminBookService by application.dependencies

    post<AdminBook.Register> {
        val request: RegisterBookRequest = call.receive()
        request.run {
            service.register(
                Book(id, title, author, releaseDate)
            )
        }
        call.respond(HttpStatusCode.OK)
    }

    put<AdminBook.Update> {
        val request: UpdateBookRequest = call.receive()
        request.run {
            service.update(id, title, author, releaseDate)
        }
        call.respond(HttpStatusCode.OK)
    }

    delete<AdminBook.Delete> { params ->
        service.delete(params.id)
        call.respond(HttpStatusCode.OK)
    }
}