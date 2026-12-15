# Sets (Kümeler)

Kotlin'de `Set`, birbirinden farklı (unique) elemanları bir arada tutmak için kullanılan bir koleksiyon türüdür. Aynı değerden birden fazla kez eklenmeye çalışılsa bile Set içerisinde yalnızca bir kopyası bulunur.

Listelerden farklı olarak Set koleksiyonlarında indeksle erişim bulunmaz.

## Set Oluşturma

### setOf()

`setOf()` fonksiyonu salt okunur (read-only) bir Set oluşturur.

```kotlin
val cities = setOf("İstanbul", "Ankara", "İzmir", "Bursa")

println(cities)
println(cities.size)
println(cities.contains("Ankara"))
```

Aynı elemanı birden fazla kez eklemeye çalışırsak koleksiyonda yalnızca bir kez saklanır.

```kotlin
val categories = setOf("Elektronik", "Giyim", "Kitap", "Giyim")

println(categories)
```

`Giyim` elemanı yalnızca bir kez bulunur.

### MutableSet ve mutableSetOf()

Eleman eklemek, silmek veya koleksiyonu değiştirmek istiyorsak `MutableSet` kullanırız.

`mutableSetOf()` fonksiyonu değiştirilebilir bir MutableSet oluşturur.

```kotlin
val visitedCities = mutableSetOf("İstanbul", "Ankara")

visitedCities.add("İzmir")
visitedCities.remove("Ankara")

println(visitedCities)
```

Temel işlemler:

- `add()`: Koleksiyona eleman ekler. Eleman zaten varsa ekleme yapılmaz ve `false` döndürür.
- `remove()`: Belirtilen elemanı siler.
- `contains()`: Elemanın koleksiyonda bulunup bulunmadığını kontrol eder.
- `size`: Koleksiyondaki eleman sayısını verir.
- `isEmpty()`: Koleksiyonun boş olup olmadığını kontrol eder.

`Set` ve `MutableSet` arasındaki temel fark, MutableSet üzerinden koleksiyonun değiştirilmesine izin verilmesidir.

## HashSet

`HashSet`, Set arayüzünü uygulayan somut bir sınıftır. Elemanları hash değerlerine göre organize eder ve benzersiz elemanlar saklar.

Kotlin'de `hashSetOf()` fonksiyonu kullanılarak HashSet oluşturulabilir.

```kotlin
val productCodes = hashSetOf("P100", "P200", "P300", "P100")

println(productCodes)
println(productCodes.contains("P200"))
```

`P100` koleksiyonda yalnızca bir kez bulunur.

HashSet'in önemli özellikleri:

- Tekrarlanan elemanları saklamaz.
- İndeksle erişim sunmaz.
- Elemanların eklenme sırasını koruma garantisi vermez.
- Elemanlara erişim ve arama işlemlerinde hash mekanizmasından yararlanır.

HashSet içerisinde elemanların hangi sırayla görüntüleneceğine güvenilmemelidir.

## mutableSetOf() ve hashSetOf() Arasındaki Fark

İki fonksiyon da değiştirilebilir Set oluşturur. Ancak Kotlin/JVM üzerinde varsayılan olarak farklı implementasyonlar kullanırlar.

| Özellik | mutableSetOf() | hashSetOf() |
|---|---|---|
| Döndürdüğü yapı | MutableSet | HashSet |
| Varsayılan implementasyon (JVM) | LinkedHashSet | HashSet |
| Eleman ekleme ve silme | Evet | Evet |
| Tekrarlanan elemanlar | Saklanmaz | Saklanmaz |
| Ekleme sırası | Korunur | Garanti edilmez |

### LinkedHashSet

Kotlin/JVM'de `mutableSetOf()` varsayılan olarak `LinkedHashSet` oluşturur.

LinkedHashSet, elemanların eklenme sırasını korur.

```kotlin
val tasks = mutableSetOf("Tasarım", "Kodlama", "Test")

tasks.add("Yayınlama")

println(tasks)
```

Elemanlar eklenme sırasına göre dolaşılır.

Ancak bu, elemanların alfabetik veya sayısal olarak sıralandığı anlamına gelmez.

### HashSet

`hashSetOf()` ise doğrudan HashSet oluşturur. HashSet, elemanların eklenme sırasını korumayı garanti etmez.

Bu nedenle koleksiyonun görüntülenme veya dolaşılma sırası, elemanların eklenme sırasından farklı olabilir.

**Not:** Bu varsayılan implementasyon davranışları Kotlin/JVM için geçerlidir. Kotlin Multiplatform gibi farklı platformlarda implementasyon ayrıntıları değişebilir.

