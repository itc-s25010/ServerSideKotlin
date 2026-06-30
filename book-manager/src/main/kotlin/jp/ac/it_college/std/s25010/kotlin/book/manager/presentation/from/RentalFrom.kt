package jp.ac.it_college.std.s25010.kotlin.book.manager.presentation.from

import kotlinx.serialization.Serializable

@Serializable
data class RentalStartRequest(
    val bookId: Long
)