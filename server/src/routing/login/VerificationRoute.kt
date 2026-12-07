package routing.login

import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.pebble.*
import io.ktor.server.request.*

fun Application.VerificationRoute() {
    routing {
        get("/verify") { call.verification() }
    }
}

suspend fun RoutingCall.verification() {
    // Verify against database
}
