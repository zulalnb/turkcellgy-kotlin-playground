# Abstract Classes and Interfaces (Soyut Sınıflar ve Arayüzler)

Kalıtım yapısında bazı durumlarda bir sınıftan doğrudan nesne oluşturulmasını istemeyebiliriz. Bunun yerine ortak özellikleri ve davranışları tanımlayan, yalnızca diğer sınıflara temel oluşturan yapılar kullanmak isteyebiliriz.

Kotlin'de bu amaçla **Abstract Class (Soyut Sınıf)** ve **Interface (Arayüz)** yapıları kullanılır.

## Abstract Class (Soyut Sınıf)

Abstract class, doğrudan nesne oluşturulmasını engelleyen ve diğer sınıflara temel oluşturmak için kullanılan sınıftır.

Bir sınıfın abstract olarak tanımlanması için `abstract` anahtar kelimesi kullanılır.

### Söz Dizimi

```kotlin id="u8q6tx"
abstract class ClassName {
    // Sınıfın özellikleri ve fonksiyonları
}
```

Abstract sınıflardan doğrudan nesne oluşturulamaz:

```kotlin id="0t9s3d"
abstract class Shape {
}

// Hata: Abstract sınıftan nesne oluşturulamaz.
// val shape = Shape()
```

Abstract sınıflar, diğer sınıflar tarafından kalıtım alınarak kullanılabilir.

```kotlin id="4n6j5z"
abstract class Shape {
    var color: String = ""
}

class Square : Shape() {
    var edge: Float = 0f
}
```

Burada `Shape` sınıfından doğrudan nesne oluşturulamaz. Ancak `Square` sınıfı `Shape` sınıfından kalıtım alabilir ve onun özelliklerini kullanabilir.

Abstract sınıflar hem normal property ve fonksiyonlar hem de abstract üyeler içerebilir. Abstract üyelerin gövdeleri bulunmaz ve alt sınıflarda uygulanmaları gerekir.

## Interface (Arayüz)

Interface, sınıfların belirli özellik ve davranışları uygulamasını sağlayan bir yapıdır.

Bir sınıfın hangi özelliklere ve fonksiyonlara sahip olması gerektiğini tanımlamak için kullanılabilir.

### Söz Dizimi

```kotlin id="q8w4kp"
interface InterfaceName {
    fun functionName()
}
```

Interface içerisinde fonksiyonların yalnızca tanımları bulunabileceği gibi, gövdesi olan fonksiyonlar da tanımlanabilir.

Interface içerisindeki property'lerin ise backing field'ı bulunmaz. Bu nedenle property'ler doğrudan başlangıç değeriyle saklanamaz; bunları uygulayan sınıf gerekli getter ve setter davranışlarını sağlamalıdır.

### Kullanım Örneği

Bir kalem ve el feneri özelliklerini farklı arayüzler olarak tanımlayalım:

```kotlin id="p3g7hw"
interface Pen {
    var inkColor: String?

    fun write() {
        println("Yazı yazılıyor.")
    }
}

interface Torch {
    var batteryCount: Int?

    fun turnOn()
    fun turnOff()
}
```

Burada:

- `Pen`, kalem davranışını temsil eder.
- `Torch`, el feneri davranışını temsil eder.
- `write()` gövdeli bir fonksiyondur.
- `turnOn()` ve `turnOff()` gövdesiz fonksiyonlardır.
- `inkColor` ve `batteryCount` property'lerinin uygulayan sınıfta karşılanması gerekir.

Bir sınıf, birden fazla interface'i uygulayabilir.

```kotlin id="x4m6vz"
class TorchPen : Torch, Pen {
    override var inkColor: String? = null
    override var batteryCount: Int? = null

    override fun turnOn() {
        println("El feneri açıldı.")
    }

    override fun turnOff() {
        println("El feneri kapatıldı.")
    }
}
```

`TorchPen` sınıfı hem `Torch` hem de `Pen` interface'ini uygular.

- `override` ile interface içerisinde tanımlanan property ve fonksiyonlar uygulanır.
- `write()` fonksiyonunun gövdesi zaten bulunduğu için yeniden tanımlanması zorunlu değildir.
- `turnOn()` ve `turnOff()` fonksiyonlarının gövdeleri olmadığı için sınıfta uygulanmaları gerekir.

## Abstract Class ve Interface Arasındaki Farklar

| Özellik | Abstract Class | Interface |
|---|---|---|
| Nesne oluşturma | Doğrudan oluşturulamaz | Doğrudan oluşturulamaz |
| Kalıtım / uygulama | Bir sınıf yalnızca bir sınıftan kalıtım alabilir | Bir sınıf birden fazla interface uygulayabilir |
| Constructor | Constructor içerebilir | Constructor içermez |
| Property | Backing field içerebilir | Backing field içermez |
| Fonksiyon | Gövdeli veya abstract olabilir | Gövdeli veya gövdesiz olabilir |

Kotlin'de bir sınıf yalnızca tek bir sınıftan kalıtım alabilir. Ancak birden fazla interface uygulayabilir. Bu sayede farklı davranışları aynı sınıfta bir araya getirebiliriz.

## Gerçek Hayatta Kullanım Alanları

- **Shape:** Kare, dikdörtgen ve daire gibi şekiller için ortak bir temel oluşturmak.
- **PaymentMethod:** Kredi kartı, banka kartı ve dijital cüzdan gibi ödeme yöntemlerinin uygulaması gereken davranışları belirlemek.
- **Drawable:** Çizilebilir nesnelerin uygulaması gereken çizim davranışını tanımlamak.
- **Torch ve Pen:** Bir nesnenin birden fazla farklı davranışı uygulamasını sağlamak.

Abstract class, ortak bir temel sınıf oluşturmak ve bu sınıftan nesne oluşturulmasını engellemek için kullanılır. Interface ise farklı sınıfların belirli özellik ve davranışları uygulamasını sağlayan bir sözleşme görevi görür.