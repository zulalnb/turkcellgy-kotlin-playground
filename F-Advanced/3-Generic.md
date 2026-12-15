# Generics (Jenerikler)

Generics, farklı veri tipleriyle çalışabilen, yeniden kullanılabilir sınıflar ve fonksiyonlar oluşturmamızı sağlayan bir yapıdır.

Normalde bir fonksiyon tanımlarken parametrelerin veri tiplerini önceden belirtiriz. Bu durumda fonksiyon yalnızca belirlediğimiz veri tipiyle çalışabilir. Ancak bazı durumlarda aynı işlemi farklı veri tipleri üzerinde de gerçekleştirmek isteyebiliriz.

Her veri tipi için ayrı fonksiyon yazmak yerine Generic yapıları kullanarak tek bir fonksiyonun farklı veri tipleriyle çalışmasını sağlayabiliriz.

Generics konusu oldukça geniştir. Bu bölümde öncelikle sık karşılaşacağımız Generic fonksiyonların nasıl tanımlandığını ve kullanıldığını inceleyeceğiz.

## Generic Kullanımı

Aslında şu ana kadar kullandığımız bazı yapılarda Generic kavramıyla karşılaştık.

Örneğin `ArrayList` oluştururken kullandığımız `String` ve `Int` ifadeleri, listenin hangi veri tipinde elemanlar tutacağını belirleyen Generic tür parametreleridir.

```kotlin
val productNames = arrayListOf<String>()
val productPrices = arrayListOf<Double>()
val productIds = arrayListOf<Int>()
```

Burada `ArrayList` farklı veri tipleriyle çalışabilir. Ancak her liste kendi içerisinde belirlenen veri tipine uygun elemanları tutar.

Generic yapılar sayesinde aynı esnekliği kendi fonksiyonlarımızda da sağlayabiliriz.

## Generic Function (Generic Fonksiyon)

Bir fonksiyonun farklı veri tipleriyle çalışabilmesini sağlamak için Generic fonksiyon tanımlayabiliriz.

Generic fonksiyonlarda kullanılacak tür parametresini, fonksiyon adından önce açılı ve kapanış açılı parantezler (`< >`) içerisinde belirtiriz.

### Syntax

```kotlin
fun <T> functionName(parameter: T): T {
    // Fonksiyonun içeriği
}
```

Burada:

- `T`: Fonksiyon içerisinde kullanılacak tür parametresini temsil eder.
- `parameter: T`: Parametrenin türünün `T` olduğunu belirtir.
- `: T`: Fonksiyonun dönüş tipinin de `T` olduğunu belirtir.

`T` yerine farklı isimler de kullanabiliriz. Ancak Generic tür parametrelerinde genellikle tek büyük harfli isimlendirmeler tercih edilir.

Sık kullanılan isimler:

| İsim | Kullanım |
|---|---|
| `T` | Type (Tür) |
| `E` | Element (Eleman) |
| `K` | Key (Anahtar) |
| `V` | Value (Değer) |

### Örnek: Generic Fonksiyon ile Liste Kopyalama

Bir listenin elemanlarını başka bir listeye kopyalayan fonksiyon yazalım.

```kotlin
fun <T> copyItems(items: List<T>): MutableList<T> {
    val copiedItems = mutableListOf<T>()

    for (item in items) {
        copiedItems.add(item)
    }

    return copiedItems
}
```

Burada `T` sayesinde fonksiyonumuz farklı veri tiplerinde elemanlar içeren listelerle çalışabilir.

**Kullanımı:**

```kotlin
val productNames = listOf("Laptop", "Keyboard", "Mouse")
val copiedNames = copyItems(productNames)

val productIds = listOf(101, 102, 103)
val copiedIds = copyItems(productIds)

println(copiedNames)
println(copiedIds)
```

**Çıktı:**

```text
[Laptop, Keyboard, Mouse]
[101, 102, 103]
```

Aynı fonksiyonu hem `String` hem de `Int` türündeki listelerle kullanabildik. Her veri tipi için ayrı bir fonksiyon yazmamıza gerek kalmadı.

Burada dikkat etmemiz gereken nokta, fonksiyon çağrılırken tür parametresini çoğu zaman ayrıca belirtmemize gerek olmamasıdır. Kotlin, gönderilen parametreden hareketle `T` türünü otomatik olarak belirleyebilir. Buna **type inference (tür çıkarımı)** denir.

Örneğin:

```kotlin
val copiedNames = copyItems(listOf("Laptop", "Mouse"))
```

Bu kullanımda Kotlin, `T` türünün `String` olduğunu kendisi çıkarır.

## Birden Fazla Tür Parametresi Kullanmak

Bir Generic fonksiyonda birden fazla tür parametresi de tanımlayabiliriz.

Örneğin farklı türlerde iki değeri birlikte döndüren bir fonksiyon yazabiliriz.

```kotlin
fun <K, V> createEntry(key: K, value: V): Pair<K, V> {
    return Pair(key, value)
}
```

**Kullanımı:**

```kotlin
val productEntry = createEntry("productId", 101)
val priceEntry = createEntry("price", 2499.99)

println(productEntry)
println(priceEntry)
```

**Çıktı:**

```text
(productId, 101)
(price, 2499.99)
```

Bu örnekte `K` ve `V` birbirinden bağımsız tür parametreleridir. Dolayısıyla anahtar ve değer farklı veri tiplerinde olabilir.

## Gerçek Hayatta Kullanım Alanları

Generics, farklı veri tipleriyle çalışması gereken yapıların tekrar kullanılabilir ve tip güvenli şekilde geliştirilmesini sağlar.

- **E-ticaret uygulamaları:** Ürün, kategori veya sipariş bilgilerini farklı veri tiplerinde işleyen ortak fonksiyonlar ve sınıflar oluşturmak.
- **API ve Web Servisleri:** Farklı API yanıtlarını aynı genel veri modeli üzerinden temsil etmek. Örneğin `ApiResponse<T>` yapısıyla kullanıcı veya ürün verilerini aynı sınıf üzerinden yönetmek.
- **Veritabanı İşlemleri:** Farklı veri modelleriyle çalışan genel veri erişim fonksiyonları oluşturmak.
- **Koleksiyonlar:** `List<T>`, `Set<T>`, `Map<K, V>` gibi farklı veri tiplerini destekleyen koleksiyon yapıları oluşturmak.
- **Yazılım Kütüphaneleri:** Farklı projelerde ve veri tiplerinde tekrar kullanılabilecek fonksiyonlar ve sınıflar geliştirmek.

## Genel Değerlendirme

Generics sayesinde farklı veri tipleriyle çalışabilen, tekrar kullanılabilir ve tip güvenli yapılar oluşturabiliriz.

Her veri tipi için ayrı fonksiyon veya sınıf tanımlamak yerine tür parametreleri kullanarak ortak yapılar geliştirebiliriz.

Bu bölümde Generic fonksiyonların temel kullanımını inceledik. İlerleyen konularda Generic sınıflar, tür kısıtlamaları (type constraints) ve daha gelişmiş Generic kullanımlarıyla karşılaşabiliriz.