package section5

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main() = runBlocking<Unit> {
    val result1 = withContext(Dispatchers.IO) {
        delay(1000L)
        println("[${Thread.currentThread().name}] 결과값1이 반환됩니다.")
        "결과값1"
    }
    val result2 = withContext(Dispatchers.IO) {
        delay(1000L)
        println("[${Thread.currentThread().name}] 결과값2이 반환됩니다.")
        "결과값2"
    }

    val results = listOf(result1, result2)
    println("[${Thread.currentThread().name}] ${results.joinToString(", ")}")
}
