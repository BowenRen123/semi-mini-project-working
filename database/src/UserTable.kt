import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

const val MAX_VARCHAR_LENGTH = 256

object UserTable : IntIdTable("USERS", "UserID") {
    val username = varchar("Username", MAX_VARCHAR_LENGTH)
    val firstName = varchar("FirstName", MAX_VARCHAR_LENGTH)
    val lastName = varchar("LastName", MAX_VARCHAR_LENGTH)
    val password = varchar("Password", MAX_VARCHAR_LENGTH)
}

class User(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<User>(UserTable)

    var username by UserTable.username
    var firstName by UserTable.firstName
    var lastName by UserTable.lastName
    var password by UserTable.password
}