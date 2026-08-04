package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Book
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.BookWithRental

interface BookRepository {
    fun findAllWithRental(): List<BookWithRental>
    fun findWithRental(id: ULong): BookWithRental?
    fun register(book: Book)
    fun update(book: Book)
    fun delete(book: Book)
}