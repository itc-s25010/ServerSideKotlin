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

    override fun findWithRental(id: ULong): BookWithRental? {
        return transaction {
            BookEntity.findById(id)?.let(::toBookWithRental)
        }
    }

    override fun register(book: Book) {
        return transaction {
            BookEntity.new (id = book.id) {
                title = book.title
                author = book.author
                releaseDate = book.releaseDate
            }
        }
    }

    override fun update(book: Book) {
        transaction {
            BookEntity.findById(book.id)?.apply {
                this.title = book.title
                this.author = book.author
                this.releaseDate = book.releaseDate
            }
        }
    }

    override fun delete(book: Book) {
        transaction {
            BookEntity.findById(book.id)?.delete()
        }
    }

    private fun toBookWithRental(entity: BookEntity): BookWithRental {
        return BookWithRental(
            entity.run { Book(id.value, title, author, releaseDate) },
            entity.rental?.run { Rental(book.id.value, user.id.value, rentalDatetime, returnDeadline) }
        )
    }
}