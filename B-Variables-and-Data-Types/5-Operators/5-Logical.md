# Logical Operators (Mantıksal Operatörler)

Mantıksal operatörler, Boolean değerler üzerinde mantıksal işlemler gerçekleştirmek ve birden fazla koşulu bir araya getirmek için kullanılır.

Kotlin'de üç temel mantıksal operatör bulunur:

| Operatör | Adı | Açıklama |
|---|---|---|
| `&&` | AND (VE) | Her iki ifade de `true` ise sonuç `true` olur. |
| `\|\|` | OR (VEYA) | İfadelerden en az biri `true` ise sonuç `true` olur. |
| `!` | NOT (DEĞİL) | Boolean değerin tersini döndürür. |

## AND (&&)

İki Boolean ifadenin de `true` olması durumunda sonuç `true` olur. İfadelerden herhangi biri `false` ise sonuç `false` olur.

```kotlin
var isLoggedIn = true
var isEmailVerified = true

var result = isLoggedIn && isEmailVerified
println(result) // true
```

Bu örnekte kullanıcının hem giriş yapmış hem de e-posta adresini doğrulamış olması gerekir. İki koşul da sağlandığı için sonuç `true` olur.

## OR (||)

İki Boolean ifadeden en az birinin `true` olması durumunda sonuç `true` olur. Yalnızca her iki ifade de `false` olduğunda sonuç `false` olur.

```kotlin
var hasEmail = false
var hasPhoneNumber = true

var result = hasEmail || hasPhoneNumber
println(result) // true
```

Bu örnekte kullanıcının e-posta adresine veya telefon numarasına sahip olması yeterlidir. İfadelerden biri `true` olduğu için sonuç `true` olur.

## NOT (!)

Bir Boolean değerin tersini döndürür. Değer `true` ise `false`, `false` ise `true` olur.

```kotlin
var isActive = true

var result = !isActive
println(result) // false
```

## Mantıksal Operatörlerin Sonuçları

Mantıksal operatörlerin farklı Boolean değerlerle ürettiği sonuçlar aşağıdaki gibidir:

| A | B | A && B | A \|\| B |
|---|---|---|---|
| true | true | true | true |
| true | false | false | true |
| false | true | false | true |
| false | false | false | false |

`!` operatörünün sonuçları:

| A | !A |
|---|---|
| true | false |
| false | true |

## Short-Circuit Evaluation (Kısa Devre Değerlendirmesi)

Kotlin'de `&&` ve `||` operatörleri kısa devre değerlendirmesi (Short-Circuit Evaluation) yapar. İlk ifadenin sonucu, işlemin sonucunu belirlemek için yeterliyse ikinci ifade değerlendirilmez.

- `&&` operatöründe ilk ifade `false` ise ikinci ifade değerlendirilmez.
- `||` operatöründe ilk ifade `true` ise ikinci ifade değerlendirilmez.

```kotlin
val isLoggedIn = false

if (isLoggedIn && isUserVerified()) {
    println("Access granted")
}
```

Bu örnekte `isLoggedIn` değeri `false` olduğu için `isUserVerified()` çağrılmaz. Çünkü `&&` işleminin sonucunun `false` olacağı zaten bellidir.

## Karşılaştırma ve Mantıksal Operatörlerin Birlikte Kullanımı

Karşılaştırma operatörleri Boolean sonuç üretir. Bu sonuçlar mantıksal operatörlerle birleştirilerek birden fazla koşul birlikte değerlendirilebilir.

```kotlin
var age = 25
var balance = 500

var canPurchase = age >= 18 && balance >= 100
println(canPurchase) // true
```

Bu örnekte:

- `age >= 18` ifadesi kullanıcının yaşının en az 18 olup olmadığını kontrol eder.
- `balance >= 100` ifadesi bakiyenin en az 100 olup olmadığını kontrol eder.
- `&&` operatörü iki koşulun da sağlanmasını gerektirir.

İki karşılaştırma da `true` olduğu için sonuç `true` olur.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı doğrulama:** Kullanıcının giriş yapmış ve hesabının aktif olması gibi birden fazla koşulu birlikte değerlendirme.
- **Alışveriş:** Sepetin boş olmaması veya kullanıcının indirim kuponuna sahip olması gibi alternatif koşulları değerlendirme.
- **Uygulama ayarları:** Bir özelliğin etkin olup olmadığını kontrol etme.
- **Yetkilendirme:** Kullanıcının belirli bir işlemi gerçekleştirmek için gerekli izinlere sahip olup olmadığını değerlendirme.

> **Not:** Mantıksal operatörler Boolean değerlerle çalışır. Karşılaştırma operatörleri (`<`, `>`, `<=`, `>=`, `==`, `!=`) ise değerleri karşılaştırarak Boolean sonuç üretir. Bu operatörler **Comparison Operators** başlığı altında incelenmiştir.