package controller

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import server.HttpRequest
import server.HttpResponse
import service.AuthService

class AuthController(
    private val authService: AuthService
) {

    private val mapper = jacksonObjectMapper()

    fun register(
        request: HttpRequest
    ): HttpResponse {

        val body = mapper.readTree(request.body)

        val username = body["username"].asText()
        val password = body["password"].asText()

        authService.register(
            username,
            password
        )

        return HttpResponse(
            201,
            "Created",
            """{"message":"User registered"}"""
        )
    }

    fun login(
        request: HttpRequest
    ): HttpResponse {

        val body = mapper.readTree(request.body)

        val username = body["username"].asText()
        val password = body["password"].asText()

        val token = authService.login(
            username,
            password
        )

        return HttpResponse(
            200,
            "OK",
            """{"token":"$token"}"""
        )
    }

}