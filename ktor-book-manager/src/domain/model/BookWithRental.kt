package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model

data class BookWithRental (
    val book: Book,
    val rental: Rental?
){
    val isRental: Boolean
        get() = rental != null
}