// Elimizdeki meyveler listesinin tüm elemanlarının teker teker ekrana yazdırılması
// Adı yazılan meyvenin index değerinin ekrana yazdırılması

var fruits = arrayListOf<String>()

fruits.add("Elma")
fruits.add("Armut")
fruits.add("Portakal")

var selected = "Armut"

for (i in 0..fruits.size - 1) {
    println("${i} index meyvenin adı: ${fruits[i]}")

    if (fruits[i] == selected) {
        println(i)
    }
}

for (fruit in fruits) {
    println(fruit)

    if (fruit == selected) {
        println(fruits.indexOf(fruit))
    }
}

println(fruits.indexOf(selected))
