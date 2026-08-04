package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Book
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.BookRepository
import kotlinx.datetime.LocalDate

class AdminBookService(
    private val repository: BookRepository
) {
    fun register(book: Book) {
        repository.findWithRental(book.id)?.let {
            throw IllegalArgumentException("すでに存在する書籍ID: ${book.id}")
        }
        repository.register(book)
    }

    fun update(id: ULong, title: String?, author: String?, releaseDate: LocalDate?) {
        val bookWithRental = repository.findWithRental(id)
            ?: throw IllegalArgumentException("存在しない書籍ID: $id")
        val newBook = bookWithRental.book.let { original ->
            original.copy(
                title = title ?: original.title,
                author = author ?: original.author,
                releaseDate = releaseDate ?: original.releaseDate
            )
        }
        repository.update(newBook)
    }

    fun delete(id: ULong) {
        val bookWithRental = repository.findWithRental(id)
            ?: throw IllegalArgumentException("存在しない書籍ID: $id")
        repository.delete(bookWithRental.book)
    }
}