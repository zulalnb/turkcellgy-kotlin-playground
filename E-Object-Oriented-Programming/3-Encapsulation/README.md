# Encapsulation (Kapsülleme)

Bir önceki konuda sınıfların içerisinde property tanımlamayı ve nesneler üzerinden bu property'lere erişmeyi öğrenmiştik.

Ancak property'lerimize herhangi bir kısıtlama getirmediğimizde istenmeyen değerlerin atanmasına engel olamayız.

Örneğin bir sandalyenin ayak sayısının negatif olmasının mantıklı olmadığını düşünelim. Mevcut kullanımımızda birisi `legCount` property'sine negatif bir değer atayabilir. Bu tür durumları kontrol altına almak için **encapsulation (kapsülleme)** yaklaşımından yararlanırız.

Kapsülleme, bir nesnenin verilerine erişimi ve bu verilerin değiştirilmesini kontrol altında tutmamızı sağlar. Böylece property'lere kontrolsüz değerler atanmasının önüne geçebiliriz.

## Getter ve Setter

Kotlin'de property'lerin okunmasını ve değiştirilmesini kontrol etmek için `getter` ve `setter` kullanılır.

- **Getter (`get`):** Property'nin değeri okunurken çalışır.
- **Setter (`set`):** Property'ye yeni bir değer atanırken çalışır.

Kotlin'de property tanımladığımızda getter ve setter varsayılan olarak otomatik oluşturulur. Dolayısıyla yalnızca standart okuma ve yazma davranışına ihtiyacımız varsa bunları ayrıca tanımlamamız gerekmez.

Örneğin:

```kotlin
class Chair {
    var legCount: Int = 0
}
```

Bu property için Kotlin otomatik olarak getter ve setter sağlar.

```kotlin
val chair = Chair()

chair.legCount = 4
println(chair.legCount) // 4
```

Yukarıdaki örnekte property'ye değer atadığımızda setter, değerini okuduğumuzda ise getter çalışır.

Ancak bu işlemler sırasında herhangi bir özel kontrol gerçekleştirmek istiyorsak getter ve setter'ı kendimiz tanımlayabiliriz.

## Custom Setter

Setter içerisinde property'ye atanmak istenen değeri kontrol edebiliriz.

Setter tanımlarken `value` isimli özel parametreyi kullanırız. Bu parametre, property'ye atanmak istenen yeni değeri temsil eder.

### Syntax

```kotlin
var propertyName: DataType = initialValue
    set(value) {
        // Atanmak istenen değer üzerinde kontroller
        field = value
    }
```

Burada dikkat etmemiz gereken önemli bir nokta var: **`field` ifadesi, property'nin backing field alanını temsil eder.**

Setter içerisinde yeni değeri saklamak için `field = value` kullanırız.

Property'nin kendi adına atama yaparsak setter tekrar çalışır ve bu işlem sonsuz döngüye (recursive çağrıya) neden olur.

Yanlış kullanım:

```kotlin
set(value) {
    legCount = value
}
```

Doğru kullanım:

```kotlin
set(value) {
    field = value
}
```

## Property Değerini Kontrol Etme

Şimdi sandalye örneğimize geri dönelim. Bir sandalyenin ayak sayısının negatif olmasını engellemek istediğimizi düşünelim.

```kotlin
class Chair {
    var legCount: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }
}
```

Bu örnekte `legCount` property'sine atanan değeri kontrol ediyoruz.

- Atanmak istenen değer sıfır veya daha büyükse değer property'ye aktarılır.
- Atanmak istenen değer negatifse mevcut değer korunur.

Kullanımı:

```kotlin
val officeChair = Chair()

officeChair.legCount = 4
println(officeChair.legCount) // 4

officeChair.legCount = -2
println(officeChair.legCount) // 4
```

Negatif değer atama girişimi kabul edilmediği için property'sinin önceki değeri değişmeden kalır.

