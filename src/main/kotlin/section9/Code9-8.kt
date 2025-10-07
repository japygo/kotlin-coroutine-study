package section9

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking<Unit> {
    val startTime = System.currentTimeMillis()
    val results = searchByKeyword("Keyword")
    println("[결과] ${results.toList()}")
    println(getElapsedTime(startTime))
}

//suspend fun searchByKeyword(keyword: String): Array<String> {
//    val dbResults = searchFromDB(keyword)
//    val serverResults = searchFromServer(keyword)
//    return arrayOf(*dbResults, *serverResults)
//}

//suspend fun searchByKeyword(keyword: String): Array<String> {
//  val dbResultsDeferred = async {
//    searchFromDB(keyword)
//  }
//  val serverResultsDeferred = async {
//    searchFromServer(keyword)
//  }
//  return arrayOf(*dbResultsDeferred.await(), *serverResultsDeferred.await())
//}

private suspend fun searchByKeyword(keyword: String): Array<String> = coroutineScope {
    val dbResultsDeferred = async {
        searchFromDB(keyword)
    }
    val serverResultsDeferred = async {
        searchFromServer(keyword)
    }

    return@coroutineScope arrayOf(*dbResultsDeferred.await(), *serverResultsDeferred.await())
}

private suspend fun searchFromDB(keyword: String): Array<String> {
    delay(1000L)
    return arrayOf("[DB]${keyword}1", "[DB]${keyword}2")
}

private suspend fun searchFromServer(keyword: String): Array<String> {
    delay(1000L)
    return arrayOf("[Server]${keyword}1", "[Server]${keyword}2")
}

private fun getElapsedTime(startTime: Long): String = "지난 시간: ${System.currentTimeMillis() - startTime}ms"
