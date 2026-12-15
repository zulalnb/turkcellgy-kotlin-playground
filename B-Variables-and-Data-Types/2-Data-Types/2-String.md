# String (Metinsel Veri Tipi)

Kotlin'de metinsel ifadeleri saklamak için `String` veri tipi kullanılır. Bir metin, çift tırnak (`" "`) içerisine yazılarak tanımlanır.

String içerisinde harfler, rakamlar, boşluklar ve özel karakterler bulunabilir. Çift tırnak kullanıldığı sürece Kotlin, ifadenin bir `String` olduğunu anlar.

```kotlin
var text: String = "Hello World"
var content: String = "Kotlin 2026"
var message: String = "Hello, how are you?"
```

## String Birleştirme (Concatenation)

Birden fazla metinsel ifadeyi birleştirerek yeni bir String oluşturabiliriz. Bu işleme *concatenation* (birleştirme) denir.

Kotlin'de String ifadeleri `+` operatörüyle birleştirilebilir.

```kotlin
var firstName = "John"
var lastName = "Doe"

var fullName = firstName + " " + lastName

println(fullName) // John Doe
```

String birleştirme işlemi özellikle kullanıcı bilgilerini, mesajları ve farklı kaynaklardan gelen metinleri bir araya getirirken kullanılabilir.

## String Interpolation (String İçinde Değişken Kullanımı)

Kotlin, metin içerisinde değişkenlerin değerlerini doğrudan kullanmamıza da olanak tanır. Bu özelliğe *string interpolation* denir.

- `$` işareti, tek bir değişkenin değerini metne eklemek için kullanılır.
- `${}` ifadesi, değişkenlerin yanı sıra daha karmaşık ifadeleri de metin içerisinde değerlendirmek için kullanılır.

```kotlin
val name = "John"
val age = 29

println("My name is $name.") // My name is John.
println("Next year, I will be ${age + 1}.") // Next year, I will be 29.
```

String interpolation, `+` operatörüyle birleştirmeye kıyasla daha okunabilir metinler oluşturmamızı sağlar.

## Çok Satırlı String (Multiline String)

Kotlin'de birden fazla satırdan oluşan metinleri tanımlamak için üç çift tırnak (`"""`) kullanılır. Bu yapı sayesinde metinleri satır satır yazabiliriz.

```kotlin
val message = """
    Merhaba!
    Kotlin öğrenmeye
    devam ediyorum.
""".trimIndent()

println(message)
```

`trimIndent()` fonksiyonu, metnin satır başlarındaki ortak girintiyi temizleyerek daha düzenli bir çıktı elde edilmesini sağlar.

## Gerçek Hayatta Kullanım Alanları

- **Kullanıcı bilgileri:** Ad, soyad, e-posta ve kullanıcı adı gibi metinleri saklamak.
- **Arayüz metinleri:** Buton, başlık, açıklama ve bilgilendirme mesajlarını göstermek.
- **API verileri:** Sunucudan gelen metinsel verileri işlemek.
- **Dinamik mesajlar:** Kullanıcıya adıyla hitap etmek veya değişken değerler içeren bildirimler oluşturmak.