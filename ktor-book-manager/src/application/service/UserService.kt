package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.application.service

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.UserRepository

class UserService(
    private val repository: UserRepository
) {
    fun findByEmail(email: String): User? {
        return repository.find(email)
    }
}