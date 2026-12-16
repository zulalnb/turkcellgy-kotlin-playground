# Null Safety (Null Güvenliği)

Kotlin'in önemli özelliklerinden biri **Null Safety (Null Güvenliği)** özelliğidir. Bu özellik, değişkenlerin boş (`null`) değer alıp alamayacağını belirlememizi ve olası null kaynaklı hataları önlememizi sağlar.

## Nullability Nedir?

Bir değişkeni tanımladıktan sonra henüz değer atamadan kullanmaya çalıştığımızda bazı hatalarla karşılaşabiliriz. Bunun yanı sıra uygulama geliştirirken bazı değişkenlerin değerinin bulunması zorunlu olmayabilir.

Örneğin bir profil sayfasında kullanıcıdan yaş bilgisi istenebilir. Ancak bu alanı zorunlu tutmak istemeyebiliriz. Kullanıcı yaşını girebilir veya bu alanı boş bırakabilir.

Kotlin'de bir değişkenin değerinin bulunmamasına `null` denir. Bir değişkenin `null` değer alabilmesine ise **nullable** denir.

Bir değişkenin nullable olabilmesi için veri tipinin sonuna `?` işareti eklenir.

```kotlin
var age: Int? = null

println(age) // null
```

Bu örnekte `age` değişkeni `Int?` tipindedir. Yani hem bir tam sayı hem de `null` değeri alabilir.

Değişkene daha sonra bir değer atanabilir:

```kotlin
var age: Int? = null

age = 30

println(age) // 30
```

## Nullable ve Non-nullable Değişkenler

Kotlin'de değişkenler varsayılan olarak `null` değer alamaz. Bunlara **non-nullable** değişkenler denir.

```kotlin
var age: Int = 30
```

Bu değişken yalnızca `Int` tipinde bir değer alabilir. `null` atanmasına izin verilmez.

```kotlin
var age: Int = null // Hata
```

Nullable değişkenlerde ise tipin sonuna `?` eklenir:

```kotlin
var age: Int? = null
```

Aralarındaki temel fark şöyledir:

| Veri tipi | Alabileceği değerler |
|---|---|
| `Int` | Tam sayılar |
| `Int?` | Tam sayılar ve `null` |

## Bellek Yönetimi ve Null Değeri

Bir değişken tanımlandığında programın çalışma ortamında bu değişkenin temsil edilmesi için bellek kullanılır. Değişkene ilk değerinin verilmesine ise **initialization (ilk değer ataması)** denir.

```kotlin
var number: Int = 0

println(number) // 0
```

Bu örnekte `number` değişkeni tanımlanmış ve `0` değeriyle initialize edilmiştir.

Nullable bir değişkeni `null` ile başlatmak da bir initialization işlemidir:

```kotlin
var age: Int? = null

println(age) // null
```

Bu örnekte `age` değişkeni bellekte temsil edilir ancak henüz bir yaş değeri içermez. `null`, değişkenin değerinin bulunmadığını ifade eder.

Dolayısıyla `null` ataması, değişkenin bellekte hiç yer kaplamadığı anlamına gelmez. Değişkenin kendisi ile tuttuğu değerin bulunup bulunmaması birbirinden farklı kavramlardır.

**Özetle:** Bir değişkenin bellekte temsil edilmesi ile anlamlı bir değer taşıması aynı şey değildir. Nullable değişkenler, değer bulunmayan durumları ifade edebilmemizi sağlar.

## Nullable Değişkenlerde İşlem Yapmak

Kotlin, nullable bir değişkenin doğrudan kullanılmasına her durumda izin vermez. Çünkü değişkenin değeri `null` olabilir.

Örneğin:

```kotlin
var age: Int? = null

// var result = age * 10 // Hata
```

Burada `age` değişkeninin `null` olma ihtimali vardır. Kotlin, null değer üzerinde matematiksel işlem yapılmasını engeller.

