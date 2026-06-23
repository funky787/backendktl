package repository

import com.fasterxml.jackson.core.type.TypeReference
import data.User

class UserRepository(
    private val storage: JsonFileStorage
) {

    private val fileName = "users.json"

    fun save(user: User) {

        val users = getAll()

        users.add(user)

        storage.write(fileName, users)
    }

    fun findByUsername(username: String): User? {

        return getAll().find {
            it.username == username
        }
    }

    private fun getAll(): MutableList<User> {

        return storage.read(
            fileName,
            object : TypeReference<List<User>>() {}
        )?.toMutableList() ?: mutableListOf()
    }

}