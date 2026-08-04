package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.repository

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.User
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.repository.UserRepository
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.UserEntity
import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database.UserTable
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

class UserRepositoryImpl : UserRepository {
    override fun find(email: String): User? {
        return transaction {
            UserEntity.find {
                UserTable.email eq email
            }.singleOrNull()?.let(::toUser)
        }
    }

    override fun find(id: ULong): User? {
        return transaction {
            UserEntity.findById(id)?.let(::toUser)
        }
    }

    private fun toUser(entity: UserEntity): User {
        return entity.run {
            User(
                id = id.value,
                email = email,
                password = password,
                name = name,
                roleType = roleType
            )
        }
    }
}