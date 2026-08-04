package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Rental
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.BookRepository
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.RentalRepository
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.UserRepository
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days

private val RENTAL_TERM_DAYS = 14.days
private val JST = TimeZone.of("Asia/Tokyo")

class RentalService(
    private val rentalRepository: RentalRepository,
    private val bookRepository: BookRepository,
    private val userRepository: UserRepository
) {
    fun startRental(bookId: ULong, userId: ULong) {
        userRepository.find(userId)
            ?: throw IllegalArgumentException("該当するユーザーが存在しません userId: $userId")
        val book = bookRepository.findWithRental(bookId)
            ?: throw IllegalArgumentException("該当する書籍が存在しません bookId: $bookId")
        if (book.isRental) throw IllegalStateException("貸出中の書籍です bookId: $bookId")

        val now = Clock.System.now()
        val rentalDatetime = now.toLocalDateTime(JST)
        val returnDeadline = now.plus(RENTAL_TERM_DAYS).toLocalDateTime(JST)

        rentalRepository.startRental(
            Rental(bookId, userId, rentalDatetime, returnDeadline)
        )
    }

    fun endRental(bookId: ULong, userId: ULong) {
        userRepository.find(userId)
            ?: throw IllegalArgumentException("該当するユーザーが存在しません userId: $userId")
        val book = bookRepository.findWithRental(bookId)
            ?: throw IllegalArgumentException("該当する書籍が存在しません bookId: $bookId")
        if (!book.isRental) throw IllegalStateException("貸出中ではない書籍です bookId: $bookId")
        book.rental?.let { rental ->
            if (rental.userId != userId) throw IllegalStateException("他のユーザーが貸出中の書籍です userId: $userId")
        }

        rentalRepository.endRental(bookId)
    }
}