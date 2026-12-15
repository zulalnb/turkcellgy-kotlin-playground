# When (Koşullu İfade)

Kotlin'de karar verme yapılarından biri de `when` ifadesidir. Diğer programlama dillerinde bulunan `switch-case` yapısına benzer şekilde çalışır.

`when`, bir değeri veya ifadeyi farklı seçeneklerle karşılaştırarak uygun kod bloğunun çalıştırılmasını sağlar.

## When Yapısı

`when` yapısında öncelikle kontrol edilecek değer parantez içerisinde belirtilir. Ardından bu değerin karşılaştırılacağı durumlar yazılır. Her durumun sonuna `->` (ok) işareti eklenir ve çalıştırılacak kod bloğu belirtilir.

```kotlin
when (value) {
    condition1 -> {
        // İlk koşul sağlandığında çalıştırılacak kodlar
    }
    condition2 -> {
        // İkinci koşul sağlandığında çalıştırılacak kodlar
    }
    else -> {
        // Hiçbir koşul sağlanmadığında çalıştırılacak kodlar
    }
}
```

Örneğin:

```kotlin
var number = 3

when (number) {
    1 -> println("Bir")
    2 -> println("İki")
    3 -> println("Üç")
    else -> println("Geçersiz sayı")
}
```

Bu örnekte `number` değişkeninin değeri sırasıyla kontrol edilir. Değer `3` olduğu için üçüncü durumun kodu çalıştırılır.

## Birden Fazla Durum İçin Aynı İşlemi Gerçekleştirme

Birden fazla değerde aynı işlemi gerçekleştirmek istediğimizde değerleri virgülle ayırarak yazabiliriz.

```kotlin
var day = 6

when (day) {
    1, 2, 3, 4, 5 -> println("Hafta içi")
    6, 7 -> println("Hafta sonu")
    else -> println("Geçersiz gün")
}
```

Bu örnekte `day` değişkeninin değeri 1 ile 5 arasındaysa hafta içi, 6 veya 7 ise hafta sonu mesajı görüntülenir.

## Aralık Kontrolü (Range)

`when` içerisinde belirli bir değer aralığını kontrol etmek için `in` operatörünü kullanabiliriz.

```kotlin
var number = 4

when (number) {
    in 1..5 -> println("1 ile 5 arasında")
    in 6..10 -> println("6 ile 10 arasında")
    else -> println("Aralık dışında")
}
```

`1..5` ifadesi 1, 2, 3, 4 ve 5 değerlerini kapsar. `in` operatörü, kontrol edilen değerin belirtilen aralıkta bulunup bulunmadığını kontrol eder.

Bir değerin belirtilen aralıkta bulunmadığını kontrol etmek için `!in` kullanabiliriz.

```kotlin
var number = 12

when (number) {
    in 1..5 -> println("1 ile 5 arasında")
    !in 1..5 -> println("1 ile 5 aralığında değil")
}
```

Bu örnekte `number` değeri 1 ile 5 arasında olmadığı için ikinci durumun kodu çalışır.

## Else Kullanımı

`else`, belirtilen durumlardan hiçbirinin eşleşmediği durumda çalıştırılacak kod bloğunu ifade eder.

```kotlin
var score = 85

when (score) {
    100 -> println("Mükemmel")
    90 -> println("Çok iyi")
    80 -> println("İyi")
    else -> println("Belirtilen değerlerle eşleşmedi")
}
```

`else` zorunlu değildir. Ancak tüm olası durumların ele alınmadığı bir `when` ifadesinde, ifadenin kullanıldığı bağlama göre tüm durumları kapsamak gerekebilir. Özellikle bir değer üreten `when` ifadelerinde tüm olasılıkların karşılanması önemlidir.

## When Expression (When İfadesi)

Kotlin'de `when` yalnızca koşullu kontrol yapısı olarak değil, aynı zamanda bir ifade (expression) olarak da kullanılabilir.

Bir expression değerlendirildiğinde bir değer üretir. Bu nedenle `when` yapısını bir değişkene atayabilir veya bir fonksiyonun dönüş değeri olarak kullanabiliriz.

### When İfadesini Değişkene Atama

```kotlin
val statusCode = 404

val statusMessage = when (statusCode) {
    200 -> "Başarılı"
    404 -> "Sayfa bulunamadı"
    500 -> "Sunucu hatası"
    else -> "Bilinmeyen hata"
}

println(statusMessage)
```

Bu örnekte `when` ifadesi, `statusCode` değerine göre bir sonuç üretir ve bu sonuç `statusMessage` değişkenine atanır.

### When İfadesinde Birden Fazla Satır Kullanımı

`when` dallarında birden fazla işlem gerçekleştirebiliriz. Bu durumda dalın son ifadesinin değeri, `when` ifadesinin sonucu olur.

```kotlin
val orderStatus = 2

val message = when (orderStatus) {
    1 -> {
        println("Sipariş hazırlanıyor.")
        "Hazırlanıyor"
    }
    2 -> {
        println("Sipariş kargoya verildi.")
        "Kargoda"
    }
    3 -> {
        println("Sipariş teslim edildi.")
        "Teslim edildi"
    }
    else -> "Bilinmeyen sipariş durumu"
}

println(message)
```

Bu örnekte eşleşen dal içerisindeki işlemler gerçekleştirilir ve bloğun son ifadesi `message` değişkenine atanır.

**Önemli:** `when` expression olarak kullanıldığında tüm olası durumları karşılamalıdır. Aksi durumda derleyici hata verir. `else` dalı bu kapsamı tamamlamak için kullanılabilir. Ancak `enum` ve `sealed` gibi tüm olasılıkların derleyici tarafından bilindiği yapılarda bütün durumlar ayrı ayrı ele alınmışsa `else` kullanmak zorunlu değildir.

## İç İçe When Yapısı (Nested When)

Bir `when` yapısının içerisinde başka bir `when` yapısı kullanabiliriz. Bu sayede birden fazla değişkene veya duruma göre karar verebiliriz.

```kotlin
var userType = 2
var isActive = true

when (userType) {
    1 -> println("Yönetici")
    2 -> {
        when (isActive) {
            true -> println("Aktif kullanıcı")
            false -> println("Pasif kullanıcı")
        }
    }
    else -> println("Bilinmeyen kullanıcı tipi")
}
```

Bu örnekte öncelikle kullanıcının tipi kontrol edilir. Kullanıcı tipi `2` olduğunda ikinci `when` yapısına geçilir ve kullanıcının aktif olup olmadığı kontrol edilir.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı rolleri:** Yönetici, editör veya standart kullanıcı gibi farklı rollere göre işlem gerçekleştirme.
- **Haftanın günleri:** Gün numarasına göre hafta içi veya hafta sonu bilgisi gösterme.
- **Sipariş durumları:** Siparişin hazırlanıyor, kargoda veya teslim edildi gibi durumlarına göre farklı mesajlar gösterme.
- **Ödeme yöntemleri:** Kredi kartı, banka kartı veya havale gibi ödeme yöntemlerine göre farklı işlemler gerçekleştirme.
- **Uygulama navigasyonu:** Kullanıcının seçtiği menü veya ekran türüne göre ilgili işlemi gerçekleştirme.