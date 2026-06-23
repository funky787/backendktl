package service

import data.Message
import repository.MessageRepository
import java.time.LocalDateTime

class MessageService(
    private val repository: MessageRepository
) {

    fun create(
        author: String,
        text: String
    ) {

        repository.save(
            Message(
                id = repository.nextId(),
                author = author,
                text = text,
                createdAt = LocalDateTime.now().toString()
            )
        )
    }

    fun getAll(): List<Message> {
        return repository.getAll()
    }

    fun delete(
        id: Long,
        username: String
    ) {

        val message =
            repository.getAll()
                .find { it.id == id }
                ?: throw RuntimeException("Message not found")

        if (message.author != username) {
            throw RuntimeException("Forbidden")
        }

        repository.delete(id)
    }

}