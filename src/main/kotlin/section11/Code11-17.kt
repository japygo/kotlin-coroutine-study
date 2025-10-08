package section11

import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.suspendCancellableCoroutine

fun main() = runBlocking<Unit> {
    val result : Response = executeNetworkCall()
    println(result)
}

suspend fun executeNetworkCall(): Response {
    return suspendCancellableCoroutine<Response> { continuation: CancellableContinuation<Response> ->
        executeNetworkCallAsync(
            onSuccess = {
                continuation.resume(Response.Success(it)) { cause, _, _ -> cause.printStackTrace() }
            },
            onFail = {
                continuation.resume(Response.Fail(it)) { cause, _, _ -> cause.printStackTrace() }
            }
        )
    }
}

sealed class Response() {
    data class Success(val string: String) : Response()
    data class Fail(val throwable: Throwable): Response()
}

fun executeNetworkCallAsync(onSuccess: (String) -> Unit, onFail: (Throwable) -> Unit) {
    onSuccess("네트워크 요청 성공")
}
