# Overriding (Geçersiz Kılma)

Kalıtım sayesinde alt sınıflar, üst sınıflarda tanımlanan özellikleri ve fonksiyonları devralabilir. Ancak bazı durumlarda alt sınıfın, üst sınıftan miras aldığı bir fonksiyonun davranışını değiştirmesi gerekebilir.

**Overriding (Geçersiz Kılma)**, alt sınıfın üst sınıfta tanımlanmış bir fonksiyonu yeniden tanımlamasıdır.

Bu sayede alt sınıflar, üst sınıftan gelen fonksiyonları kendi ihtiyaçlarına göre özelleştirebilir.

## Open Anahtar Kelimesi

Kotlin'de sınıflar ve fonksiyonlar varsayılan olarak `final` durumundadır. Yani başka bir sınıftan kalıtım alınmasına veya bir fonksiyonun alt sınıfta yeniden tanımlanmasına izin verilmez.

Bir fonksiyonun alt sınıfta yeniden tanımlanabilmesi için üst sınıfta `open` anahtar kelimesiyle tanımlanması gerekir.

```kotlin
open class Shape {
    open fun printInfo() {
        println("Bu bir şekildir.")
    }
}
```

Burada:

- `open class Shape`, sınıftan kalıtım alınmasına izin verir.
- `open fun printInfo()`, fonksiyonun alt sınıflarda yeniden tanımlanabilmesini sağlar.

## Override Anahtar Kelimesi

Üst sınıfta `open` olarak tanımlanmış bir fonksiyonu alt sınıfta yeniden tanımlamak için `override` anahtar kelimesi kullanılır.

### Kullanım Örneği

```kotlin
open class Shape {
    open fun printInfo() {
        println("Bu bir şekildir.")
    }
}

class Square : Shape() {
    override fun printInfo() {
        println("Bu bir karedir.")
    }
}

class Rectangle : Shape() {
    override fun printInfo() {
        println("Bu bir dikdörtgendir.")
    }
}
```

Alt sınıflardan oluşturulan nesneler üzerinden aynı fonksiyon çağrıldığında, ilgili sınıfta yeniden tanımlanan fonksiyon çalışır.

```kotlin
val square = Square()
square.printInfo()

// Bu bir karedir.

val rectangle = Rectangle()
rectangle.printInfo()

// Bu bir dikdörtgendir.
```

Burada `Square` ve `Rectangle` sınıfları, `Shape` sınıfından miras aldıkları `printInfo()` fonksiyonunu kendi davranışlarına göre yeniden tanımlamıştır.

## Super Anahtar Kelimesi

Overriding işlemi sırasında üst sınıfta bulunan fonksiyonun orijinal davranışını tamamen değiştirmek zorunda değiliz. İhtiyaç duyduğumuzda `super` anahtar kelimesiyle üst sınıftaki fonksiyonu çağırabilir ve üzerine yeni işlemler ekleyebiliriz.

```kotlin
open class Shape {
    open fun printInfo() {
        println("Bu bir şekildir.")
    }
}

class Rectangle : Shape() {
    override fun printInfo() {
        super.printInfo()
        println("Bu bir dikdörtgendir.")
    }
}
```

```kotlin
val rectangle = Rectangle()
rectangle.printInfo()

// Bu bir şekildir.
// Bu bir dikdörtgendir.
```

Burada:

- `override`, üst sınıftaki fonksiyonun yeniden tanımlandığını belirtir.
- `super.printInfo()`, üst sınıftaki orijinal fonksiyonu çağırır.
- Ardından alt sınıfa özgü işlem gerçekleştirilir.

Böylece üst sınıfın mevcut davranışını koruyarak alt sınıfa yeni davranışlar ekleyebiliriz.

## Gerçek Hayatta Kullanım Alanları

- **Shape:** Kare, dikdörtgen ve daire gibi şekillerin kendilerine özgü bilgilerini göstermek.
- **Vehicle:** Otomobil ve motosiklet sınıflarında ortak bir fonksiyonun farklı davranmasını sağlamak.
- **Employee:** Farklı çalışan türlerinin görev veya sorumluluk bilgilerini kendi yapılarına göre göstermesini sağlamak.

Overriding, kalıtım yoluyla devralınan fonksiyonların alt sınıflarda özelleştirilmesini sağlar. `super` ise ihtiyaç duyulduğunda üst sınıfın orijinal davranışını koruyarak yeni işlemler eklememize yardımcı olur.