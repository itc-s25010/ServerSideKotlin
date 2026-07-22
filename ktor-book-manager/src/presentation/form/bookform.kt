package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.BookWithRental
import kotlinx.serialization.Serializable

@Serializable
data class GetBookListResponse(val bookList: List<BookInfo>)

@Serializable
data class BookInfo(
    val id: ULong,
    val title: String,
    val author: String,
    val isRental: Boolean
) {
    constructor(model: BookWithRental) : this(
        id = model.book.id.toULong(),
        title = model.book.title,
        author = model.book.author,
        isRental = model.isRental
    )
}