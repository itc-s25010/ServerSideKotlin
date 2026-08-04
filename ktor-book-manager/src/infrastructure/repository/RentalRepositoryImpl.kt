package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Rental
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.RentalRepository
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.BookEntity
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.RentalEntity
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.RentalTable
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.UserEntity
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class RentalRepositoryImpl : RentalRepository {
    override fun startRental(rental: Rental) {
        return transaction {
            val targetBook = BookEntity.findById(rental.bookId) ?: throw IllegalStateException("Book does not exist.")
            val targetUser = UserEntity.findById(rental.userId) ?: throw IllegalStateException("User does not exist.")
            RentalEntity.new {
                book = targetBook
                user = targetUser
                rentalDatetime = rental.rentalDatetime
                returnDeadline = rental.returnDeadline
            }
        }
    }

    override fun endRental(bookId: ULong) {
        return transaction {
            RentalEntity.find {
                RentalTable.bookId eq bookId
            }.singleOrNull()?.delete()
        }
    }
}