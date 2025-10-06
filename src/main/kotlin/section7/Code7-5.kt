package section7

import kotlinx.coroutines.Job
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    val runBlockingJob = coroutineContext[Job]
    println(runBlockingJob?.parent)
}
