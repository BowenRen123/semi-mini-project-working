import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.dao.Entity
import org.jetbrains.exposed.v1.dao.EntityClass

object BuildingTable : IdTable<String>("BUILDING") {
    override val id = varchar("BuildingName", MAX_VARCHAR_LENGTH).entityId()
    override val primaryKey = PrimaryKey(id)

    val address = varchar("Address", MAX_VARCHAR_LENGTH)
    val postcode = varchar("Postcode", MAX_VARCHAR_LENGTH)
    val mapLink = varchar("MapLink", MAX_VARCHAR_LENGTH)
}

class Building(id: EntityID<String>) : Entity<String>(id) {
    companion object : EntityClass<String, Building>(BuildingTable)

    var address by BuildingTable.address
    var postcode by BuildingTable.postcode
    var mapLink by BuildingTable.mapLink
}