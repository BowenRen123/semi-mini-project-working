package routing

import io.ktor.server.application.*
import routing.login.*
import routing.timetable.configureTimetableRouting

fun Application.configureRouting() {
    configureLoginRouting()
    configureTimetableRouting()
}
