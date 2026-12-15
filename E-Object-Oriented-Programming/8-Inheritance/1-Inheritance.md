# Inheritance (Kalıtım)

Nesne tabanlı programlamada gerçek hayattaki nesneleri modellemek için sınıflardan yararlanırız. Ancak gerçek hayatta birçok nesne ortak özelliklere ve davranışlara sahiptir.

Bu ortak özellikleri her sınıfta tekrar tekrar tanımlamak yerine kalıtım yapısını kullanabiliriz.

**Inheritance (Kalıtım)**, bir sınıfın başka bir sınıfın özelliklerini ve fonksiyonlarını devralmasını sağlayan yapıdır.

Kalıtımda:

- **Superclass (Üst Sınıf):** Özelliklerini ve fonksiyonlarını diğer sınıflara aktaran sınıftır.
- **Subclass (Alt Sınıf):** Başka bir sınıftan kalıtım alan sınıftır.

## Kalıtımın Amacı

Örneğin bilgisayarları modellediğimizi düşünelim. Dizüstü bilgisayarlar ve masaüstü bilgisayarlar farklı türler olsa da bilgisayar olma özelliğini paylaşırlar.

Her iki sınıfta da ortak özellikleri yeniden tanımlamak yerine bunları bir üst sınıfta toplayabiliriz.

Böylece ortak özellikleri tek bir yerden yönetebilir, alt sınıflarda ise kendilerine özgü özellikleri tanımlayabiliriz.

## Kotlin'de Kalıtım Tanımlama

Kotlin'de bir sınıfın başka bir sınıftan kalıtım alabilmesi için üst sınıfın `open` anahtar kelimesiyle tanımlanması gerekir.

Sınıflar Kotlin'de varsayılan olarak `final` durumundadır. Bu nedenle `open` kullanılmadan bir sınıftan kalıtım alınamaz.

### Söz Dizimi

```kotlin
open class SuperClass {
    // Üst sınıfın özellikleri ve fonksiyonları
}

class SubClass : SuperClass() {
    // Alt sınıfa ait özellikler ve fonksiyonlar
}
```

Alt sınıf tanımlanırken iki nokta (`:`) kullanılır ve ardından üst sınıf belirtilir.

### Kullanım Örneği

Bilgisayarları modelleyen bir yapı oluşturalım:

```kotlin
open class Computer {
    var processor: String = ""
    var ram: Int = 0
    var storage: Int = 0
}

class Laptop : Computer() {
    var batteryCapacity: Int = 0
}

class Desktop : Computer() {
    var caseType: String = ""
}
```

Burada:

- `Computer`, üst sınıftır.
- `Laptop` ve `Desktop`, `Computer` sınıfından kalıtım alan alt sınıflardır.
- `processor`, `ram` ve `storage` özellikleri üst sınıfta tanımlanmıştır.
- `batteryCapacity`, yalnızca `Laptop` sınıfına aittir.
- `caseType`, yalnızca `Desktop` sınıfına aittir.

Alt sınıflardan oluşturulan nesneler hem üst sınıftan devraldıkları hem de kendi sınıflarında tanımlanan özelliklere erişebilir.

```kotlin
val laptop = Laptop()

laptop.processor = "Intel Core i7"
laptop.ram = 16
laptop.storage = 512
laptop.batteryCapacity = 6000

val desktop = Desktop()

desktop.processor = "AMD Ryzen 7"
desktop.ram = 32
desktop.storage = 1000
desktop.caseType = "Mid Tower"

println(laptop.processor) // Intel Core i7
println(desktop.processor) // AMD Ryzen 7
```

Böylece ortak bilgisayar özelliklerini tek bir sınıfta tanımlamış olduk. Alt sınıflar bu özellikleri yeniden yazmadan kullanabilir.

## Gerçek Hayatta Kullanım Alanları

- **Computer:** Laptop ve masaüstü bilgisayarların ortak özelliklerini tanımlamak.
- **Vehicle:** Otomobil, motosiklet ve otobüs gibi araçların ortak özelliklerini tanımlamak.
- **Employee:** Yazılımcı, yönetici ve diğer çalışan türlerinin ortak bilgilerini tanımlamak.
- **Shape:** Kare, dikdörtgen ve daire gibi geometrik şekillerin ortak özelliklerini tanımlamak.

Kalıtım sayesinde ortak özellikleri ve davranışları üst sınıflarda toplayarak kod tekrarını azaltabilir ve sınıflar arasında hiyerarşik bir ilişki kurabiliriz.