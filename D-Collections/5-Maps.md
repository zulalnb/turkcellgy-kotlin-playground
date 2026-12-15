# Maps

Kotlin'de `Map`, verileri anahtar-değer (key-value) çiftleri şeklinde saklayan bir koleksiyon türüdür.

Bazı programlama dillerinde bu veri yapısı `Dictionary`, bazı dillerde ise `HashMap` olarak adlandırılır. Kotlin'de genel veri yapısının adı `Map` olarak kullanılır.

List ve Set gibi koleksiyonlarda her eleman doğrudan bir değer tutar. List koleksiyonlarında elemanlara indeks üzerinden erişirken Map koleksiyonlarında anahtarlar (key) üzerinden erişiriz.

Her anahtarın karşılığında bir değer (value) bulunur. Anahtarlar benzersiz olmalıdır; aynı anahtarla yeni bir değer eklendiğinde mevcut değer güncellenir.

## Map Oluşturma

### mapOf()

`mapOf()` fonksiyonu salt okunur (read-only) bir Map oluşturur.

Elemanlar `to` operatörü kullanılarak anahtar-değer çiftleri şeklinde tanımlanır.

```kotlin
val fruitCalories = mapOf(
    "Elma" to 100,
    "Armut" to 120,
    "Muz" to 90
)

println(fruitCalories["Elma"])
```

Burada:
- `"Elma"` anahtar (key).
- `100` ise bu anahtara karşılık gelen değerdir (value).

`mapOf()` ile oluşturulan Map üzerinden elemanları okuyabiliriz ancak doğrudan yeni eleman ekleyemeyiz veya mevcut değerleri değiştiremeyiz.

### MutableMap ve mutableMapOf()

Map içerisindeki değerleri değiştirmek, yeni eleman eklemek veya eleman silmek istiyorsak `MutableMap` kullanırız.

`MutableMap`, değiştirilebilir Map işlemlerini tanımlayan bir interface'tir. `mutableMapOf()` ise bu arayüzü uygulayan bir Map nesnesi oluşturur.

```kotlin
val productPrices = mutableMapOf(
    "Laptop" to 35000,
    "Tablet" to 18000
)

productPrices["Telefon"] = 25000

println(productPrices)
```

`mutableMapOf()` Kotlin/JVM üzerinde varsayılan olarak `LinkedHashMap` oluşturur. Bu nedenle elemanların eklenme sırasını korur.

## HashMap ve hashMapOf()

`HashMap`, Map arayüzünü uygulayan somut bir sınıftır. Anahtarları hash mekanizması aracılığıyla organize eder.

Kotlin'de `hashMapOf()` fonksiyonu kullanılarak HashMap oluşturulabilir.

```kotlin
val fruitCalories = hashMapOf<String, Int>()

fruitCalories.put("Elma", 100)
fruitCalories.put("Armut", 120)

println(fruitCalories["Elma"]) // 100
```

Burada generic tipler kullanılarak Map'in anahtar ve değer tipleri belirlenmiştir:

- `String`: Anahtarların veri tipi.
- `Int`: Değerlerin veri tipi.

Map içerisinde anahtar ve değerlerin tipleri birbirinden farklı olabilir.

Başlangıç değerleriyle de HashMap oluşturabiliriz:

```kotlin
val fruitCalories = hashMapOf(
    "Elma" to 100,
    "Armut" to 120
)
```

HashMap'in önemli özellikleri:

- Anahtarlar benzersizdir.
- Değerler tekrarlanabilir.
- Anahtarlar üzerinden erişim sağlanır.
- Elemanların eklenme sırasını koruma garantisi yoktur.

## LinkedHashMap ve linkedMapOf()

`LinkedHashMap`, Map arayüzünü uygulayan başka bir somut sınıftır.

HashMap gibi hash mekanizmasını kullanır ancak ek olarak elemanların eklenme sırasını korur.

Kotlin'de `linkedMapOf()` fonksiyonu kullanılarak LinkedHashMap oluşturulabilir.

```kotlin
val fruitCalories = linkedMapOf(
    "Elma" to 100,
    "Armut" to 120,
    "Muz" to 90
)

fruitCalories.forEach {
    println(it.key)
}

// Elma
// Armut
// Muz
```

Elemanlar eklenme sırasına göre dolaşılır.

Burada önemli olan, ekleme sırasını korumanın alfabetik veya sayısal sıralama anlamına gelmemesidir.

## mutableMapOf(), hashMapOf() ve linkedMapOf() Arasındaki Fark

Üç fonksiyon da değiştirilebilir Map oluşturur. Ancak oluşturdukları nesnelerin somut sınıfları ve sıralama davranışları farklıdır.

| Fonksiyon | Oluşturduğu yapı | Ekleme sırası |
|---|---|---|
| `mutableMapOf()` | LinkedHashMap (Kotlin/JVM) | Korunur |
| `hashMapOf()` | HashMap | Garanti edilmez |
| `linkedMapOf()` | LinkedHashMap | Korunur |

