import controller.AuthController
import controller.MessageController
import controller.Router
import repository.JsonFileStorage
import repository.MessageRepository
import repository.SessionRepository
import repository.UserRepository
import server.HttpServer
import service.AuthService
import service.MessageService

fun main() {

    val storage =
        JsonFileStorage()

    val userRepository =
        UserRepository(storage)

    val sessionRepository =
        SessionRepository(storage)

    val messageRepository =
        MessageRepository(storage)

    val authService =
        AuthService(
            userRepository,
            sessionRepository
        )

    val messageService =
        MessageService(
            messageRepository
        )

    val authController =
        AuthController(authService)

    val messageController =
        MessageController(
            authService,
            messageService
        )

    val router =
        Router(
            authController,
            messageController
        )

    val server =
        HttpServer(
            port = 8080,
            router = router
        )

    server.start()

}