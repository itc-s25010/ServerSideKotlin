package jp.ac.it_college.std.s25010.kotlin.book.manager.application.service

import jp.ac.it_college.std.s25010.kotlin.book.manager.domain.model.Book
import jp.ac.it_college.std.s25010.kotlin.book.manager.domain.repository.BookRepository
import kotlinx.datetime.LocalDate
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AdminBookService(
    private val bookRepository: BookRepository,
){
    @Transactional
    fun register(book: Book){
        bookRepository.findWithRental(book.id)?.let{
            throw IllegalArgumentException("すでに存在する書籍ID: ${book.id}")
        }

        bookRepository.register(book)
    }

    @Transactional
    fun update(bookId: Long, title: String?, author: String?, releaseDate: LocalDate?){
        val bookWithRental = bookRepository.findWithRental(bookId)
            ?:throw IllegalArgumentException("存在しない書籍: $bookId")

        val newBook = bookWithRental.book.let{original ->
            original.copy(
                title = title ?: original.title,
                author = author ?: original.author,
                releaseDate = releaseDate ?: original.releaseDate,
            )

        }
        bookRepository.update(newBook)
    }

    @Transactional
    fun delete(bookId: Long) {
        bookRepository.findWithRental(bookId) ?: throw IllegalArgumentException("存在しない書籍ID: $bookId")
        bookRepository.delete(bookId)
    }
}