## Set İşlemleri

Kotlin, Set koleksiyonları üzerinde matematiksel küme işlemleri gerçekleştirmek için çeşitli fonksiyonlar sunar.

### union()

İki Set'in birleşimini oluşturur. Her iki koleksiyondaki benzersiz elemanları içerir.

```kotlin
val frontendSkills = setOf("HTML", "CSS", "JavaScript")
val backendSkills = setOf("JavaScript", "Kotlin", "SQL")

val allSkills = frontendSkills.union(backendSkills)

println(allSkills)
```

### intersect()

İki Set'in kesişimini oluşturur. Yalnızca her iki koleksiyonda da bulunan elemanları döndürür.

```kotlin
val onlineCourses = setOf("Kotlin", "Swift", "React")
val completedCourses = setOf("Kotlin", "React Native", "Swift")

val commonCourses = onlineCourses.intersect(completedCourses)

println(commonCourses)
```

### subtract()

İlk Set'te bulunup ikinci Set'te bulunmayan elemanları döndürür.

```kotlin
val allProducts = setOf("Laptop", "Tablet", "Telefon")
val discountedProducts = setOf("Tablet")

val regularPriceProducts = allProducts.subtract(discountedProducts)

println(regularPriceProducts)
```

## Set Üzerinde Gezinme

Set koleksiyonları üzerinde `for`, `forEach()` ve `forEachIndexed()` kullanılarak gezinilebilir.

### for

```kotlin
val availableLanguages = setOf("Kotlin", "Swift", "Java")

for (language in availableLanguages) {
    println(language)
}
```

### forEach()

Koleksiyondaki her eleman üzerinde işlem gerçekleştirir.

```kotlin
val productCategories = setOf("Elektronik", "Giyim", "Kitap")

productCategories.forEach { category ->
    println(category)
}
```

### forEachIndexed()

Her elemanla birlikte dolaşma sırasındaki indeks değerini de verir.

```kotlin
val supportedFormats = setOf("PDF", "DOCX", "XLSX")

supportedFormats.forEachIndexed { index, format ->
    println("$index: $format")
}
```

Buradaki indeks, Set'in sabit bir eleman indeksi değildir; dolaşma sırasındaki konumu ifade eder. Özellikle HashSet kullanırken bu sıranın değişebileceği unutulmamalıdır.

**Not:** `forEach()` ve `forEachIndexed()` içerisinde klasik `for` döngüsündeki gibi doğrudan `break` ve `continue` kullanılamaz.

## List, ArrayList ve Set Karşılaştırması

| Özellik | List | ArrayList | Set |
|---|---|---|---|
| Tekrarlanan elemanlar | Evet | Evet | Hayır |
| İndeksle erişim | Evet | Evet | Hayır |
| Eleman sırası | Korunur | Korunur | Implementasyona bağlı |
| Eleman ekleme/silme | MutableList üzerinden | Evet | MutableSet üzerinden |
| Temel kullanım | Sıralı koleksiyon | Dinamik dizi tabanlı liste | Benzersiz elemanlar |

## Önemli Kavramlar

| Kavram | Açıklama |
|---|---|
| Set | Benzersiz elemanlar tutan koleksiyon arayüzü |
| MutableSet | Değiştirilebilir Set arayüzü |
| HashSet | Hash mekanizmasını kullanan Set implementasyonu |
| LinkedHashSet | Ekleme sırasını koruyan Set implementasyonu |
| setOf() | Salt okunur Set oluşturur |
| mutableSetOf() | Değiştirilebilir Set oluşturur |
| hashSetOf() | HashSet oluşturur |

## Kullanım Alanları

Set koleksiyonları özellikle benzersiz elemanlarla çalışılması gereken durumlarda kullanışlıdır.

- Bir listedeki tekrar eden değerleri kaldırmak.
- Benzersiz kullanıcı ID'lerini saklamak.
- Bir kullanıcının takip ettiği hesapları tutmak.
- Ürün kategorilerini tekrar olmadan saklamak.
- İki koleksiyon arasındaki ortak veya farklı elemanları bulmak.
- Bir elemanın koleksiyonda bulunup bulunmadığını kontrol etmek.

**Özet:** List koleksiyonları sıralı ve indekslenebilir veriler için, Set koleksiyonları ise tekrarsız ve benzersiz veriler için tercih edilir. Değiştirilebilir bir Set'e ihtiyaç duyulduğunda genellikle `MutableSet` arayüzü üzerinden çalışmak yeterlidir. Somut implementasyon olarak `HashSet` veya `LinkedHashSet` seçimi, sıralama davranışı gibi ihtiyaçlara bağlıdır.