Değişkenin null olmadığından emin olduğumuz durumlarda `!!` operatörünü kullanabiliriz.

## Safe Type Conversion (`toIntOrNull()`)

Kotlin'de String bir değeri sayısal tipe dönüştürürken `toInt()` gibi fonksiyonlar kullanılabilir. Ancak String değer geçerli bir sayı içermiyorsa bu fonksiyonlar `NumberFormatException` hatasına neden olur.

Bu tür durumlarda `toIntOrNull()` fonksiyonu kullanılabilir. Bu fonksiyon, dönüşüm başarılı olursa sayısal değeri, başarısız olursa `null` döndürür.

```kotlin
val input = "hello"
val number = input.toIntOrNull()

println(number) // null
```

Bu örnekte `"hello"` sayısal bir değer olmadığı için dönüşüm gerçekleştirilemez ve `number` değişkenine `null` atanır.

Geçerli bir sayısal değer verildiğinde ise dönüşüm başarılı olur:

```kotlin
val input = "1080"
val number = input.toIntOrNull()

println(number) // 1080
```

**Dikkat:** `toIntOrNull()` fonksiyonunun dönüş tipi `Int?` şeklindedir. Çünkü fonksiyon hem bir `Int` değeri hem de dönüşüm başarısız olduğunda `null` döndürebilir. Bu nedenle elde edilen değer nullable bir değişken gibi değerlendirilmelidir.

Benzer şekilde `toDoubleOrNull()` ve `toLongOrNull()` gibi dönüşüm fonksiyonları da bulunur.

## Not-null Assertion Operator (`!!`)

`!!` operatörü, nullable bir değişkenin değerinin null olmadığını bildiğimizi Kotlin'e belirtmek için kullanılır.

```kotlin
var age: Int? = 30

var result = age!! * 10

println(result) // 300
```

Bu örnekte `age!!` ifadesi, değişkenin null olmadığını varsayarak değeri kullanmamızı sağlar.

Ancak değişkenin değeri gerçekten `null` ise uygulama çalışma zamanında `NullPointerException` hatası verir.

```kotlin
var age: Int? = null

var result = age!! * 10 // NullPointerException
```

Bu nedenle `!!` operatörü dikkatli kullanılmalıdır. Yalnızca değişkenin null olmadığından gerçekten emin olduğumuz durumlarda tercih edilmelidir.

## Null Kontrolünün Önemi

Uygulama geliştirirken bir değişkenin içerisinde her zaman geçerli bir değer bulunacağını varsayamayız.

Örneğin:

- Web servislerinden alınan veriler eksik veya boş olabilir.
- İnternet bağlantısındaki kopmalar nedeniyle beklenen veriler alınamayabilir.
- Veritabanında bazı alanlar boş bırakılmış olabilir.
- Kullanıcılar bazı bilgileri girmemiş olabilir.
- Gelen veriler beklenen formatta olmayabilir.

Bu gibi durumlarda nullable değişkenlerin değerlerini kontrol etmeden kullanmak hatalara neden olabilir.

Dolayısıyla `!!` operatörünü gelişigüzel kullanmak yerine değişkenin null olup olmadığını kontrol etmek daha güvenlidir. Null kontrolü ve nullable değerlerle güvenli işlem yapma yöntemlerini ilerleyen konularda inceleyeceğiz.

## Gerçek Hayatta Kullanım Alanları

- **Profil bilgileri:** Kullanıcının yaş, telefon numarası veya doğum tarihi gibi isteğe bağlı bilgilerini tutma.
- **Web servisleri:** API yanıtlarında bulunması zorunlu olmayan alanları temsil etme.
- **Veritabanı işlemleri:** Boş bırakılabilen veritabanı alanlarını uygulamada karşılayabilme.
- **Kullanıcı girdileri:** Henüz doldurulmamış form alanlarını temsil etme.
- **Uygulama durumları:** Henüz yüklenmemiş veya henüz belirlenmemiş verileri ifade etme.