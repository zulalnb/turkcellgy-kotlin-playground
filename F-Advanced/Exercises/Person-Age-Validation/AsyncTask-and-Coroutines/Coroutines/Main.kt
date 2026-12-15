import kotlinx.coroutines.*

fun main() = runBlocking {

    println("Toplam hesaplama işlemi başlatılıyor...")

    Calculate(::result).execute(this)

    println("Hesaplama arka planda devam ediyor...")
}

fun result(total: Long) {
    println("Hesaplama tamamlandı. Sonuç: $total")
}

class Calculate(
    private val resFunc: (Long) -> Unit
) {
    fun execute(scope: CoroutineScope): Job {
        return scope.launch {
            val total = withContext(Dispatchers.Default) {
                var total = 0L

                for (i in 1..1_000_000_000) {
                    total += i.toLong()
                }

                total
            }

            resFunc(total)
        }
    }
}
