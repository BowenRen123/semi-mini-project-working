package routing.login

import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.pebble.*
import io.ktor.server.request.*

fun Application.LoginPageRoute() {
    routing {
        get("/") { call.loginPage() }
    }
}

suspend fun RoutingCall.loginPage() {
    respondTemplate("loginpage.peb", emptyMap())
}
