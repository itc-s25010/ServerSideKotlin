package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User

interface UserRepository {
    fun find(email: String): User?
}