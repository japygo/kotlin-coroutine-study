package section10

import kotlinx.coroutines.*

fun main() = runBlocking<Unit> {
    val job = launch(Dispatchers.Default) {
        while (this.isActive) {
            println("작업 중")
        }
    }
    delay(100L)
    job.cancel()
}
