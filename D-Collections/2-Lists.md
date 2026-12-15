# Lists (Listeler)

Birden fazla veriyi sıralı bir şekilde saklamamızı sağlayan koleksiyon yapılarına **List** denir.

Kotlin'de listeler, elemanlarına indeks numaralarıyla erişmemize olanak tanır. Dizilerden farklı olarak liste yapıları, eleman sayısının değişmesine izin verebilen ve verileri yönetmek için farklı işlemler sunan koleksiyonlardır.

Kotlin'de liste oluşturmak için temel olarak `listOf()` ve `mutableListOf()` kullanılır.

## List Oluşturma

`listOf()` fonksiyonu ile salt okunur bir liste oluşturabiliriz:

```kotlin
val programmingLanguages = listOf("Kotlin", "Swift", "Java")
```

Bu liste üzerinden elemanları okuyabilir, indeksleriyle erişebiliriz. Ancak liste üzerinden doğrudan eleman ekleme, silme veya güncelleme işlemi yapamayız.

```kotlin
println(programmingLanguages[0]) // Kotlin
println(programmingLanguages.size) // 3
```

## MutableList Oluşturma

Eleman ekleme, silme ve güncelleme gibi işlemlere ihtiyaç duyduğumuzda `mutableListOf()` kullanırız.

```kotlin
val shoppingList = mutableListOf("Milk", "Bread", "Eggs")
```

### Eleman Ekleme

`add()` metodu listenin sonuna veya belirtilen indekse yeni bir eleman ekler.

```kotlin
shoppingList.add("Cheese")
shoppingList.add(1, "Olives")

println(shoppingList)
```

İndeks belirtilmediğinde eleman listenin sonuna eklenir. İndeks belirtildiğinde ise eleman o konuma eklenir ve sonraki elemanlar kaydırılır.

### Eleman Güncelleme

Bir elemanı güncellemek için indeks üzerinden atama yapabilir veya `set()` metodunu kullanabiliriz.

```kotlin
shoppingList[0] = "Almond Milk"
shoppingList.set(1, "Tomatoes")
```

### Eleman Silme

`remove()` ile belirtilen değeri, `removeAt()` ile belirtilen indeksteki elemanı silebiliriz.

```kotlin
shoppingList.remove("Eggs")
shoppingList.removeAt(0)
```

## Liste Elemanlarına Erişme

Dizilerde olduğu gibi listelerde de indeksler `0` değerinden başlar.

```kotlin
val cities = listOf("Istanbul", "Ankara", "Izmir")

println(cities[0]) // Istanbul
println(cities.get(2)) // Izmir
```

## Listelerin Özellikleri ve Metotları

Listeler üzerinde farklı işlemler gerçekleştirmemizi sağlayan özellikler ve metotlar bulunur.

| Özellik / Metot | Açıklama |
|---|---|
| `size` | Eleman sayısını verir. |
| `first()` | İlk elemanı döndürür. |
| `last()` | Son elemanı döndürür. |
| `contains()` | Belirtilen elemanın listede bulunup bulunmadığını kontrol eder. |
| `indexOf()` | Belirtilen elemanın indeksini bulur. |
| `filter()` | Belirtilen koşula uyan elemanlardan yeni bir liste oluşturur. |
| `sorted()` | Elemanları sıralanmış yeni bir liste döndürür. |
| `reversed()` | Elemanları ters sırada içeren yeni bir liste döndürür. |

## Listeler Üzerinde Döngü Kullanımı

Listelerdeki elemanlar üzerinde sırayla gezinmek ve her eleman için işlem yapmak amacıyla `for`, `forEach()` ve `forEachIndexed()` kullanılabilir.

### for Döngüsü

`for` döngüsü, listedeki elemanlara sırayla erişmemizi sağlar.

```kotlin
val examScores = listOf(85, 92, 76, 90)

for (score in examScores) {
    println(score)
}
```

İndeks numarasına da ihtiyaç duyduğumuzda `indices` özelliğini kullanabiliriz:

```kotlin
val programmingLanguages = listOf("Kotlin", "Swift", "Java")

for (index in programmingLanguages.indices) {
    println("${index}: ${programmingLanguages[index]}")
}
```

### forEach()

`forEach()`, listedeki her eleman için belirlediğimiz işlemi gerçekleştirir. Lambda ifadesi kullanır.

```kotlin
val usernames = listOf("ayse", "mehmet", "zeynep")

usernames.forEach { username ->
    println("Welcome, $username")
}
```

Lambda içerisinde eleman adına ihtiyaç duyulmuyorsa `it` anahtar kelimesiyle mevcut elemana erişebiliriz:

```kotlin
val temperatures = listOf(18, 22, 25, 19)

temperatures.forEach {
    println("$it °C")
}
```

### forEachIndexed()

`forEachIndexed()`, `forEach()` metodundan farklı olarak her elemanla birlikte indeks numarasına da erişmemizi sağlar.

```kotlin
val tasks = listOf("Complete the design", "Run the tests", "Publish the app")

tasks.forEachIndexed { index, task ->
    println("${index + 1}. $task")
}
```

### Aralarındaki Farklar

| Kullanım | Açıklama |
|---|---|
| `for` | Elemanlar üzerinde döngü kurar. İndeks ve döngü kontrolü üzerinde daha fazla esneklik sağlar. |
| `forEach()` | Her eleman için belirtilen işlemi gerçekleştirir. |
| `forEachIndexed()` | Her elemanla birlikte indeks numarasını da verir. |

`for` döngüsünde `break` ve `continue` ifadeleri kullanılabilir. `forEach()` ve `forEachIndexed()` ise standart döngülerdeki gibi `break` ve `continue` kullanımını desteklemez.

## Önemli Özellikleri

- Listeler elemanları sıralı şekilde saklar.
- Elemanlara indeks numaralarıyla erişilir.
- `listOf()` salt okunur liste oluşturur.
- `mutableListOf()` değiştirilebilir liste oluşturur.
- `MutableList` üzerinden eleman ekleme, silme ve güncelleme işlemleri yapılabilir.
- Listeler aynı veri tipindeki elemanları saklayabilir. Farklı tipler gerektiğinde ortak bir üst tip kullanılabilir.

**Gerçek hayatta kullanım alanları:**

- Kullanıcının alışveriş listesini oluşturmak.
- Bir uygulamadaki ürünleri listelemek.
- Mesaj geçmişini saklamak.
- Bir kullanıcının favori şehirlerini tutmak.