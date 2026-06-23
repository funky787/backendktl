package logger

import java.io.File
import java.time.LocalDateTime

object ServerLogger {

    private val logFile = File("server.log")

    @Synchronized
    fun log(
        method: String,
        path: String,
        user: String?
    ) {

        logFile.appendText(
            "${LocalDateTime.now()} | $method | $path | ${user ?: "guest"}\n"
        )
    }

}