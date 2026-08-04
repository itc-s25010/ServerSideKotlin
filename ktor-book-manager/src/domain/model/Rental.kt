package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model

import kotlinx.datetime.LocalDateTime

data class Rental (
    val bookId: ULong,
    val userId: ULong,
    val rentalDatetime: LocalDateTime,
    val returnDeadline: LocalDateTime,
)