### Kodla karşılaştıralım

Üç farklı fonksiyonla aynı elemanları ekleyelim:

```kotlin
val map1 = mutableMapOf<String, Int>()
val map2 = hashMapOf<String, Int>()
val map3 = linkedMapOf<String, Int>()

map1["Elma"] = 100
map1["Armut"] = 120
map1["Muz"] = 90

map2["Elma"] = 100
map2["Armut"] = 120
map2["Muz"] = 90

map3["Elma"] = 100
map3["Armut"] = 120
map3["Muz"] = 90
```

Bu koleksiyonları dolaştığımızda:

- `map1`: Ekleme sırası korunur.
- `map2`: Ekleme sırasının korunacağı garanti edilmez.
- `map3`: Ekleme sırası korunur.

### mutableMapOf() ve linkedMapOf() aynı mı?

Kotlin/JVM üzerinde varsayılan olarak aynı somut sınıfı, yani `LinkedHashMap` kullanırlar. Ancak kullanım amaçları açısından küçük bir fark vardır:

- `mutableMapOf()`: Değiştirilebilir bir Map istediğimizi belirtir. Hangi implementasyonun kullanılacağıyla doğrudan ilgilenmeyiz.
- `linkedMapOf()`: Özellikle LinkedHashMap oluşturmak istediğimizi belirtir.

Bu nedenle günlük Kotlin kullanımında çoğu zaman `mutableMapOf()` yeterlidir. Ekleme sırasını koruyan somut bir yapı istediğimizde `linkedMapOf()` kullanabiliriz. HashMap'in belirli davranışlarına ihtiyaç duyduğumuzda ise `hashMapOf()` tercih edebiliriz.

**Not:** Bu varsayılan implementasyon açıklamaları Kotlin/JVM için geçerlidir. Kotlin Multiplatform gibi farklı platformlarda implementasyon ayrıntıları değişebilir.

## Map Elemanlarına Erişme ve Değerleri Güncelleme

Map içerisinde bir değere erişmek için anahtar kullanılır.

### Köşeli parantez operatörü

```kotlin
val fruitCalories = hashMapOf(
    "Elma" to 100,
    "Armut" to 120
)

println(fruitCalories["Elma"]) // 100
```

Belirtilen anahtar bulunamazsa sonuç `null` olur.

### put()

`put()` metodu, belirtilen anahtara bir değer ekler. Anahtar zaten varsa mevcut değeri günceller.

```kotlin
val fruitCalories = hashMapOf<String, Int>()

fruitCalories.put("Elma", 100)
fruitCalories.put("Armut", 120)

fruitCalories.put("Elma", 200)

println(fruitCalories["Elma"]) // 200
```

Sonuç `200` olur. Çünkü `"Elma"` anahtarı daha önce bulunduğundan mevcut değeri güncellenmiştir.

### Köşeli parantez ile değer atama

Aynı işlemi köşeli parantez operatörüyle de gerçekleştirebiliriz.

```kotlin
val fruitCalories = hashMapOf(
    "Elma" to 100,
    "Armut" to 120
)

fruitCalories["Elma"] = 200
fruitCalories["Muz"] = 90

println(fruitCalories["Elma"]) // 200
println(fruitCalories["Muz"])  // 90
```

- Anahtar mevcutsa karşılığındaki değer güncellenir.
- Anahtar mevcut değilse yeni bir anahtar-değer çifti eklenir.

## Map Üzerinde Gezinme

Map içerisindeki anahtar ve değer çiftleri üzerinde `forEach()` kullanarak gezinebiliriz.

```kotlin
val fruitCalories = hashMapOf(
    "Elma" to 100,
    "Armut" to 120,
    "Muz" to 90
)

fruitCalories.forEach {
    println("${it.key}: ${it.value}")
}
```

Burada:
- `it.key`: Elemanın anahtarını verir.
- `it.value`: Anahtara karşılık gelen değeri verir.

İstersek lambda parametresine farklı bir isim de verebiliriz:

```kotlin
fruitCalories.forEach { (fruit, calories) ->
    println("$fruit: $calories")
}
```

Bu kullanımda anahtar ve değer doğrudan ayrı değişkenlere ayrıştırılır.

## Map Üzerinde Filtreleme

Kotlin koleksiyonlarında bulunan `filter()` fonksiyonu Map üzerinde de kullanılabilir.

Belirli bir koşulu sağlayan anahtar-değer çiftlerini filtreleyebiliriz.

```kotlin
val fruitCalories = hashMapOf(
    "Elma" to 100,
    "Armut" to 120,
    "Muz" to 90
)

val filteredFruits = fruitCalories.filter {
    it.value < 110
}

filteredFruits.forEach {
    println("${it.key}: ${it.value}")
}

// Elma: 100
// Muz: 90
```

