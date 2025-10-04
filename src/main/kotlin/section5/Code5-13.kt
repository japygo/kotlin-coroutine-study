package section5

import kotlinx.coroutines.*

fun main() = runBlocking<Unit> {
    val result1 = async(Dispatchers.IO) {
        delay(1000L)
        println("[${Thread.currentThread().name}] 결과값1이 반환됩니다.")
        return@async "결과값1"
    }
    val result2 = async(Dispatchers.IO) {
        delay(1000L)
        println("[${Thread.currentThread().name}] 결과값2이 반환됩니다.")
        return@async "결과값2"
    }

    val results = awaitAll(result1, result2)
    println("[${Thread.currentThread().name}] ${results.joinToString(", ")}")
}
