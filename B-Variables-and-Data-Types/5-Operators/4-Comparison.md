# Comparison Operators (Karşılaştırma Operatörleri)

Karşılaştırma operatörleri, iki değeri karşılaştırmak ve aralarındaki ilişkiyi belirlemek için kullanılır. Karşılaştırma sonucunda `true` veya `false` olmak üzere bir Boolean değer elde edilir.

Kotlin'de altı temel karşılaştırma operatörü bulunur:

| Operatör | Adı | Açıklama |
|---|---|---|
| `<` | Less Than (Küçüktür) | Sol taraftaki değerin sağ taraftaki değerden küçük olup olmadığını kontrol eder. |
| `>` | Greater Than (Büyüktür) | Sol taraftaki değerin sağ taraftaki değerden büyük olup olmadığını kontrol eder. |
| `<=` | Less Than or Equal (Küçük veya Eşittir) | Sol taraftaki değerin sağ taraftaki değerden küçük veya ona eşit olup olmadığını kontrol eder. |
| `>=` | Greater Than or Equal (Büyük veya Eşittir) | Sol taraftaki değerin sağ taraftaki değerden büyük veya ona eşit olup olmadığını kontrol eder. |
| `==` | Equal (Eşittir) | İki değerin eşit olup olmadığını kontrol eder. |
| `!=` | Not Equal (Eşit Değildir) | İki değerin birbirinden farklı olup olmadığını kontrol eder. |

## Küçüktür (<)

Sol taraftaki değerin sağ taraftaki değerden küçük olup olmadığını kontrol eder.

```kotlin
var a = 5
var b = 10

var result = a < b
println(result) // true
```

`5`, `10` değerinden küçük olduğu için sonuç `true` olur.

## Büyüktür (>)

Sol taraftaki değerin sağ taraftaki değerden büyük olup olmadığını kontrol eder.

```kotlin
var a = 15
var b = 10

var result = a > b
println(result) // true
```

`15`, `10` değerinden büyük olduğu için sonuç `true` olur.

## Küçük veya Eşittir (<=)

Sol taraftaki değerin sağ taraftaki değerden küçük veya ona eşit olup olmadığını kontrol eder.

```kotlin
var a = 10
var b = 10

var result = a <= b
println(result) // true
```

İki değer eşit olduğu için sonuç `true` olur.

## Büyük veya Eşittir (>=)

Sol taraftaki değerin sağ taraftaki değerden büyük veya ona eşit olup olmadığını kontrol eder.

```kotlin
var a = 15
var b = 10

var result = a >= b
println(result) // true
```

`15`, `10` değerinden büyük olduğu için sonuç `true` olur.

## Eşittir (==)

İki değerin birbirine eşit olup olmadığını kontrol eder.

```kotlin
var a = 10
var b = 10

var result = a == b
println(result) // true
```

İki değer eşit olduğu için sonuç `true` olur.

## Eşit Değildir (!=)

İki değerin birbirinden farklı olup olmadığını kontrol eder.

```kotlin
var a = 10
var b = 20

var result = a != b
println(result) // true
```

İki değer birbirinden farklı olduğu için sonuç `true` olur.

## Gerçek Hayatta Kullanım Alanları

Karşılaştırma operatörleri uygulamalarda değerleri ve kullanıcı verilerini kontrol etmek için sıklıkla kullanılır:

- **Yaş kontrolü:** Kullanıcının belirli bir yaş sınırını karşılayıp karşılamadığını kontrol etme.
- **Stok yönetimi:** Ürün stok miktarının sıfırdan büyük olup olmadığını kontrol etme.
- **Alışveriş:** Sepet toplamının belirli bir indirim veya ücretsiz kargo sınırına ulaşıp ulaşmadığını kontrol etme.
- **Kullanıcı doğrulama:** Girilen şifrenin kayıtlı şifreyle eşleşip eşleşmediğini kontrol etme.
- **Puanlama:** Kullanıcının oyun veya uygulama içindeki puanının belirli bir değere ulaşıp ulaşmadığını kontrol etme.

## = ve == Arasındaki Fark

Bu iki operatör birbirine benzese de farklı amaçlarla kullanılır:

- `=` (Assignment): Bir değişkene değer atamak için kullanılır.
- `==` (Equality): İki değerin birbirine eşit olup olmadığını karşılaştırmak için kullanılır.

```kotlin
var number = 10 // Değer atama

var result = number == 10 // Eşitlik karşılaştırması
println(result) // true
```

Karşılaştırma operatörlerinin ürettiği sonuçlar `Boolean` tipindedir. Bu sonuçlar, mantıksal operatörlerle birlikte kullanılabilir. Bu kullanım **Logical Operators** dokümanında ele alınmaktadır.