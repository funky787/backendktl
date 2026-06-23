package repository

import com.fasterxml.jackson.core.type.TypeReference
import data.Session

class SessionRepository(
    private val storage: JsonFileStorage
) {

    private val fileName = "sessions.json"

    fun save(session: Session) {

        val sessions = getAll()

        sessions.add(session)

        storage.write(fileName, sessions)
    }

    fun findByToken(token: String): Session? {

        return getAll().find {
            it.token == token
        }
    }

    private fun getAll(): MutableList<Session> {

        return storage.read(
            fileName,
            object : TypeReference<List<Session>>() {}
        )?.toMutableList() ?: mutableListOf()
    }

}