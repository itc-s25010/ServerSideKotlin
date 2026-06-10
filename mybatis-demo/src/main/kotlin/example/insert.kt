package example

import database.User
import database.UserMapper
import database.insert

fun main() {
    val user = User(103, "John", 18, "Smith")
    createSessionFactory().openSession().use { session ->
        val mapper = session.getMapper(UserMapper::class.java)

        val count = mapper.insert(user)
        session.commit()
        println("${count}行のレコードを挿入しました")
    }
}