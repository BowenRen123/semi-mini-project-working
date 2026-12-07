import io.ktor.server.application.Application
import org.jetbrains.exposed.v1.jdbc.transactions.TransactionManager
import routing.configureRouting

fun Application.module() {
    TransactionManager.defaultDatabase = TimetableDatabase.db
    configureTemplates()
    configureRouting()
}

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}
