# String Operators (String Operatörleri)

String operatörleri, metinsel ifadeleri birleştirmek veya mevcut bir String değişkenine yeni metin eklemek için kullanılır.

Kotlin'de String değerlerle çalışırken özellikle `+` ve `+=` operatörleri kullanılır.

## String Operatörleri

| Operatör | Adı | Açıklama |
|---|---|---|
| `+` | Concatenation (Birleştirme) | İki String değeri birleştirir. |
| `+=` | Addition Assignment (Ekleyerek Atama) | Mevcut String değişkeninin sonuna yeni bir metin ekler. |

## String Birleştirme (+)

İki veya daha fazla String değeri birleştirmek için kullanılır.

```kotlin
var firstName = "John"
var lastName = "Doe"

var fullName = firstName + " " + lastName

println(fullName) // John Doe
```

`+` operatörüyle String değerler doğrudan da birleştirilebilir:

```kotlin
var message = "Hello " + "World"

println(message) // Hello World
```

## String Değerine Metin Ekleme (+=)

Mevcut bir String değişkeninin sonuna yeni bir metin eklemek için kullanılır.

```kotlin
var message = "Hello"

message += " World"

println(message) // Hello World
```

`message += " World"` ifadesi, `message = message + " World"` işlemiyle aynı sonucu verir.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı bilgileri:** Ad ve soyad gibi farklı metinsel değerleri birleştirerek tam ad oluşturma.
- **Arayüz metinleri:** Birden fazla metni birleştirerek kullanıcıya gösterilecek mesajlar oluşturma.
- **Bildirimler:** Mevcut bir mesaja yeni metin ekleme.
- **Adres bilgileri:** Şehir, ilçe ve sokak gibi farklı adres bilgilerini birleştirme.

> **Not:** String değerlerle kullanılan `+=` operatörü, Assignment Operators dokümanında ele alınan bileşik atama operatörünün bir kullanım şeklidir. String değerlerde `+` operatörü birleştirme işlemi gerçekleştirir.