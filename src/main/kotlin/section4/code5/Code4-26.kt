package section4.code5

import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    val whileJob: Job = launch {
        while (true) {}
    }
    whileJob.cancel()
    println(whileJob)
    printJobState(whileJob)
}
