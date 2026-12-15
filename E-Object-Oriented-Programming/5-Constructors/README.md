# Constructors (Yapıcılar)

Constructor, bir sınıftan nesne oluşturulurken çalışan özel bir yapıdır. Nesnenin oluşturulması sırasında gerekli başlangıç değerlerinin belirlenmesini ve ilk işlemlerin gerçekleştirilmesini sağlar.

Kotlin'de iki tür constructor bulunur:

- **Primary Constructor (Birincil Yapıcı)**
- **Secondary Constructor (İkincil Yapıcı)**

## Primary Constructor (Birincil Yapıcı)

Primary Constructor, sınıfın tanımlandığı satırda belirtilir. Sınıfın nesnesi oluşturulurken ihtiyaç duyulan başlangıç parametrelerini tanımlamak için kullanılır.

### Söz Dizimi

```kotlin
class ClassName(parameter1: DataType, parameter2: DataType) {
    // Sınıf gövdesi
}
```

Primary Constructor parametreleri, `val` veya `var` ile tanımlandığında aynı zamanda sınıfın property'leri hâline gelir.

```kotlin
class Employee(
    val firstName: String,
    val lastName: String,
    var department: String
)
```

Bu sınıftan nesne oluştururken constructor parametrelerine başlangıç değerleri gönderilir:

```kotlin
val employee = Employee("Jane", "Doe", "Software")

println(employee.firstName) // Jane
println(employee.department) // Software
```

`val` ile tanımlanan property'lere yeniden değer atanamaz. `var` ile tanımlanan property'ler ise sonradan değiştirilebilir.

Primary Constructor parametrelerinin `val` veya `var` ile tanımlanması zorunlu değildir. Ancak bu anahtar kelimeler kullanılmazsa parametreler doğrudan sınıfın property'leri hâline gelmez.

## init Bloğu

Bazı durumlarda nesne oluşturulurken başlangıç değerlerini belirlemenin yanında ek işlemler de gerçekleştirmek isteyebiliriz. Bu işlemler için `init` bloğu kullanılır.

`init` bloğu, sınıfın gövdesinde tanımlanır ve nesne oluşturulurken çalıştırılır. Primary Constructor parametrelerine erişebilir.

```kotlin
class Employee(
    val firstName: String,
    val lastName: String,
    var department: String
) {
    init {
        println("Yeni çalışan oluşturuldu: $firstName $lastName")
    }
}
```

```kotlin
val employee = Employee("Jane", "Doe", "Software")

// Yeni çalışan oluşturuldu: Jane Doe
```

Bir sınıfta birden fazla `init` bloğu bulunabilir. Bu bloklar ve property başlangıç ifadeleri, sınıf gövdesinde yazıldıkları sıraya göre çalıştırılır.

`init` bloğunun kendine ait bir adı veya parametresi bulunmaz. Normal bir fonksiyon gibi doğrudan çağrılamaz.

## Secondary Constructor (İkincil Yapıcı)

Secondary Constructor, sınıfın nesnelerini farklı parametre kombinasyonlarıyla oluşturabilmemizi sağlar.

Primary Constructor'dan farklı olarak sınıf gövdesinde `constructor` anahtar kelimesiyle tanımlanır.

```kotlin
class ClassName {
    constructor(parameter: DataType) {
        // İşlemler
    }
}
```

Örneğin bir ürün oluştururken yalnızca ürün adını veya hem ürün adını hem de fiyatını göndermek isteyebiliriz.

```kotlin
class Product(
    val name: String,
    var price: Double
) {
    constructor(name: String) : this(name, 0.0)
}
```

Bu sınıf farklı şekillerde kullanılabilir:

```kotlin
val laptop = Product("Laptop", 45000.0)
val newProduct = Product("Keyboard")

println(laptop.price) // 45000.0
println(newProduct.price) // 0.0
```

İlk nesne oluşturulurken Primary Constructor, ikinci nesne oluşturulurken ise Secondary Constructor kullanılır.

Secondary Constructor'lar farklı parametre listeleriyle birden fazla kez tanımlanabilir. Bu sayede constructor overloading gerçekleştirilebilir.

## this Anahtar Kelimesi

Kotlin'de `this` anahtar kelimesi, mevcut nesneyi ifade eder.

Özellikle constructor parametreleri ile sınıfın property'leri aynı isme sahip olduğunda hangi değişkene erişildiğini belirtmek için kullanılır.

```kotlin
class Employee(
    val name: String
) {
    var department: String = ""

    constructor(name: String, department: String) : this(name) {
        this.department = department
    }
}
```

Burada:

- `this(name)`, Primary Constructor'ı çağırır.
- `this.department`, mevcut nesnenin `department` property'sini ifade eder.
- `department` ise Secondary Constructor'a gönderilen parametredir.

`this` kullanımı her durumda zorunlu değildir. Ancak isim çakışmalarını önlemek ve mevcut nesnenin property'lerine açıkça erişmek için kullanılabilir.

### Constructor Delegation

Bir Secondary Constructor içerisinde `this(...)` kullanılarak başka bir constructor çağrılabilir. Buna *constructor delegation* denir.

Bir sınıfta Primary Constructor tanımlanmışsa, her Secondary Constructor doğrudan veya başka bir Secondary Constructor üzerinden dolaylı olarak Primary Constructor'ı çağırmalıdır.

Örneğin:

```kotlin
class Product(
    val name: String,
    var price: Double
) {
    constructor(name: String) : this(name, 0.0)

    constructor() : this("Unknown")
}
```

Bu örnekte:

- Parametresiz constructor, `Product("Unknown")` çağrısını yapar.
- Tek parametreli Secondary Constructor, `Product("Unknown", 0.0)` şeklinde Primary Constructor'a ulaşır.

Böylece her iki Secondary Constructor da Primary Constructor'a delegasyon yapmış olur.

## Primary ve Secondary Constructor Arasındaki Farklar

| Özellik | Primary Constructor | Secondary Constructor |
|---|---|---|
| Tanımlandığı yer | Sınıf tanımında | Sınıf gövdesinde |
| Anahtar kelime | `constructor` yazılması zorunlu değildir | `constructor` kullanılır |
| Sayısı | Bir sınıfta en fazla bir tane | Birden fazla olabilir |
| Parametreler | Sınıf tanımında belirtilir | Constructor gövdesinde tanımlanır |
| Delegasyon | Başka bir constructor'a delegasyon yapmaz | `this(...)` ile başka bir constructor'a delegasyon yapabilir |

## Gerçek Hayatta Kullanım Alanları

Constructor'lar, nesnelerin oluşturulurken ihtiyaç duyduğu bilgilerin belirlenmesi için kullanılır.

- **Employee:** Çalışan oluşturulurken ad, soyad ve departman bilgilerinin belirlenmesi.
- **Product:** Ürün oluşturulurken ad, fiyat ve kategori bilgilerinin atanması.
- **BankAccount:** Banka hesabı oluşturulurken hesap numarası ve başlangıç bakiyesinin belirlenmesi.
- **User:** Kullanıcı oluşturulurken kullanıcı adı ve e-posta bilgilerinin atanması.

Primary Constructor temel başlangıç parametrelerini tanımlamak için kullanılırken Secondary Constructor farklı nesne oluşturma seçenekleri sunar. `init` bloğu ise nesne oluşturulurken ek başlangıç işlemlerini gerçekleştirmemizi sağlar.