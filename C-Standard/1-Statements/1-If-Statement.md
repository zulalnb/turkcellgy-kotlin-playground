# If Statements (Koşullu İfadeler)

Yazılım geliştirirken uygulamanın belirli durumlara göre farklı işlemler gerçekleştirmesini isteyebiliriz. Örneğin kullanıcının yaşına, giriş bilgilerine veya bir işlemin sonucuna göre farklı kararlar vermemiz gerekebilir.

Kotlin'de karar verme yapılarından biri `if` ifadesidir. `if`, belirlediğimiz koşulun doğru (`true`) veya yanlış (`false`) olmasına göre çalıştırılacak kodları belirlememizi sağlar.

## If Yapısı

`if` yapısı, belirtilen koşul doğru olduğunda süslü parantezler `{ }` içerisindeki kodları çalıştırır.

```kotlin
if (condition) {
    // Koşul doğruysa çalıştırılacak kodlar
}
```

Burada `condition` yerine Boolean sonuç üreten bir ifade yazılır.

Örneğin:

```kotlin
var age = 17

if (age < 18) {
    println("Reşit değilsiniz.")
}
```

Bu örnekte `age < 18` koşulu kontrol edilir. Koşul doğru olduğu için süslü parantezler içerisindeki kod çalıştırılır.

## If - Else Yapısı

Koşulun doğru olmadığı durumlarda da farklı bir kod çalıştırmak isteyebiliriz. Bunun için `else` kullanılır.

```kotlin
if (condition) {
    // Koşul doğruysa çalıştırılacak kodlar
} else {
    // Koşul yanlışsa çalıştırılacak kodlar
}
```

Örneğin:

```kotlin
var age = 22

if (age >= 18) {
    println("Reşitsiniz.")
} else {
    println("Reşit değilsiniz.")
}
```

Koşul doğruysa `if` bloğu, yanlışsa `else` bloğu çalıştırılır. Bu iki bloktan yalnızca biri çalışır.

## If - Else If - Else Yapısı

Birden fazla koşulu kontrol etmemiz gerektiğinde `else if` yapısını kullanabiliriz.

```kotlin
if (condition1) {
    // İlk koşul doğruysa çalıştırılacak kodlar
} else if (condition2) {
    // İkinci koşul doğruysa çalıştırılacak kodlar
} else {
    // Önceki koşulların hiçbiri doğru değilse çalıştırılacak kodlar
}
```

Örneğin:

```kotlin
var age = 35

if (age < 20) {
    println("20 yaşından küçük.")
} else if (age >= 20 && age < 60) {
    println("20 - 60 yaş arasında.")
} else {
    println("60 yaş ve üzerinde.")
}
```

Bu örnekte koşullar sırasıyla değerlendirilir:

- Yaş 20'den küçükse ilk blok çalışır.
- İlk koşul sağlanmıyor ancak yaş 20 ile 60 arasındaysa ikinci blok çalışır.
- Önceki koşulların hiçbiri sağlanmıyorsa `else` bloğu çalışır.

**Not:** Birden fazla `else if` bloğu kullanabiliriz. Koşullar yukarıdan aşağıya doğru kontrol edilir ve doğru olan ilk koşulun bloğu çalıştırılır. Sonraki koşullar değerlendirilmez.

## If Expression (If İfadesi)

Kotlin'de `if` yalnızca bir koşullu kontrol yapısı (statement) olarak değil, aynı zamanda bir ifade (expression) olarak da kullanılabilir.

Bir expression, değerlendirildiğinde bir değer üretir. Bu nedenle `if` yapısını bir değişkene atayabilir veya bir fonksiyonun dönüş değeri olarak kullanabiliriz.

### If İfadesini Değişkene Atama

```kotlin
val age = 20

val result = if (age >= 18) {
    "Reşit"
} else {
    "Reşit değil"
}

println(result)
```

Bu örnekte `if` yapısı koşulun sonucuna göre bir değer üretir ve bu değer `result` değişkenine atanır.

### If İfadesinde Birden Fazla Satır Kullanımı

`if` ve `else` bloklarında birden fazla işlem gerçekleştirilebilir. Bu durumda bloğun son ifadesinin değeri, `if` ifadesinin sonucu olur.

```kotlin
val price = 1500

val finalPrice = if (price >= 1000) {
    println("İndirim uygulanıyor.")
    price * 0.9
} else {
    println("İndirim uygulanmıyor.")
    price.toDouble()
}

println(finalPrice)
```

Bu örnekte her iki blok da bir değer üretir ve son ifade `finalPrice` değişkenine atanır.

**Önemli:** Kotlin'de `if` expression olarak kullanıldığında `else` bloğu zorunludur. Çünkü ifadenin her iki olası durumda da bir değer üretmesi gerekir.

## İç İçe If Yapısı (Nested If)

Bir koşulun sağlanmasının ardından başka bir koşulu kontrol etmemiz gerekebilir. Bu durumda bir `if` bloğunun içerisinde başka bir `if` yapısı kullanabiliriz.

```kotlin
var age = 25
var hasPermission = true

if (age >= 18) {
    if (hasPermission) {
        println("İşlem gerçekleştirilebilir.")
    }
}
```

Bu örnekte önce yaş kontrol edilir. Yaş koşulu sağlanırsa ikinci koşul, yani izin durumu kontrol edilir. Her iki koşul da doğru olduğunda mesaj ekrana yazdırılır.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı doğrulama:** Kullanıcının giriş bilgilerinin geçerli olup olmadığını kontrol etme.
- **Yetkilendirme:** Kullanıcının belirli bir işlemi gerçekleştirmek için gerekli yetkiye sahip olup olmadığını kontrol etme.
- **Yaş kontrolü:** Kullanıcının yaşına göre farklı işlemler gerçekleştirme.
- **Alışveriş uygulamaları:** Sepet tutarına veya stok durumuna göre farklı işlemler uygulama.
- **Bankacılık işlemleri:** İşlem günü ve saatine göre para transferinin gerçekleştirilip gerçekleştirilemeyeceğini belirleme.