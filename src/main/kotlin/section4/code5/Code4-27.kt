package section4.code5

import kotlinx.coroutines.*

fun main() = runBlocking<Unit> {
    val whileJob: Job = launch {
        while (true) {
            yield()
        }
    }
    whileJob.cancelAndJoin()
    println(whileJob)
    printJobState(whileJob)
}
