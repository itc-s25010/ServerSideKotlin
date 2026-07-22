package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database

import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.ULongIdTable
import org.jetbrains.exposed.v1.dao.ULongEntity
import org.jetbrains.exposed.v1.dao.ULongEntityClass
import org.jetbrains.exposed.v1.datetime.datetime

object RentalTable : ULongIdTable("rental") {
    val bookId = reference("book_id", BookTable)
    val userId = reference("user_id", UserTable)
    val rentalDatetime = datetime("rental_datetime")
    val returnDeadline = datetime("return_deadline")
}

class RentalEntity(id: EntityID<ULong>) : ULongEntity(id) {
    companion object : ULongEntityClass<RentalEntity>(RentalTable)

    var book by BookEntity referencedOn RentalTable.bookId
    var user by UserEntity referencedOn RentalTable.userId
    var rentalDatetime by RentalTable.rentalDatetime
    var returnDeadline by RentalTable.returnDeadline
}