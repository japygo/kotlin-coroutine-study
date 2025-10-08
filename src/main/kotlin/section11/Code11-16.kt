package section11

import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.concurrent.thread

fun main() = runBlocking<Unit> {
    val result = suspendCancellableCoroutine<String> { continuation: CancellableContinuation<String> -> // runBlocking 코루틴 일시 중단 시작
        thread {
            Thread.sleep(1000L)
            continuation.resume("실행 결과") { cause, _, _ -> cause.printStackTrace() }
        }
    }
    println(result)
}
