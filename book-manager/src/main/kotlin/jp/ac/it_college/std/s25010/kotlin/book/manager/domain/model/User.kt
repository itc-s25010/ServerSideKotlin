package jp.ac.it_college.std.s25010.kotlin.book.manager.domain.model

import jp.ac.it_college.std.s25010.kotlin.book.manager.domain.type.RoleType

data class User (
    val id: Long,
    val email: String,
    val password: String,
    val name: String,
    val roleType: RoleType,
)