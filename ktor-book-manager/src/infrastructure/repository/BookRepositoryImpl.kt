package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Book
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.BookWithRental
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Rental
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.BookRepository
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.BookEntity
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class BookRepositoryImpl : BookRepository {
    override fun findAllWithRental(): List<BookWithRental> {
        return transaction {
            BookEntity.all().map(::toBookWithRental)
        }
    }

    private fun toBookWithRental(entity: BookEntity): BookWithRental {
        return BookWithRental(
            entity.run { Book(id.value, title, author, releaseDate) },
            entity.rental?.run { Rental(book.id.value, user.id.value, rentalDatetime, returnDeadline) }
        )
    }
}