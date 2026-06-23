package util

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper

object JsonUtil {

    val mapper = jacksonObjectMapper()

    fun toJson(obj: Any): String {
        return mapper.writerWithDefaultPrettyPrinter()
            .writeValueAsString(obj)
    }

    inline fun <reified T> fromJson(json: String): T {
        return mapper.readValue(json, T::class.java)
    }
}