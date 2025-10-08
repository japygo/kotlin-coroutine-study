package section11

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    launch(Dispatchers.Unconfined) {
        println("[Dispatchers.Unconfined] 시작 스레드: ${Thread.currentThread().name}")
        delay(100L)
        println("[Dispatchers.Unconfined] 재개 스레드: ${Thread.currentThread().name}")
    }
}
