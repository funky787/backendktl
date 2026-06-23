package service

import java.util.UUID

object TokenService {

    fun generate(): String {
        return UUID.randomUUID().toString()
    }

}