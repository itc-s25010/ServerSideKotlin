package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.Rental

interface RentalRepository {
    fun startRental(rental: Rental)
    fun endRental(bookId: ULong)
}