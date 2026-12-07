import org.jetbrains.exposed.v1.jdbc.Database

object TimetableDatabase {
    const val URL = "jdbc:h2:./timetable"
    const val DRIVER = "org.h2.Driver"

    val db by lazy {
        Database.connect(URL, DRIVER)
    }
}