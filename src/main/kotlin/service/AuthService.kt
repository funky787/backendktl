package service

import data.Session
import data.User
import repository.SessionRepository
import repository.UserRepository

class AuthService(
    private val userRepository: UserRepository,
    private val sessionRepository: SessionRepository
) {

    fun register(
        username: String,
        password: String
    ) {

        if (userRepository.findByUsername(username) != null) {
            throw RuntimeException("User already exists")
        }

        userRepository.save(
            User(
                username,
                password
            )
        )
    }

    fun login(
        username: String,
        password: String
    ): String {

        val user =
            userRepository.findByUsername(username)
                ?: throw RuntimeException("Invalid credentials")

        if (user.password != password) {
            throw RuntimeException("Invalid credentials")
        }

        val token = TokenService.generate()

        sessionRepository.save(
            Session(
                token,
                username
            )
        )

        return token
    }

    fun authorize(
        token: String
    ): String {

        return sessionRepository.findByToken(token)
            ?.username
            ?: throw RuntimeException("Unauthorized")
    }

}