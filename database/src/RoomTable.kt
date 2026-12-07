import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.dao.Entity
import org.jetbrains.exposed.v1.dao.EntityClass

object RoomTable : IdTable<String>("ROOM") {
    override val id = varchar("RoomCode", MAX_VARCHAR_LENGTH).entityId()
    override val primaryKey = PrimaryKey(id)

    val building = reference("Building", BuildingTable)
    val roomName = varchar("RoomName", MAX_VARCHAR_LENGTH).nullable()
}

class Room(id: EntityID<String>) : Entity<String>(id) {
    companion object : EntityClass<String, Room>(RoomTable)

    var building by Building referencedOn RoomTable.building
    var roomName by RoomTable.roomName
}