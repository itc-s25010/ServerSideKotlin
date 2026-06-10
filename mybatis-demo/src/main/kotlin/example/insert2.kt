package example

import database.User
import database.insertMultiple

fun main() {
    val userList = listOf(
        User(104, "John", 15, "Smith"),
        User(105, "Rokuro", 13, "Hello"),
    )

    /* createSessionFactory().openSession().use{ session ->
        val mapper = session.getMapper(User::class.java)

        val count = mapper.insertMultiple(userList)
        session.commit()
        println("${count}行のレコードを挿入しました")
    } */
}