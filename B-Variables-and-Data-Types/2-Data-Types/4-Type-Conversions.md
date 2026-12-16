# Type Conversions (Tip Dönüşümleri)

Tip dönüşümü (Type Conversion), bir değerin veri tipini başka bir veri tipine dönüştürme işlemidir.

Kotlin'de değişkenlerin veri tipleri sabittir. Ancak bu, bir değeri başka bir tipte kullanamayacağımız anlamına gelmez. İhtiyaç duyduğumuz durumlarda dönüşüm fonksiyonlarını kullanarak değerin farklı bir veri tipindeki karşılığını elde edebiliriz.

## Sayısal Tipler Arasında Dönüşüm

Bazen bir işlemde kullandığımız sayısal değerlerin mevcut tipinden farklı bir tipe ihtiyaç duyabiliriz.

Örneğin iki tam sayıyı böldüğümüzde ondalıklı bir sonuç elde etmek istiyorsak, işlem öncesinde değerlerden birini `Double` veya `Float` tipine dönüştürebiliriz.

```kotlin
val totalPrice = 125
val productCount = 4

val averagePrice = totalPrice.toDouble() / productCount

println(averagePrice) // 31.25
```

Bu örnekte:

- `totalPrice` değişkeni `Int` tipindedir.
- `toDouble()` fonksiyonu değeri `Double` tipine dönüştürür.
- Bölme işlemi ondalıklı sonuç üretebilir.
- `totalPrice` değişkeninin kendi veri tipi değişmez. Dönüştürülmüş değer yalnızca işlem sırasında kullanılır.

## Değerleri String Tipine Dönüştürme

Sayısal değerleri veya diğer veri tiplerindeki değerleri String tipine dönüştürmek için `toString()` fonksiyonu kullanılır.

```kotlin
val age = 29
val ageText = age.toString()

println(ageText) // 29
println(ageText is String) // true
```

Bu örnekte `age` değişkenindeki `Int` değeri `toString()` ile String tipine dönüştürülür.

## String Değerleri Sayısal Tiplere Dönüştürme

Bir uygulamada sayısal veriler bazen String olarak elde edilebilir. Örneğin bir API'den veya kullanıcı girdisinden gelen sayısal bir metni matematiksel işlemlerde kullanabilmek için sayısal tipe dönüştürmemiz gerekebilir.

Bunun için `toInt()`, `toDouble()` gibi dönüşüm fonksiyonları kullanılabilir.

```kotlin
val screenWidth = "1080"
val width = screenWidth.toInt()

println(width + 100) // 1180
```

Bu örnekte `"1080"` metni `Int` tipine dönüştürülerek sayısal işlemlerde kullanılabilir hale getirilmiştir.

**Dikkat:** String değerin hedef sayısal tipe uygun bir ifade olması gerekir. Örneğin `"hello"` gibi sayısal olmayan bir metni `toInt()` ile dönüştürmeye çalışmak `NumberFormatException` hatasına neden olur.

```kotlin
val input = "hello"
val number = input.toInt() // NumberFormatException
```

Geçersiz bir dönüşüm sonucunda hata oluşabileceği için kullanıcı girdileri gibi güvenilir olmayan veriler dönüştürülürken dikkatli olunmalıdır.

## Sık Kullanılan Dönüşüm Fonksiyonları

Kotlin'de sayısal tipler arasında dönüşüm yapmak için aşağıdaki fonksiyonlar kullanılabilir:

| Fonksiyon    | Dönüştürülen Tip |
| ------------ | ---------------- |
| `toByte()`   | Byte             |
| `toShort()`  | Short            |
| `toInt()`    | Int              |
| `toLong()`   | Long             |
| `toFloat()`  | Float            |
| `toDouble()` | Double           |
| `toString()` | String           |

Bu fonksiyonlar sayesinde bir değeri ihtiyaç duyduğumuz veri tipine dönüştürebiliriz.

## Gerçek Hayatta Kullanım Alanları

- **Fiyat hesaplama:** Ürün fiyatlarını veya indirim oranlarını ondalıklı sayılarla hesaplamak için tam sayı değerlerini `Double` tipine dönüştürme.
- **API verileri:** API üzerinden String olarak alınan sayısal değerleri matematiksel işlemlerde kullanabilmek için sayısal tiplere dönüştürme.
- **Kullanıcı girdileri:** Bir metin alanından alınan yaş, adet veya miktar gibi değerleri hesaplamalarda kullanmak için `Int` tipine dönüştürme.
- **Ölçüm ve hesaplamalar:** Mesafe, ağırlık veya sıcaklık gibi değerleri ihtiyaç duyulan sayısal tipte kullanma.
- **Metin oluşturma:** Sayısal değerleri veya diğer veri tiplerindeki değerleri metin olarak kullanabilmek için String'e dönüştürme.
