package section11

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    launch(start = CoroutineStart.UNDISPATCHED) {
        println("[CoroutineStart.UNDISPATCHED] 시작 스레드: ${Thread.currentThread().name}")
        delay(100L)
        println("[CoroutineStart.UNDISPATCHED] 재개 스레드: ${Thread.currentThread().name}")
    }
}
