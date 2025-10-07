package section9

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    val startTime = System.currentTimeMillis()
    delay(1000L)
    println("Hello World")
    delay(1000L)
    println("Hello World")
    println(getElapsedTime(startTime))
}

private fun getElapsedTime(startTime: Long): String = "지난 시간: ${System.currentTimeMillis() - startTime}ms"
