import LectureTable.lectureDate
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass
import com.password4j.Password
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

data class UserData(
    val id: Int,
    val username: String,
    val firstName: String,
    val lastName: String
)

data class BuildingData(
    val buildingName: String,
    val address: String,
    val postcode: String,
    val mapLink: String
)

data class ModuleData(
    val moduleCode: String,
    val moduleName: String
)

data class RoomData(
    val roomCode: String,
    val building: String,
    val roomName: String?
)

data class LectureData(
    val lectureID: Int,
    val moduleName: String,
    val roomCode: String,
    val lectureDate: LocalDate,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val lecturer: String?
)

data class TimetableData(
    val UID: Int,
    val lectureID: Int
)

fun main() {
    val seedPassword = System.getenv("SEED_PASSWORD")
        ?: error("Set the SEED_PASSWORD environment variable before seeding demo users.")

    transaction(TimetableDatabase.db) {
        SchemaUtils.drop(UserTable, ModuleTable, BuildingTable, RoomTable, LectureTable, TimetableTable)
        SchemaUtils.create(UserTable, ModuleTable, BuildingTable, RoomTable, LectureTable, TimetableTable)
    }
        
    transaction {
        val userList = listOf(
            UserData(1, "demo-user-01", "Demo", "User 1"),
            UserData(2, "demo-user-02", "Demo", "User 2"),
            UserData(3, "demo-user-03", "Demo", "User 3"),
            UserData(4, "demo-user-04", "Demo", "User 4"),
            UserData(5, "demo-user-05", "Demo", "User 5"),
            UserData(6, "demo-user-06", "Demo", "User 6"),
            UserData(7, "demo-user-07", "Demo", "User 7"),
            UserData(8, "demo-user-08", "Demo", "User 8"),
            UserData(9, "demo-user-09", "Demo", "User 9"),
            UserData(10, "demo-user-10", "Demo", "User 10"))

        val buildingList = listOf(
            BuildingData("Michael Sadler", "University of Leeds, Woodhouse, Leeds", " LS2 9JT", "https://maps.app.goo.gl/9JdpZadW4p8fq9AdA"),
            BuildingData("Chemistry", "Woodhouse, Leeds", "LS2 9JT", "https://maps.app.goo.gl/xGqLYWGZ9GBWmak36"),
            BuildingData("EC Stoner", "Woodhouse, Leeds", "LS2 3AA", "https://maps.app.goo.gl/DEU1xKiZfoVMRyw29"),
            BuildingData("Esther Simpson", "Lyddon Terrace, Woodhouse, Leeds", "LS2 9LA", "https://maps.app.goo.gl/PBxtgnMWFFUNs3Fu6")
        )

        val roomList = listOf(
            RoomData("SR 7.78", "EC Stoner", null),
            RoomData("Cluster 6.68", "EC Stoner", null),
            RoomData("LT A 2.15", "Chemistry", null),
            RoomData("LT B 2.17", "Chemistry", null),
            RoomData("RBLT LG.X04", "Michael Sadler", "Rupert Beckett Lecture Theatre"),
            RoomData("LT 1.01", "Esther Simpson", null),
            RoomData("SR 2.07", "Esther Simpson", null)
        )

        val moduleList = listOf(
            ModuleData("COMP 1850", "Programming"),
            ModuleData("COMP 1860", "Computer Systems & Architecture"),
            ModuleData("COMP 1870", "Theoretical Foundations of Computer Science I"),
            ModuleData("COMP 2850", "Beyond The Core"),
            ModuleData("COMP 2860", "Software Engineer"),
            ModuleData("COMP 2870", "Theoretical Foundations of Computer Science II"),
        )

        val lectureList = listOf(
            LectureData(1, "COMP1850", "SR 7.78", LocalDate.parse("2026-11-30"),
                LocalTime.parse("09:00"), LocalTime.parse("11:00"), "Demo Lecturer"),
            // Need to add the rest
        )

        for (userInfo in userList) {
            val hash = Password.hash(seedPassword).addRandomSalt(8).withScrypt()
            val newUser = User.new(userInfo.id) {
                username = userInfo.username
                firstName = userInfo.firstName
                lastName = userInfo.lastName
                password = hash.result
            }
        }
    }
}
