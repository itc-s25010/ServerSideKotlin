package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.presentation.form


import kotlinx.serialization.Serializable

@Serializable
data class RentalStartRequest(
    val bookId: ULong
)