import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.Table

object TimetableTable : Table("TIMETABLE") {
    val user = reference("UID", UserTable, ReferenceOption.CASCADE)
    val session = reference("SessionID", LectureTable, ReferenceOption.CASCADE)

    override val primaryKey = PrimaryKey(user, session)
}