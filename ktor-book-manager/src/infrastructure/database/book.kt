package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database

import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.dao.ULongEntity
import org.jetbrains.exposed.v1.dao.ULongEntityClass
import org.jetbrains.exposed.v1.datetime.date

object BookTable : IdTable<ULong>("book") {
    override val id = ulong("id").entityId()
    override val primaryKey = PrimaryKey(id)

    val title = varchar("title", 128)
    val author = varchar("author", 32)
    val releaseDate = date("release_date")
}

class BookEntity(id: EntityID<ULong>) : ULongEntity(id) {
    companion object : ULongEntityClass<BookEntity>(BookTable)

    var title by BookTable.title
    var author by BookTable.author
    var releaseDate by BookTable.releaseDate
    val rental by RentalEntity optionalBackReferencedOn RentalTable.bookId
}