Bu örnekte kalori değeri 110'dan küçük olan meyveler filtrelenmiştir.

`filter()` sonucunda yeni bir Map elde edilir. Orijinal koleksiyon değiştirilmez.

## Map Elemanlarını Silme ve Kontrol Etme

MutableMap üzerinde eleman ekleme, silme ve kontrol işlemleri gerçekleştirebiliriz.

| Özellik / Metot | Açıklama |
|---|---|
| `put(key, value)` | Anahtar-değer çifti ekler veya mevcut değeri günceller. |
| `remove(key)` | Belirtilen anahtarı ve karşılık gelen değeri siler. |
| `containsKey(key)` | Anahtarın bulunup bulunmadığını kontrol eder. |
| `containsValue(value)` | Değerin bulunup bulunmadığını kontrol eder. |
| `keys` | Map içerisindeki anahtarları verir. |
| `values` | Map içerisindeki değerleri verir. |
| `entries` | Anahtar-değer çiftlerini verir. |
| `size` | Eleman sayısını verir. |
| `isEmpty()` | Map'in boş olup olmadığını kontrol eder. |

Örnek:

```kotlin
val productPrices = mutableMapOf(
    "Laptop" to 35000,
    "Tablet" to 18000
)

productPrices.remove("Tablet")

println(productPrices.containsKey("Laptop")) // true
println(productPrices.size)                  // 1
```

## Map ve HashMap Karşılaştırması

| Özellik | Map | MutableMap | HashMap | LinkedHashMap |
|---|---|---|---|---|
| Tür | Interface | Interface | Class | Class |
| Değiştirilebilirlik | Read-only | Mutable | Mutable | Mutable |
| Anahtar-değer saklama | Evet | Evet | Evet | Evet |
| Tekrarlanan anahtar | Hayır | Hayır | Hayır | Hayır |
| Ekleme sırasını koruma | Implementasyona bağlı | Implementasyona bağlı | Garanti edilmez | Evet |

Burada `Map` ve `MutableMap` arayüzleri, koleksiyonun hangi işlemleri desteklediğini tanımlar. `HashMap` ve `LinkedHashMap` ise bu arayüzleri uygulayan somut sınıflardır.

Örneğin:

```kotlin
val fruitCalories: MutableMap<String, Int> = hashMapOf(
    "Elma" to 100,
    "Armut" to 120
)
```

Bu örnekte değişkenin tipi `MutableMap`, oluşturduğumuz nesnenin sınıfı ise `HashMap`'tir.

Aynı şekilde:

```kotlin
val fruitCalories: MutableMap<String, Int> = linkedMapOf(
    "Elma" to 100,
    "Armut" to 120
)
```

Burada değişkenin tipi yine `MutableMap`, oluşturduğumuz nesnenin sınıfı ise `LinkedHashMap`'tir.

Bu yaklaşım sayesinde kodumuzu belirli bir sınıfa bağımlı bırakmadan farklı Map implementasyonlarıyla çalışabiliriz.

## Önemli Kavramlar

| Kavram | Açıklama |
|---|---|
| Map | Anahtar-değer çiftleri tutan koleksiyon arayüzü |
| MutableMap | Değiştirilebilir Map arayüzü |
| HashMap | Hash mekanizması kullanan Map implementasyonu |
| LinkedHashMap | Ekleme sırasını koruyan Map implementasyonu |
| mapOf() | Salt okunur Map oluşturur |
| mutableMapOf() | Değiştirilebilir Map oluşturur |
| hashMapOf() | HashMap oluşturur |
| linkedMapOf() | LinkedHashMap oluşturur |
| Key | Anahtar |
| Value | Anahtara karşılık gelen değer |
| put() | Anahtar-değer çifti ekler veya günceller |

## Kullanım Alanları

Map koleksiyonları, verilere belirli anahtarlar üzerinden erişmek istediğimiz durumlarda kullanışlıdır.

- Kullanıcı ID'si ve kullanıcı bilgilerini eşleştirmek.
- Ürün adları ve fiyatlarını saklamak.
- Ülke kodları ve ülke isimlerini eşleştirmek.
- Uygulama ayarlarını anahtar-değer çiftleri şeklinde tutmak.
- Bir ürünün stok miktarını ürün koduna göre saklamak.
- Kategorileri ve bunlara ait verileri eşleştirmek.

**Özet:** Map, verileri anahtar-değer çiftleri şeklinde saklar. List'ten farklı olarak indeks kullanmaz; verilere anahtarlar üzerinden erişir. Salt okunur Map için `Map`, değiştirilebilir Map için `MutableMap` kullanılır. `HashMap` ve `LinkedHashMap` ise bu arayüzleri uygulayan somut sınıflardır. `mutableMapOf()`, `hashMapOf()` ve `linkedMapOf()` fonksiyonları farklı Map implementasyonları oluşturmak için kullanılır.