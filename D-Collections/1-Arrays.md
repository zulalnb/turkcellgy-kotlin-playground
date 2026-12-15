# Arrays (Diziler)

Birden fazla veriyi tek bir değişken altında saklamamızı sağlayan yapılara **dizi (Array)** denir.

Kotlin'de diziler, `arrayOf()` veya belirli veri tiplerine özel dizi oluşturma fonksiyonları kullanılarak oluşturulabilir. Bir dizinin elemanlarına indeksleri aracılığıyla erişebilir ve mevcut elemanların değerlerini değiştirebiliriz.

## Dizi Oluşturma

`arrayOf()` fonksiyonu ile dizi oluşturabiliriz:

```kotlin
var productNames = arrayOf("Laptop", "Keyboard", "Mouse")
```

Bu örnekte üç String elemanından oluşan bir dizi oluşturulmuştur.

### Belirli Veri Tiplerinde Dizi Oluşturma

Kotlin'de belirli veri tipleri için özel dizi oluşturma fonksiyonları bulunur:

| Fonksiyon | Dizi tipi |
|---|---|
| `intArrayOf()` | IntArray |
| `doubleArrayOf()` | DoubleArray |
| `floatArrayOf()` | FloatArray |
| `longArrayOf()` | LongArray |
| `booleanArrayOf()` | BooleanArray |
| `charArrayOf()` | CharArray |
| `byteArrayOf()` | ByteArray |
| `shortArrayOf()` | ShortArray |

Örneğin yalnızca tam sayılardan oluşan bir dizi oluşturmak için `intArrayOf()` kullanabiliriz:

```kotlin
var examScores = intArrayOf(75, 90, 85, 60, 95)
```

Bu fonksiyonlar, ilgili temel veri tipine özel diziler oluşturur. JVM üzerinde bu diziler, elemanları için primitive değerleri doğrudan saklayabildiğinden gereksiz boxing maliyetini önlemeye yardımcı olur.

## Farklı Veri Tiplerini Bir Dizide Tutma

`arrayOf()` kullanılarak farklı veri tiplerinden oluşan diziler de oluşturulabilir:

```kotlin
var mixedValues = arrayOf("Product A", 150, 2.5)
```

Bu örnekte String, Int ve Double türünde değerler aynı dizide tutulmaktadır. Elemanların ortak tipi `Any` olur ve dizi `Array<Any>` olarak çıkarımlanır.

Ancak farklı tipleri aynı dizide tutmak her zaman en verimli tercih değildir. Özellikle Kotlin/JVM tarafında bu kullanım, primitive değerlerin nesnelere dönüştürülmesi (boxing) ve referanslar üzerinden saklanması nedeniyle ek bellek maliyeti oluşturabilir.

Bu nedenle mümkün olduğunda verileri uygun ve ortak bir veri tipinde tutmak, özel tip dizilerini tercih etmek daha verimlidir. Farklı tipleri bir arada saklamak ise ihtiyaç duyulan durumlarda kullanılabilir.

## Array Sınıfı ile Dizi Oluşturma

Kotlin'de `Array` sınıfının constructor'ı kullanılarak da dizi oluşturulabilir.

Bu kullanımda önce dizinin boyutu, ardından her elemanın başlangıç değerini belirleyen bir initializer fonksiyonu verilir:

```kotlin
var scores = Array<Int>(5) { 0 }
```

Bu örnekte beş elemanlı ve başlangıçta tüm elemanları `0` olan bir dizi oluşturulur.

`Array` constructor'ı, elemanların başlangıç değerlerini belirlemek istediğimiz durumlarda kullanışlıdır.

## Dizi Elemanlarına Erişme

Dizinin elemanlarına indeks numaralarıyla erişilir. İndeksler `0` değerinden başlar.

Köşeli parantez (`[]`) veya `get()` metodu kullanılabilir:

```kotlin
var productNames = arrayOf("Laptop", "Keyboard", "Mouse")

println(productNames[0])      // Laptop
println(productNames.get(1))  // Keyboard
```

## Dizi Elemanlarını Güncelleme

Dizideki mevcut elemanların değerleri değiştirilebilir. Bunun için köşeli parantez (`[]`) veya `set()` metodu kullanılabilir.

```kotlin
var productPrices = intArrayOf(120, 250, 400)

productPrices[0] = 150
productPrices.set(2, 450)

println(productPrices[0]) // 150
println(productPrices[2]) // 450
```

Bu örnekte ürün fiyatları güncellenmiştir.

## Diziyi Tersine Çevirme

`reverse()` metodu, dizinin elemanlarının sıralamasını tersine çevirir. Bu işlem mevcut diziyi değiştirir.

```kotlin
var raceResults = arrayOf("Ayşe", "Mehmet", "Zeynep")

raceResults.reverse()

println(raceResults[0]) // Zeynep
println(raceResults[1]) // Mehmet
println(raceResults[2]) // Ayşe
```

## Dizilerin Diğer Özellikleri ve Metotları

Dizilerde elemanlara erişme ve güncellemenin dışında farklı işlemler gerçekleştirmemizi sağlayan özellikler ve metotlar da bulunur.

| Özellik / Metot | Açıklama |
|---|---|
| `size` | Dizinin eleman sayısını verir. |
| `indices` | Dizinin geçerli indeks aralığını verir. |
| `first()` | İlk elemanı döndürür. |
| `last()` | Son elemanı döndürür. |
| `contains()` | Belirtilen elemanın dizide bulunup bulunmadığını kontrol eder. |
| `reverse()` | Elemanların sıralamasını tersine çevirir. |
| `sort()` | Elemanları sıralar. |
| `count()` | Koşula uyan elemanların sayısını bulabilir. |

Bu özellik ve metotlar, diziler üzerinde farklı işlemler gerçekleştirmemizi sağlar.

## Önemli Özellikleri

- Diziler birden fazla veriyi tek bir değişken altında saklar.
- İndeksler `0` değerinden başlar.
- Elemanlara indeks numarasıyla erişilebilir ve mevcut elemanlar güncellenebilir.
- Dizi oluşturulduktan sonra eleman sayısı değiştirilemez.
- `arrayOf()` farklı veri tiplerinden oluşan diziler oluşturabilir.
- `intArrayOf()` gibi özel fonksiyonlar belirli veri tiplerine uygun diziler oluşturur.

**Gerçek hayatta kullanım alanları:**

- Günlük sıcaklık değerlerini saklamak.
- Ürün fiyatlarını tutmak.
- Sınav notlarını saklamak.
- Yarış sonuçlarını sıralamak.