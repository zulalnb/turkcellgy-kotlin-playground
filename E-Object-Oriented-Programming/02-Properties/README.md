# Properties and Fields (Özellikler ve Alanlar)

Bir önceki dosyada sınıf kavramını ve sınıfları nasıl tanımlayabildiğimizi öğrenmiştik. Sınıfların içerisinde özellikler (properties) tanımlayabildiğimizden de bahsetmiştik.

**Property**, bir nesnenin sahip olduğu özellikleri temsil eder. Örneğin bir sandalyenin ayak sayısı, modeli ve ayak uzunluğu birer property olabilir.

Kotlin'de sınıf içerisinde tanımladığımız property'lerin bir başlangıç değeri olmalı veya `abstract` olarak tanımlanmalıdır. `abstract` konusunu ilerleyen bölümlerde inceleyeceğiz.

## Property Tanımlama

Sınıf içerisinde property tanımlarken değişkenlerde kullandığımız `val` ve `var` anahtar kelimelerinden yararlanırız.

### Syntax

```kotlin
class ClassName {
    var propertyName: DataType = initialValue
}
```

- `var`: Property'nin değerinin değiştirilebilmesini sağlar.
- `val`: Property'nin yeniden atanmasını engeller.
- `propertyName`: Property'nin adıdır.
- `DataType`: Property'nin veri tipidir.
- `initialValue`: Property'nin başlangıç değeridir.

Örneğin bir sandalye sınıfı oluşturalım:

```kotlin
class Chair {
    var legCount: Int = 0
    var model: String = ""
    var legLength: Int = 0
}
```

## Property Kullanımı

Bir sınıftan nesne oluşturduktan sonra o nesnenin property'lerine nokta (`.`) operatörüyle erişebiliriz.

```kotlin
class Chair {
    var legCount: Int = 0
    var model: String = ""
    var legLength: Int = 0
}

val officeChair = Chair()
officeChair.legCount = 4
officeChair.model = "Marcus"

val gamingChair = Chair()
gamingChair.legCount = 6
gamingChair.model = "Xdrive"

println(officeChair.model) // Marcus
println(gamingChair.model) // Xdrive

officeChair.legLength = 30
println(officeChair.legLength) // 30
```

Yukarıdaki örnekte aynı `Chair` sınıfından iki farklı nesne oluşturduk. Her nesnenin property değerleri birbirinden bağımsızdır.

`officeChair` nesnesinin `model` değerini değiştirmek, `gamingChair` nesnesinin `model` değerini etkilemez.

## Gerçek Hayatta Kullanım Alanları

Property'ler, uygulamalarda modellediğimiz nesnelerin verilerini tutmak için kullanılır.

Örneğin:

- **E-ticaret uygulamaları:** `Product` sınıfında ürün adı, fiyatı, stok miktarı ve ürün kodu gibi bilgiler property olarak tanımlanabilir.
- **Kullanıcı yönetimi:** `User` sınıfında kullanıcı adı, e-posta adresi ve profil bilgileri tutulabilir.
- **Bankacılık uygulamaları:** `BankAccount` sınıfında hesap numarası, bakiye ve hesap türü gibi bilgiler tanımlanabilir.
- **Oyun geliştirme:** `Character` sınıfında karakterin adı, can puanı, seviyesi ve hareket hızı gibi bilgiler tutulabilir.
- **Rezervasyon sistemleri:** `Reservation` sınıfında rezervasyon tarihi, kişi sayısı ve rezervasyon durumu gibi bilgiler tanımlanabilir.

Bu sayede her nesne, oluşturulduğu sınıfta tanımlanan ortak property'lere sahip olur. Ancak bu property'lerin değerleri nesneden nesneye farklılık gösterebilir.

## Property ve Field Arasındaki İlişki

Property ve field kavramları birbiriyle ilişkili olsa da Kotlin'de tamamen aynı anlama gelmez.

**Property**, sınıfın dışından erişilebilen özellikleri temsil eder. Okuma ve yazma işlemleri property üzerinden gerçekleştirilir.

**Field** ise property'nin değerini saklamak için kullanılan arka plan alanıdır (backing field).

Kotlin'de her property için mutlaka ayrı bir backing field oluşturulmaz. Örneğin yalnızca başka bir değerden hesaplanan bir property, backing field kullanmadan da tanımlanabilir.

Bu nedenle Kotlin'de property kavramını field ile tamamen aynı kabul etmemeliyiz.

## Genel Değerlendirme

Property'ler, nesnelerin sahip olduğu verileri tanımlamamızı ve bu verilere nesneler üzerinden erişmemizi sağlar.

İlerleyen konularda property'lerin okunmasını ve değiştirilmesini kontrol etmek için kullanılan `getter`, `setter` ve erişim kısıtlamalarını inceleyeceğiz.