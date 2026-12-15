// Elimizde öğrencilerin notları bulunmaktadır. Bu listeye göre
// öğrencilerin not ortalamasının alınıp geçme ve kalma durumlarının
// kontrol edilmesi ve ekrana yazdırılması

var points = arrayListOf<ArrayList<Float>>()
var avgs = arrayListOf<Float>()
var states = arrayListOf<String>()

points.add(arrayListOf(50f, 40f, 40f))
points.add(arrayListOf(100f, 100f, 90f))
points.add(arrayListOf(0f, 20f, 90f))

for (i in 0..points.size - 1) {
    var avg = points[i].reduce { acc, temp -> acc + temp } / points[i].size

    avgs.add(avg)
}

states = avgs.map {
    if (it < 50) {
        "Kaldı"
    } else {
        "Geçti"
    }
} as ArrayList<String>

avgs.forEach {
    println(it)
}

states.forEach {
    println(it)
}
