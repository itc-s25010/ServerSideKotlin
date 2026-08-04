package jp.ac.it_college.std.s25010.kotlin.ktor.book.manager.infrastructure.session

import io.ktor.server.sessions.SessionStorage
import io.valkey.JedisPool
import kotlin.time.Duration.Companion.hours
import kotlin.time.DurationUnit

private const val PREFIX = "bms:"
private val EXPIRES_DURATION = 8.hours.toLong(DurationUnit.SECONDS)

class SessionStorageValkey(private val jedisPool: JedisPool) : SessionStorage {
    override suspend fun write(id: String, value: String) {
        val key = PREFIX + id
        jedisPool.resource.use { jedis ->
            jedis.set(key, value)
            jedis.expire(key, EXPIRES_DURATION)
        }
    }

    override suspend fun invalidate(id: String) {
        val key = PREFIX + id
        jedisPool.resource.use { jedis ->
            jedis.del(key)
        }
    }

    override suspend fun read(id: String): String {
        val key = PREFIX + id
        jedisPool.resource.use { jedis ->
            val value = jedis.get(key) ?: throw NoSuchElementException("$key not found")
            jedis.expire(key, EXPIRES_DURATION)
            return value
        }
    }

}