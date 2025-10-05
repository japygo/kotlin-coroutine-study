package section6

import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.CoroutineContext

fun main() = runBlocking<Unit> {
    val coroutineName = CoroutineName("MyCoroutine")
    val dispatcher = Dispatchers.IO
    val job = Job()
    val coroutineContext: CoroutineContext = coroutineName + dispatcher + job

    val deletedCoroutineContext = coroutineContext.minusKey(CoroutineName)

    println("coroutineContext: $coroutineContext")
    println("deletedCoroutineContext: $deletedCoroutineContext")
}
