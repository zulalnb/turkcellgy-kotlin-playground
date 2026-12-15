# Enumeration (Enum Sınıfları)

Yazılım geliştirirken belirli ve sınırlı sayıda değerden oluşan sabit seçeneklere ihtiyaç duyabiliriz. Örneğin haftanın günleri, sipariş durumları veya uygulamada karşılaşılabilecek hata türleri bu değerlere örnek olarak verilebilir.

Bu tür durumlarda Kotlin'de `enum class` kullanılır.

Enum sınıfları, önceden tanımlanmış sabit değerleri bir arada tutarak kodun daha okunabilir ve anlaşılır olmasını sağlar.

## Enum Class Tanımlama

Enum sınıfları `enum class` anahtar kelimeleriyle tanımlanır.

### Söz Dizimi

```kotlin
enum class EnumName {
    VALUE1,
    VALUE2,
    VALUE3
}
```

Enum içerisinde tanımlanan her bir değer, enum sınıfının bir üyesidir.

### Kullanım Örneği

Haftanın günlerini temsil eden bir enum sınıfı oluşturalım:

```kotlin
enum class Day {
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
    Sunday
}
```

Enum üyelerine, enum sınıfının adı üzerinden erişilir:

```kotlin
val today = Day.Friday

println(today) // Friday
```

Enum değerleri birbirleriyle karşılaştırılabilir:

```kotlin
val today = Day.Friday

if (today == Day.Friday) {
    println("Hafta sonu yaklaşıyor.")
}
```

Enum kullanarak yalnızca önceden tanımlanmış değerlerin kullanılmasını sağlayabiliriz. Örneğin `Day` türündeki bir değişkene `Monday` veya `Friday` gibi tanımlı bir üye atanabilir; `"Monday"` gibi doğrudan bir String atanamaz.

## Enum Constructor ve Property Kullanımı

Enum sınıfları da sınıf yapısına sahip olduğu için constructor parametreleri ve property'ler içerebilir.

Her enum üyesine farklı değerler atamak için constructor kullanılabilir.

```kotlin
enum class ErrorCode(
    val code: Int,
    val message: String
) {
    SystemError(1, "Bilinmeyen bir hata oluştu."),
    NetworkError(2, "Bağlantınızı kontrol edin.")
}
```

Burada:

- `code` hata kodunu temsil eder.
- `message` hata mesajını temsil eder.
- `SystemError` ve `NetworkError` enum üyeleridir.
- Her üye, constructor parametrelerine kendi değerlerini gönderir.

Enum üyelerinin property'lerine erişmek için nokta (`.`) operatörü kullanılır:

```kotlin
val error = ErrorCode.NetworkError

println(error.code) // 2
println(error.message) // Bağlantınızı kontrol edin.
```

## Enum İçerisinde Fonksiyon Tanımlama

Enum sınıfları içerisinde fonksiyonlar da tanımlanabilir. Böylece enum üyeleriyle ilişkili işlemler tek bir yerde yönetilebilir.

```kotlin
enum class ErrorCode(
    val code: Int,
    val message: String
) {
    SystemError(1, "Bilinmeyen bir hata oluştu."),
    NetworkError(2, "Bağlantınızı kontrol edin.");

    fun showMessage() {
        println(message)
    }
}
```

Enum içerisinde üyelerin tanımlanmasından sonra fonksiyon veya property gibi başka üyeler tanımlanacaksa enum değerlerinin sonuna noktalı virgül (`;`) konulmalıdır.

Fonksiyonu kullanmak için ilgili enum üyesi üzerinden çağrı yapılabilir:

```kotlin
val error = ErrorCode.NetworkError

error.showMessage()

// Bağlantınızı kontrol edin.
```

Bu sayede enum üyesine ait mesajı doğrudan ilgili üye üzerinden gösterebiliriz.

## Gerçek Hayatta Kullanım Alanları

- **OrderStatus:** Siparişlerin `Pending`, `Processing`, `Shipped` ve `Delivered` gibi durumlarını temsil etmek.
- **Day:** Haftanın günlerini tanımlamak.
- **ErrorCode:** Uygulamada karşılaşılabilecek hata türlerini ve bunlara ait mesajları yönetmek.
- **UserRole:** Kullanıcı rollerini `Admin`, `Editor` ve `Viewer` gibi sabit değerlerle tanımlamak.

Enum sınıfları, belirli seçeneklerden oluşan değerleri tür güvenli bir şekilde temsil etmemizi sağlar. Özellikle uygulama genelinde ortak kullanılan durumların ve sabit seçeneklerin yönetilmesinde faydalıdır.