İstersen geçersiz değer girildiğinde işlemi sessizce reddetmek yerine hata da oluşturabiliriz:

```kotlin
class Chair {
    var legCount: Int = 0
        set(value) {
            require(value >= 0) {
                "Ayak sayısı negatif olamaz."
            }
            field = value
        }
}
```

`require()` koşul sağlanmadığında `IllegalArgumentException` hatası oluşturur. Böylece geçersiz değer atanmaya çalışıldığında sorun açıkça bildirilir.

## Custom Getter

Getter ile property'nin okunma davranışını da kontrol edebiliriz.

### Syntax

```kotlin
val propertyName: DataType
    get() {
        return value
    }
```

Getter içerisinde `return` ile geriye değer döndürebiliriz.

Örneğin bir ürünün fiyatına KDV eklenmiş değerini hesaplayan bir property tanımlayalım:

```kotlin
class Product {
    var price: Double = 0.0

    val priceWithTax: Double
        get() {
            return price * 1.20
        }
}
```

Kullanımı:

```kotlin
val product = Product()

product.price = 100.0

println(product.priceWithTax) // 120.0
```

Burada `priceWithTax` için ayrıca bir değer saklamıyoruz. Property okunduğunda getter çalışıyor ve hesaplanan değeri döndürüyor.

## Getter ve Setter Birlikte Kullanımı

İhtiyaç duyduğumuzda aynı property için hem getter hem de setter tanımlayabiliriz.

```kotlin
class Chair {
    var legCount: Int = 0
        get() {
            return field
        }
        set(value) {
            if (value >= 0) {
                field = value
            }
        }
}
```

Bu örnekte getter mevcut değeri döndürürken setter yeni değeri kontrol ederek atama yapar.

Ancak getter içerisinde herhangi bir özel işlem yapmıyorsak `get()` tanımlamamız gerekmez. Kotlin zaten varsayılan getter davranışını sağlar.

## Gerçek Hayatta Kullanım Alanları

Kapsülleme, uygulamalarda verilerin tutarlılığını korumak ve nesnelerin geçersiz durumlara düşmesini engellemek için kullanılır.

Örneğin:

- **Bankacılık uygulamaları:** Hesap bakiyesine yapılacak değişiklikleri kontrol edebiliriz. Para yatırma ve çekme işlemlerinde bakiyenin kurallara uygun kalmasını sağlayabiliriz.
- **E-ticaret uygulamaları:** Ürün fiyatının negatif olmasını engelleyebilir, stok miktarının geçerli değerlerle sınırlandırılmasını sağlayabiliriz.
- **Kullanıcı yönetimi:** Kullanıcı bilgilerinin belirli kurallara uygun şekilde değiştirilmesini sağlayabiliriz. Örneğin e-posta adresinin geçerliliğini kontrol edebiliriz.
- **Oyun geliştirme:** Karakterin can puanının belirlenen sınırların dışına çıkmasını engelleyebiliriz. Örneğin can puanının sıfırın altına düşmemesini sağlayabiliriz.
- **Rezervasyon sistemleri:** Rezervasyon kişi sayısının veya tarih bilgilerinin belirlenen kurallara uygun olmasını sağlayabiliriz.

Bu örneklerde ortak amaç, nesnelerin verilerini kontrolsüz değişikliklerden korumak ve uygulamanın belirlediği kuralların dışına çıkılmasını engellemektir.

## Genel Değerlendirme

Kapsülleme, nesnelerin verilerinin kontrol altında tutulmasını ve bu verilere yapılan işlemlerin belirli kurallara uygun olmasını sağlar.

Kotlin'de getter ve setter kullanarak property'lerin okunma ve yazılma davranışlarını özelleştirebiliriz.

Ayrıca sınıfların ve property'lerin erişimini sınırlandırmak için erişim belirleyicilerden (access modifiers) yararlanabiliriz. Bu konuyu ayrı bir başlık altında inceleyeceğiz.