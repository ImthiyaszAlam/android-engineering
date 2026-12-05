import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val numbers = flow {
        for (i in 1..5) {
            println("emit $i")
            emit(i)
        }
    }

    val result = numbers
        .filter { it % 2 == 1 }
        .map { it * it }
        .take(2)
        .toList()

    println(result)
    println("first: ${numbers.first()}")
}
