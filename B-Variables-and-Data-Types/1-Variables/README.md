# Variables (Değişkenler)

## Değişken Nedir?

Program içerisinde kullanıcıdan alınan girdiler, servislerden gelen veriler veya ekranlar arasında taşınması gereken bilgiler gibi birçok değeri geçici olarak saklamamız gerekebilir. Bu değerleri program çalışırken bellekte tutmak ve gerektiğinde kullanmak için değişkenlerden yararlanırız.

Değişkenler, belirli bir veri tipindeki değerleri saklamamızı sağlayan yapılardır. Her değişkenin bir adı ve bir veri tipi bulunur. Değişkenin veri tipi, hangi türde değerler saklayabileceğini belirler.

Kotlin statik tipli ve tip güvenli (type-safe) bir dildir. Bu nedenle değişkenlerin veri tipleri derleme zamanında bilinir. Tipi belirlenmiş bir değişkene, o tip ile uyumlu olmayan bir değer doğrudan atanamaz.

## Değişken Tanımlama

Kotlin'de değişken tanımlamak için `var` ve `val` anahtar kelimeleri kullanılır.

### var

`var`, yeniden değer atanabilen (mutable) değişkenler tanımlamak için kullanılır.

**Syntax:**

```kotlin
var variableName: DataType = value
```

Örnek:

```kotlin
var age = 29

age = 30

println(age) // 30
```

### val

`val`, tanımlandıktan sonra yeniden değer atanamayan (read-only) değişkenler tanımlamak için kullanılır.

**Syntax:**

```kotlin
val variableName: DataType = value
```

Örnek:

```kotlin
val name = "Kotlin"

println(name)

// name = "Java" // Hata: Yeniden değer atanamaz.
```

Mümkün olduğunda `val` kullanmak, değişkenlerin yanlışlıkla yeniden atanmasını önlemeye yardımcı olur. Değerin sonradan değişmesi gerekiyorsa `var` tercih edilir.

**Önemli:** `val` kullanılması, değişkenin tuttuğu nesnenin değiştirilemez (immutable) olduğu anlamına gelmez. `val` yalnızca değişkene yeniden değer atanmasını engeller. Değişken bir nesneyi referans ediyorsa, o nesnenin içeriği değiştirilebilir olabilir. Bunun mümkün olup olmadığı nesnenin kendi yapısına bağlıdır.

Örneğin:

```kotlin
val numbers = mutableListOf(1, 2, 3)

numbers.add(4) // Nesnenin içeriği değiştirilebilir.

// numbers = mutableListOf(5, 6) // Hata: Yeniden atama yapılamaz.
```

Dolayısıyla yeniden atama yapılamaması ile nesnenin değiştirilemez olması farklı kavramlardır.

## Veri Tipi Belirtme

Kotlin, değişkene atanan değerden hareketle veri tipini otomatik olarak belirleyebilir. Bu özelliğe *Type Inference* (Tip Çıkarımı) denir.

**Tip çıkarımı ile değişken tanımlama:**

```kotlin
var variableName = value
```

**Veri tipini açıkça belirterek değişken tanımlama:**

```kotlin
var variableName: DataType = value
```

Örnek:

```kotlin
var age = 29
var name: String = "Kotlin"
```

Veri tipi belirtmek zorunlu değildir. Kotlin, başlangıç değerinden tipi çıkarabiliyorsa bunu otomatik olarak yapar. Ancak tip otomatik olarak belirlense de değişkenin tipi sabit kalır. Örneğin:

```kotlin
var age = 29

age = 30      // Geçerli
// age = "30" // Hata: String değeri atanamaz.
```

Yani `var` ile değişkenin değeri değiştirilebilir ancak veri tipi değiştirilemez.

## Değişkeni Başlatma (Initialization)

Bir değişkenin ilk kez değer almasına *Initialization* (Başlatma) denir. Değişken tanımlama (Declaration) ve değer atama (Assignment) işlemleri aynı satırda veya ayrı satırlarda gerçekleştirilebilir.

**Birlikte tanımlama ve atama:**

```kotlin
var variableName: DataType = value
```

**Ayrı tanımlama ve atama:**

```kotlin
var variableName: DataType
variableName = value
```

İkinci yöntemde veri tipi açıkça belirtilmelidir. Çünkü Kotlin'in tipi çıkarabilmesi için başlangıç değerine ihtiyacı vardır.

Genel olarak başlangıç değeri biliniyorsa değişkeni tanımlarken değerini de aynı satırda vermek tercih edilir. Değerin daha sonra belirleneceği durumlarda ise ayrı tanımlama ve atama kullanılabilir.

Bir değişken, kullanılmadan önce mutlaka başlatılmış olmalıdır.

## Değişken İsimlendirme Kuralları

Kotlin'de değişken isimleri belirli kurallara uygun olmalıdır:

- Değişken adı bir harf veya alt çizgi (`_`) ile başlamalıdır.
- Rakamla başlayamaz.
- Boşluk içeremez.
- Büyük ve küçük harfler birbirinden farklı kabul edilir (case-sensitive).
- Kotlin'in ayrılmış anahtar kelimeleri doğrudan değişken adı olarak kullanılamaz.
- Türkçe karakterler teknik olarak kullanılabilse de kodun taşınabilirliği ve okunabilirliği için İngilizce karakterler tercih edilmelidir.

Değişken isimlerinde genellikle **camelCase** yazım biçimi kullanılır.

```kotlin
var firstName = "Ada"
var userAge = 29
var isLoggedIn = true
```

## Değerleri Ekrana Yazdırma

Kotlin'de konsola çıktı vermek için `print()` ve `println()` fonksiyonları kullanılır.

- `print()`: Verilen değeri yazdırır, ardından yeni satıra geçmez.
- `println()`: Verilen değeri yazdırdıktan sonra yeni satıra geçer.

```kotlin
print("Hello ")
print("Kotlin")

println("Hello Kotlin")
println("Welcome!")
```

`println()` fonksiyonu, çıktıları ayrı satırlarda görmek istediğimizde kullanışlıdır.

## Özet

- Değişkenler, program çalışırken değerleri bellekte saklamak için kullanılır.
- `var`, yeniden değer atanabilen değişkenler tanımlar.
- `val`, yeniden değer atanamayan değişkenler tanımlar.
- `val` ile tanımlanan bir değişkenin referans verdiği nesne yine de değiştirilebilir olabilir.
- Kotlin, değişkenlerin veri tipini otomatik olarak belirleyebilir (Type Inference).
- Veri tipi `:` kullanılarak açıkça belirtilebilir.
- `var` ile tanımlanan değişkenlerin değerleri değiştirilebilir ancak tipleri değiştirilemez.
- Değişkenler kullanılmadan önce başlatılmalıdır.
- Değişken isimleri Kotlin'in isimlendirme kurallarına uygun olmalıdır.

## Temel Veri Tipleri

Kotlin'deki temel veri tiplerini farklı kategorilere ayırabiliriz. Bunları genel olarak üç grupta inceleyeceğiz:

- **Sayısal veri tipleri**
- **Metinsel veri tipleri**
- **Mantıksal veri tipleri**

Sonraki bölümde bu veri tiplerini ve özelliklerini ayrıntılı olarak ele alacağız.