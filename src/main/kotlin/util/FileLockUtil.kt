package util

import java.util.concurrent.locks.ReentrantReadWriteLock
import kotlin.concurrent.read
import kotlin.concurrent.write

object FileLockUtil {

    private val lock = ReentrantReadWriteLock()

    fun <T> read(action: () -> T): T {
        return lock.read {
            action()
        }
    }

    fun <T> write(action: () -> T): T {
        return lock.write {
            action()
        }
    }
}