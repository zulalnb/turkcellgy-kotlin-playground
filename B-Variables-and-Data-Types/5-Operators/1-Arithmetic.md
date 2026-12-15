# Arithmetic Operators (Aritmetik Operatörler)

Aritmetik operatörler, sayısal değerler üzerinde matematiksel işlemler gerçekleştirmek için kullanılır. Kotlin'de toplama, çıkarma, çarpma, bölme ve mod alma işlemleri için kullanılan beş temel aritmetik operatör bulunur.

## Aritmetik Operatörler

| Operatör | İşlem | Açıklama |
|---|---|---|
| `+` | Toplama (Addition) | İki sayıyı toplar. |
| `-` | Çıkarma (Subtraction) | Bir sayıdan diğerini çıkarır. |
| `*` | Çarpma (Multiplication) | İki sayıyı çarpar. |
| `/` | Bölme (Division) | Bir sayıyı diğerine böler. |
| `%` | Mod (Modulus) | Bölme işleminden kalan değeri verir. |

## Operator Overloading (Operatör Aşırı Yükleme)

Kotlin'de operatörler, belirli işlemleri gerçekleştirmek için farklı veri tiplerine göre tanımlanmıştır. Bu sayede aynı operatör farklı veri tipleri üzerinde farklı davranışlar gösterebilir.

Bu mekanizmaya **Operator Overloading (Operatör Aşırı Yükleme)** denir.

Kotlin'in standart kütüphanesinde sayısal veri tipleri için farklı operatör davranışları tanımlanmıştır. Bu nedenle farklı sayısal tipler aritmetik işlemlerde birlikte kullanılabilir.

```kotlin
val number: Int = 5
val decimal: Double = 2.5

val result = number + decimal

println(result) // 7.5 (Double)
```

Aynı durum `Float` için de geçerlidir:

```kotlin
val number: Int = 5
val decimal: Float = 2.5f

val result = number + decimal

println(result) // 7.5 (Float)
```

Bu davranış toplama, çıkarma, çarpma, bölme ve kalan (`%`) işlemlerinde de geçerlidir. İşlemde `Double` varsa sonuç `Double`, `Float` varsa sonuç `Float` olur. Her iki operand da `Int` ise sonuç `Int` olur.

**Not:** Bu durum, sayısal veri tiplerinin her durumda otomatik olarak birbirine dönüştürüldüğü anlamına gelmez. Örneğin bir `Int` değeri doğrudan `Double` tipindeki bir değişkene atanamaz.

## Operatörlerin Kullanımı

### Toplama (+)

İki sayısal değeri toplamak için kullanılır. Değişkenler ve doğrudan yazılan sayısal değerler birlikte kullanılabilir.

```kotlin
var a: Int = 56
var b: Int = 43

var total = a + b
println(total) // 99

var result = a + 5
println(result) // 61
```

### Çıkarma (-)

Bir sayısal değerden diğerini çıkarmak için kullanılır.

```kotlin
var a = 56
var b = 43

var difference = a - b
println(difference) // 13
```

### Çarpma (*)

İki sayısal değeri çarpmak için kullanılır.

```kotlin
var a = 5
var b = 3

var multiplication = a * b
println(multiplication) // 15
```

### Bölme (/)

Bir sayısal değeri diğerine bölmek için kullanılır. Değişkenler ve doğrudan yazılan sayısal değerler birlikte kullanılabilir.

```kotlin
var a = 10
var b = 2

var division = a / b
println(division) // 5

var result = 5 / 3
println(result) // 1
```

**Tam sayı bölmesi (Integer Division):**

İki `Int` değeri birbirine bölündüğünde sonuç da `Int` olur. Ondalık kısım atılır, yuvarlama yapılmaz.

Ondalıklı bir sonuç elde etmek için `Double` gibi ondalıklı sayı tipleri kullanılabilir:

```kotlin
var a = 5.0
var b = 2.0

var result = a / b
println(result) // 2.5
```

### Mod (%)

Bölme işleminden kalan değeri bulmak için kullanılır.

```kotlin
var result = 5 % 3
println(result) // 2
```

Mod operatörü, özellikle bir sayının çift mi tek mi olduğunu belirlemek gibi işlemlerde kullanılabilir.

```kotlin
var number = 10
var remainder = number % 2

println(remainder) // 0
```

Bir sayının 2'ye bölümünden kalan `0` ise sayı çifttir; kalan `1` ise tektir.

**Negatif sayılarda mod işlemi:**

Mod operatörü negatif sayılarla da kullanılabilir. Kotlin'de `%` operatörünün sonucu, bölünen sayının işaretini korur.

```kotlin
var result = -5 % 3
println(result) // -2
```

## Gerçek Hayatta Kullanım Alanları

Aritmetik operatörler günlük uygulama geliştirme süreçlerinde birçok yerde kullanılır:

- **Toplama ve çıkarma:** Alışveriş sepetindeki toplam tutarı veya kalan bakiyeyi hesaplama.
- **Çarpma:** Ürün adedi ile birim fiyatı çarparak toplam fiyatı bulma.
- **Bölme:** Bir toplam tutarı kişi sayısına bölerek kişi başı ödeme hesaplama.
- **Mod:** Sayfalama işlemlerinde, çift/tek sayı kontrolünde veya döngüsel işlemlerde kalan değeri hesaplama.

> **Not:** Artırma (`++`) ve azaltma (`--`) operatörleri de sayısal değerlerle çalışır. Ancak kullanım biçimleri farklı olduğu için ayrı bir dokümanda, **Increment and Decrement** başlığı altında ele alınacaktır.