package controller

import server.HttpRequest
import server.HttpResponse

class Router(
    private val authController: AuthController,
    private val messageController: MessageController
) {

    fun route(
        request: HttpRequest
    ): HttpResponse {

        return when {

            request.method == "POST" &&
                    request.path == "/register" ->
                authController.register(request)

            request.method == "POST" &&
                    request.path == "/login" ->
                authController.login(request)

            request.method == "GET" &&
                    request.path == "/messages" ->
                messageController.getMessages()

            request.method == "POST" &&
                    request.path == "/messages" ->
                messageController.createMessage(request)

            request.method == "DELETE" &&
                    request.path.startsWith("/messages/") ->
                messageController.deleteMessage(request)

            else ->
                HttpResponse(
                    404,
                    "Not Found",
                    """{"error":"Not found"}"""
                )
        }
    }

}