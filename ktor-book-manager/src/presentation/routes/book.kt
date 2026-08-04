package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.routes

import io.ktor.resources.Resource
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.resources.get
import io.ktor.server.response.respond
import io.ktor.server.routing.Routing
import io.ktor.server.routing.application
import io.ktor.server.routing.get
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service.BookService
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.BookInfo
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.GetBookDetailResponse
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form.GetBookListResponse

@Resource("/book")
class Book{
    @Resource("/list")
    class List(val parent: Book)

    @Resource("/detail/{id}")
    class Detail(val parent: Book, val id: ULong)
}

fun Routing.bookRoutes(){
    val service: BookService by application.dependencies

    get<Book.List>{
        val bookList = service.getList().map(::BookInfo)
        call.respond(GetBookListResponse(bookList))
    }

    get<Book.Detail> { params ->
        val book = service.getDetail(params.id)
        call.respond(GetBookDetailResponse(book))
    }
}