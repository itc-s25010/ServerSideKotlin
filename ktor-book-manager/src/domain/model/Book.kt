package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model

import kotlinx.datetime.LocalDate

data class Book (
    val id: ULong,
    val title: String,
    val author: String,
    val releaseDate: LocalDate
)