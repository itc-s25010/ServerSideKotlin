package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.database

import jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.domain.model.RoleType
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.dao.ULongEntity
import org.jetbrains.exposed.v1.dao.ULongEntityClass
import org.postgresql.util.PGobject
import kotlin.reflect.KClass

private class PGEnum<T : Enum<T>>(enumTypeName: String, enumValue: T?) : PGobject() {
    init {
        value = enumValue?.name
        type = enumTypeName
    }
}

object UserTable : IdTable<ULong>("user"){
    override val id = ulong("id").entityId()
    override val primaryKey = PrimaryKey(id)

    val email = varchar("email", 256).uniqueIndex()
    val password = varchar("password", 128)
    val name = varchar("name", 32)
    val roleType = customEnumeration(
        name = "role_type",
        sql = "role_type",
        fromDb = { value -> RoleType.valueOf(value as String) },
        toDb = {value -> PGEnum("role_type", value)}
    )
}

class UserEntity(id: EntityID<ULong>) : ULongEntity(id) {
    companion object : ULongEntityClass<UserEntity>(UserTable)

    var email by UserTable.email
    var password by UserTable.password
    var name by UserTable.name
    var roleType by UserTable.roleType
}