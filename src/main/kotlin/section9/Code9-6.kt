package section9

import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    val startTime = System.currentTimeMillis()
    val job1 = launch {
        delay(1000L)
        println("Hello World")
    }
    val job2 = launch {
        delay(1000L)
        println("Hello World")
    }
    joinAll(job1, job2)
    println(getElapsedTime(startTime))
}

private fun getElapsedTime(startTime: Long): String = "지난 시간: ${System.currentTimeMillis() - startTime}ms"
