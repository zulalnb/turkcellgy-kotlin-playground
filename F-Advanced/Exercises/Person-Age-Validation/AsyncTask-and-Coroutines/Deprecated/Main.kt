fun main() {

    println("Toplam hesaplama işlemi başlatılıyor...")

    Calculate(::result).execute()

    println("Hesaplama arka planda devam ediyor...")
}

fun result(total: Long) {
    println("Hesaplama tamamlandı. Sonuç: $total")
}

class Calculate(
    val resFunc: (Long) -> Unit
) : AsyncTask<Void, Void, Long>() {

    override fun doInBackground(vararg p0: Void?): Long {
        var total = 0L

        for (i in 1..1_000_000_000) {
            total += i
        }

        return total
    }

    override fun onPostExecute(result: Long) {
        super.onPostExecute(result)

        resFunc(result)
    }
}
