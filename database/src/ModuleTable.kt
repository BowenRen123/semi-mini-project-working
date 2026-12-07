import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IdTable
import org.jetbrains.exposed.v1.dao.Entity
import org.jetbrains.exposed.v1.dao.EntityClass

object ModuleTable: IdTable<String>("MODULE") {
    override val id = varchar("ModuleCode", MAX_VARCHAR_LENGTH).entityId()
    override val primaryKey = PrimaryKey(id)

    val moduleName = varchar("ModuleName", MAX_VARCHAR_LENGTH)
}

class Module(id: EntityID<String>) : Entity<String>(id) {
    companion object : EntityClass<String, Module>(ModuleTable)

    var moduleName by ModuleTable.moduleName
}