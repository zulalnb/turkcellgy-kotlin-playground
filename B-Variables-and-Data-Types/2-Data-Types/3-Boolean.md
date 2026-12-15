# Boolean (Mantıksal Veri Tipi)

Kotlin'de mantıksal değerleri saklamak için `Boolean` veri tipi kullanılır.

Boolean yalnızca iki değer alabilir:

- `true`: Doğru
- `false`: Yanlış

Bir değişkeni Boolean olarak tanımlayabilir ve bu iki değerden birini atayabiliriz.

```kotlin
var isActive: Boolean = true
var isCompleted: Boolean = false

println(isActive) // true
println(isCompleted) // false
```

## Boolean Değerini Değiştirme

`var` ile tanımlanan Boolean değişkenlerin değerini sonradan değiştirebiliriz. Bir değişkene `true` atanmışsa `false`, `false` atanmışsa `true` atanabilir.

```kotlin
var isActive: Boolean = true

println(isActive) // true

isActive = false

println(isActive) // false

isActive = true

println(isActive) // true
```

## Karşılaştırma İşlemleriyle Boolean Üretmek

Karşılaştırma işlemlerinin sonucu bir Boolean değerdir. Karşılaştırma doğruysa `true`, yanlışsa `false` sonucu elde edilir.

```kotlin
var result: Boolean = 3 < 5

println(result) // true
```

Karşılaştırma operatörlerini ve kullanım alanlarını ilerleyen bölümlerde, **Comparison Operators** başlığı altında ayrıntılı olarak ele alacağız.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı durumu:** Kullanıcının aktif olup olmadığını saklamak (`isActive`).
- **Kimlik doğrulama:** Kullanıcının giriş yapıp yapmadığını belirtmek (`isLoggedIn`).
- **Form kontrolü:** Formun geçerli olup olmadığını belirtmek (`isValid`).
- **Uygulama ayarları:** Karanlık modun açık olup olmadığını saklamak (`isDarkMode`).
- **İşlem durumu:** Bir işlemin tamamlanıp tamamlanmadığını belirtmek (`isCompleted`).

## Bellekte Kapladığı Alan

Boolean iki farklı mantıksal değeri temsil eder. Ancak bu durum, bellekte her zaman tam olarak 1 bit yer kapladığı anlamına gelmez. Bellek kullanımı platforma ve veri tipinin temsil biçimine bağlıdır.