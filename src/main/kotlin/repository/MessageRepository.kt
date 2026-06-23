package repository

import com.fasterxml.jackson.core.type.TypeReference
import data.Message

class MessageRepository(
    private val storage: JsonFileStorage
) {

    private val fileName = "messages.json"

    fun save(message: Message) {

        val messages = getAll()

        messages.add(message)

        storage.write(fileName, messages)
    }

    fun getAll(): MutableList<Message> {

        return storage.read(
            fileName,
            object : TypeReference<List<Message>>() {}
        )?.toMutableList() ?: mutableListOf()
    }

    fun delete(id: Long) {

        val messages = getAll()

        messages.removeIf {
            it.id == id
        }

        storage.write(fileName, messages)
    }

    fun nextId(): Long {

        return getAll()
            .maxOfOrNull { it.id }
            ?.plus(1)
            ?: 1
    }

}