# Companion Object (Eşlik Eden Nesne)

Bazı durumlarda bir sınıfın property ve fonksiyonlarına herhangi bir nesne oluşturmadan, doğrudan sınıf adı üzerinden erişmek isteyebiliriz.

Java gibi dillerde bu amaçla `static` anahtar kelimesi kullanılır. Kotlin'de ise doğrudan `static` anahtar kelimesi bulunmaz. Bunun yerine `companion object` yapısı kullanılır.

## Static Kavramı

Şu ana kadar sınıflar oluşturarak bu sınıflardan nesneler ürettik. Nesnelere bağlı olarak değişkenlik gösteren property ve fonksiyonları kullandık.

Ancak bazı durumlarda bir sınıfın içerisindeki property ve fonksiyonların belirli bir nesneye bağlı olmasına gerek yoktur.

Örneğin matematiksel işlemler gerçekleştiren bir sınıf düşünelim. Bu sınıf içerisinde dairenin çevresini hesaplayan bir fonksiyon bulunsun. Dairenin çevresini hesaplamak için gerekli parametreleri verdiğimizde sonuç her zaman aynı matematiksel formüle göre hesaplanır. Bu işlem için her defasında `Calculation` sınıfından yeni bir nesne oluşturmamız gerekmez.

Java gibi dillerde bu tür üyeler `static` olarak tanımlanabilir. Böylece sınıftan bir nesne oluşturmadan, doğrudan sınıf adı üzerinden kullanılabilirler.

Statik üyelerin bellek kullanımıyla ilgili bir dezavantajı da vardır. Statik olarak tanımlanan değişkenler, ilgili sınıftan nesne oluşturulup oluşturulmadığına bağlı olmadan, sınıfın yüklenmesiyle birlikte bellekte yer alabilir. Dolayısıyla nadiren kullanılan veya hiç ihtiyaç duyulmayan statik değişkenler de uygulamanın yaşam döngüsü boyunca bellek kullanabilir.

Kotlin'de Java'daki gibi doğrudan `static` üyeler tanımlanamaz. Bunun yerine aynı kullanım ihtiyacını karşılamak için `companion object` yapısı sunulmuştur.

## Companion Object

`companion object`, bir sınıfın içerisinde tanımlanan ve sınıf adı üzerinden erişilebilen bir nesnedir.

İçerisinde property ve fonksiyonlar tanımlanabilir. Bu üyelere erişmek için sınıftan ayrıca bir nesne oluşturmaya gerek yoktur.

### Söz Dizimi

```kotlin
class ClassName {
    companion object {
        var propertyName: DataType = initialValue

        fun functionName() {
            // İşlemler
        }
    }
}
```

### Kullanım Örneği

```kotlin
class Calculation {
    companion object {
        var number: Int = 10

        fun calculateSquare() {
            println(number * number)
        }
    }
}
```

Companion Object içerisinde tanımlanan property ve fonksiyonlara sınıf adı üzerinden erişilebilir:

```kotlin
Calculation.number = 5
Calculation.calculateSquare()

// 25
```

Burada `Calculation` sınıfından bir nesne oluşturulmadan, `companion object` üyelerine erişilmiştir.

Bir sınıf içerisinde yalnızca bir `companion object` tanımlanabilir. İsim verilmeden tanımlanması mümkündür; isim verilirse bu isim üzerinden de erişilebilir.

## Object Declaration

Kotlin'de yalnızca bir nesneye ihtiyaç duyduğumuz durumlarda `object` anahtar kelimesiyle doğrudan nesne tanımlayabiliriz. Bu yapıya *Object Declaration* denir.

Object Declaration ile oluşturulan nesne singleton yapısındadır. Yani ilgili tanımlama için tek bir nesne bulunur ve bu nesneye tanımlandığı isim üzerinden erişilir.

### Söz Dizimi

```kotlin
object ObjectName {
    var propertyName: DataType = initialValue

    fun functionName() {
        // İşlemler
    }
}
```

### Kullanım Örneği

```kotlin
object AppSettings {
    var language: String = "Türkçe"

    fun showLanguage() {
        println(language)
    }
}
```

Object Declaration üyelerine doğrudan nesnenin adı üzerinden erişilir:

```kotlin
AppSettings.language = "English"
AppSettings.showLanguage()

// English
```

`AppSettings` için ayrıca bir nesne oluşturulmasına gerek yoktur. Tanımlanan tek nesne uygulama içerisinde ortak olarak kullanılır.

## Companion Object ve Object Declaration Arasındaki Fark

| Özellik | Companion Object | Object Declaration |
|---|---|---|
| Tanımlandığı yer | Bir sınıfın içerisinde | Bağımsız olarak |
| Erişim | Sınıf adı üzerinden | Nesne adı üzerinden |
| Nesne oluşturma | Sınıfa eşlik eden tek nesne | Tekil nesne |
| Kullanım amacı | Sınıfa bağlı ortak üyeler | Bağımsız, ortak nesne |

`companion object`, bir sınıfa ait ortak property ve fonksiyonları sınıf adı üzerinden kullanmamızı sağlar. `object` ise herhangi bir sınıfa bağlı olmadan tek bir nesne tanımlamak için kullanılır.

## Gerçek Hayatta Kullanım Alanları

- **AppSettings:** Uygulamanın dil, tema ve yapılandırma ayarlarını ortak bir noktadan yönetmek.
- **DatabaseManager:** Veritabanı işlemlerini yöneten ortak bir nesne oluşturmak.
- **Calculation:** Nesne oluşturmaya gerek duyulmayan matematiksel hesaplamaları gerçekleştirmek.
- **Constants:** Uygulama genelinde kullanılan sabit değerleri bir arada tutmak.

Kotlin'de `companion object` ve `object` yapıları, sınıftan bağımsız veya ortak erişime ihtiyaç duyulan üyeleri yönetmemizi sağlar.