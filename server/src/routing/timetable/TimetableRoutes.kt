package routing.timetable

import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.pebble.*

fun Application.configureTimetableRouting() {
    routing {
        get("/timetable") {
            call.respondTemplate("timetable.peb", emptyMap())
        }
    }
}

