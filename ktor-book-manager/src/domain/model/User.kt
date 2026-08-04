package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class User (
    val id: ULong,
    val email: String,
    val password: String,
    val name: String,
    val roleType: RoleType,
)