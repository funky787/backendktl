package controller

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import server.HttpRequest
import server.HttpResponse
import service.AuthService
import service.MessageService

class MessageController(
    private val authService: AuthService,
    private val messageService: MessageService
) {

    private val mapper = jacksonObjectMapper()

    private fun extractToken(
        request: HttpRequest
    ): String {

        val authHeader =
            request.headers["Authorization"]
                ?: throw RuntimeException("Unauthorized")

        return authHeader
            .removePrefix("Bearer ")
            .trim()
    }

    fun getMessages(): HttpResponse {

        val messages =
            messageService.getAll()

        return HttpResponse(
            200,
            "OK",
            mapper.writeValueAsString(messages)
        )
    }

    fun createMessage(
        request: HttpRequest
    ): HttpResponse {

        val token =
            extractToken(request)

        val username =
            authService.authorize(token)

        val body =
            mapper.readTree(request.body)

        val text =
            body["text"].asText()

        messageService.create(
            username,
            text
        )

        return HttpResponse(
            201,
            "Created",
            """{"message":"Message created"}"""
        )
    }

    fun deleteMessage(
        request: HttpRequest
    ): HttpResponse {

        val token =
            extractToken(request)

        val username =
            authService.authorize(token)

        val id =
            request.path
                .substringAfterLast("/")
                .toLong()

        messageService.delete(
            id,
            username
        )

        return HttpResponse(
            200,
            "OK",
            """{"message":"Message deleted"}"""
        )
    }

}