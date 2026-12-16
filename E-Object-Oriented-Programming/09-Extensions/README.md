# Extension Functions

Extension fonksiyonlar, mevcut bir sınıfın tanımını değiştirmeden o sınıfa yeni işlevler kazandırmamızı sağlar.

Kotlin'in kendi kütüphanesinde bulunan sınıflara veya sonradan eklediğimiz kütüphanelerdeki sınıflara doğrudan müdahale etmek istemediğimiz durumlarda extension fonksiyonlardan yararlanabiliriz.

## Extension Function Tanımlama

Bir extension fonksiyon tanımlarken fonksiyon adından önce genişletmek istediğimiz sınıfın adını ve nokta (`.`) işaretini kullanırız.

```kotlin
fun ClassName.functionName() {
    // Fonksiyon gövdesi
}
```

Örneğin, bir ürünün indirimli fiyatını hesaplayan fonksiyonu `Product` sınıfına extension olarak ekleyebiliriz:

```kotlin
class Product(
    val name: String,
    val price: Double
)

fun Product.calculateDiscountedPrice(discountRate: Double): Double {
    return price - (price * discountRate / 100)
}

val product = Product("Keyboard", 2500.0)

println(product.calculateDiscountedPrice(20.0))

// 2000.0
```

Burada `Product` sınıfının tanımını değiştirmeden bu sınıfın nesneleri üzerinden çağırabileceğimiz `calculateDiscountedPrice()` fonksiyonunu tanımladık.

Extension fonksiyonları yalnızca kendi yazdığımız sınıflarda değil, Kotlin'in standart kütüphanesindeki sınıflarda da kullanabiliriz.

## Mevcut Fonksiyonlarla İsim Çakışması

Bir sınıfın içerisinde tanımlanmış bir fonksiyon ile aynı imzaya sahip bir extension fonksiyon varsa sınıfın kendi fonksiyonu önceliklidir.

```kotlin
class Order {
    fun getStatus(): String {
        return "Sipariş hazırlanıyor."
    }
}

fun Order.getStatus(): String {
    return "Sipariş durumu bilinmiyor."
}

val order = Order()

println(order.getStatus())

// Sipariş hazırlanıyor.
```

Bu örnekte hem `Order` sınıfının içerisinde hem de sınıfın dışında aynı imzaya sahip `getStatus()` fonksiyonu tanımlanmıştır.

Fonksiyon çağrıldığında sınıfın kendi üyesi öncelikli olduğu için extension fonksiyon kullanılmaz.

## Standart Kütüphane Sınıflarında Extension Kullanımı

Extension fonksiyonları Kotlin'in mevcut sınıfları üzerinde de tanımlayabiliriz.

Örneğin, bir URL'nin başına `https://` ekleyen bir extension fonksiyon tanımlayabiliriz:

```kotlin
fun String.addHttps(): String {
    return if (startsWith("https://")) {
        this
    } else {
        "https://$this"
    }
}

val website = "example.com"

println(website.addHttps())

// https://example.com
```

Burada `String` sınıfının tanımını değiştirmeden, String nesneleri üzerinden çağırabileceğimiz `addHttps()` fonksiyonunu oluşturduk.

## Extension Fonksiyonların Çalışma Mantığı

Extension fonksiyonlar gerçekte genişlettikleri sınıfa yeni bir üye eklemez. Yalnızca o sınıfın nesneleri üzerinden çağrılabilecek ek fonksiyonlar tanımlamamızı sağlar.

Extension fonksiyonlar derleme zamanında, çağrının yapıldığı değişkenin bildirilen türüne göre çözülür. Bu nedenle sınıfın mevcut üyelerini geçersiz kılmaz veya override etmezler.

> **Önemli:** Bir sınıfın kendi üyesi ile aynı imzaya sahip bir extension fonksiyon tanımlanırsa sınıfın kendi üyesi önceliklidir. Extension fonksiyonlar, kalıtım yoluyla gelen fonksiyonları override etmek için kullanılmaz.

## Gerçek Hayatta Kullanım Alanları

- **Mevcut sınıflara yardımcı işlevler eklemek:** Kendi yazmadığımız veya değiştiremediğimiz sınıflara ek işlevler kazandırmak.
- **Kod tekrarını azaltmak:** Sık kullanılan işlemleri extension function hâline getirerek farklı yerlerde yeniden kullanmak.
- **Kod okunabilirliğini artırmak:** Yardımcı fonksiyonları, işlem yaptıkları nesnenin bir parçasıymış gibi çağırabilmek.
- **Dönüştürme ve biçimlendirme işlemleri:** String, sayı, tarih veya koleksiyonlar üzerinde sık kullanılan dönüşümleri kolaylaştırmak.