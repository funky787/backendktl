package repository

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import java.io.File

class JsonFileStorage {

    private val mapper = jacksonObjectMapper()

    @Synchronized
    fun <T> read(
        fileName: String,
        type: TypeReference<List<T>>
    ): List<T>? {

        val file = File(fileName)

        if (!file.exists()) {
            file.writeText("[]")
        }

        return mapper.readValue(file, type)
    }

    @Synchronized
    fun write(
        fileName: String,
        data: Any
    ) {
        mapper.writerWithDefaultPrettyPrinter()
            .writeValue(File(fileName), data)
    }

}