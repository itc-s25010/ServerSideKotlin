package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.routes

import io.ktor.http.HttpStatusCode
import io.ktor.resources.Resource
import io.ktor.server.auth.principal
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.receive
import io.ktor.server.resources.delete
import io.ktor.server.resources.post
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.application
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service.RentalService
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.RentalStartRequest

@Resource("/rental")
class Rental {
    @Resource("/start")
    class Start(val parent: Rental)

    @Resource("/end/{id}")
    class End(val parent: Rental, val id: ULong)
}

fun Route.rentalRoutes() {
    val service: RentalService by application.dependencies

    post<Rental.Start> {
        val request: RentalStartRequest = call.receive()
        val user: User = call.principal()
            ?: return@post call.respond(HttpStatusCode.Unauthorized)

        service.startRental(request.bookId, user.id)
        call.respond(HttpStatusCode.OK)
    }

    delete<Rental.End> { params ->
        val bookId = params.id
        val user: User = call.principal()
            ?: return@delete call.respond(HttpStatusCode.Unauthorized)

        service.endRental(bookId, user.id)
        call.respond(HttpStatusCode.OK)
    }
}