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