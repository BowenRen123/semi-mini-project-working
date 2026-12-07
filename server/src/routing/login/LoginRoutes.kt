package routing.login

import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureLoginRouting() {
    routing {
        LoginPageRoute()
        VerificationRoute()
    }
}