import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.datetime.date
import org.jetbrains.exposed.v1.datetime.time
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass

object LectureTable : IntIdTable("LECTURE", "LectureID") {
    val module = optReference("ModuleCode", ModuleTable)
    val room = optReference("Room", RoomTable)

    val lectureDate = date("LectureDate")
    val startTime = time("StartTime")
    val endTime = time("EndTime")
    val lecturer = varchar("Lecturer", MAX_VARCHAR_LENGTH).nullable()
}

class Lecture(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<Lecture>(LectureTable)

    var module by Module optionalReferencedOn LectureTable.module
    var room by Room optionalReferencedOn LectureTable.room

    var lectureDate by LectureTable.lectureDate
    var startTime by LectureTable.startTime
    var endTime by LectureTable.endTime
    var lecturer by LectureTable.lecturer
}