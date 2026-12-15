# Inheritance and Constructors (Kalıtım ve Constructor İlişkisi)

Kalıtımda alt sınıflar, üst sınıflardan özellik ve fonksiyonları devralır. Ancak üst sınıfın oluşturulması için constructor parametrelerine ihtiyaç duyuluyorsa bu parametrelerin alt sınıftan gönderilmesi gerekir.

Kotlin'de alt sınıfın constructor'ı üzerinden üst sınıf constructor'ını çağırabiliriz.

## Primary Constructor ile Üst Sınıf Constructor'ını Çağırma

Alt sınıfın Primary Constructor'ı tanımlanırken üst sınıfın constructor'ına gönderilecek parametreler de belirtilebilir.

### Söz Dizimi

```kotlin
open class SuperClass(parameter: DataType) {
    // Üst sınıf
}

class SubClass(parameter: DataType) : SuperClass(parameter) {
    // Alt sınıf
}
```

Alt sınıfın constructor'ına gönderilen parametre, üst sınıfın constructor'ına aktarılır.

### Kullanım Örneği

Geometrik şekilleri modellediğimizi düşünelim. Her şeklin bir adı ve rengi olduğunu varsayalım. Bu ortak bilgileri `Shape` sınıfında tutabiliriz.

```kotlin
open class Shape(
    val name: String,
    val color: String
) {
    var area: Float = 0f
    var perimeter: Float = 0f
}

class Square(
    val edge: Float,
    color: String
) : Shape("Square", color) {

    init {
        area = edge * edge
        perimeter = edge * 4
    }
}
```

Burada:

- `Shape`, üst sınıftır ve iki constructor parametresi alır.
- `Square`, `Shape` sınıfından kalıtım alır.
- `Square` constructor'ındaki `color` parametresi üst sınıfa gönderilir.
- `"Square"` değeri ise doğrudan üst sınıf constructor'ına aktarılır.
- `area` ve `perimeter` değerleri `Square` nesnesi oluşturulurken hesaplanır.

Nesne oluştururken alt sınıfın constructor'ına parametre göndeririz:

```kotlin
val square = Square(5f, "Blue")

println(square.name) // Square
println(square.color) // Blue
println(square.area) // 25.0
println(square.perimeter) // 20.0
```

## Secondary Constructor ile Üst Sınıf Constructor'ını Çağırma

Alt sınıfta Primary Constructor bulunmadığında, Secondary Constructor üzerinden de üst sınıf constructor'ı çağrılabilir.

Bu durumda `super(...)` kullanılır.

### Söz Dizimi

```kotlin
open class SuperClass(parameter: DataType) {
    // Üst sınıf
}

class SubClass : SuperClass {
    constructor(parameter: DataType) : super(parameter) {
        // Alt sınıf constructor işlemleri
    }
}
```

`super(...)`, doğrudan üst sınıfın constructor'ını çağırır ve gerekli parametreleri ona gönderir.

### Kullanım Örneği

Aynı geometrik şekil örneğini Secondary Constructor kullanarak oluşturalım:

```kotlin
open class Shape(
    val name: String,
    val color: String
) {
    var area: Float = 0f
    var perimeter: Float = 0f
}

class Rectangle : Shape {
    var shortEdge: Float
    var longEdge: Float

    constructor(
        shortEdge: Float,
        longEdge: Float,
        color: String
    ) : super("Rectangle", color) {

        this.shortEdge = shortEdge
        this.longEdge = longEdge

        perimeter = (shortEdge + longEdge) * 2
        area = shortEdge * longEdge
    }
}
```

Burada:

- `Rectangle`, `Shape` sınıfından kalıtım alır.
- `Rectangle` sınıfının Primary Constructor'ı yoktur.
- Secondary Constructor içerisinde `super("Rectangle", color)` kullanılarak üst sınıf constructor'ı çağrılır.
- `this.shortEdge` ve `this.longEdge` ifadeleri mevcut nesnenin property'lerini belirtir.
- Alan ve çevre değerleri constructor içerisinde hesaplanır.

Nesne oluştururken:

```kotlin
val rectangle = Rectangle(10f, 20f, "Yellow")

println(rectangle.name) // Rectangle
println(rectangle.color) // Yellow
println(rectangle.area) // 200.0
println(rectangle.perimeter) // 60.0
```

## this ve super Arasındaki Fark

Kalıtım ve constructor işlemlerinde `this` ve `super` farklı amaçlarla kullanılır.

| Anahtar kelime | Kullanım amacı |
|---|---|
| `this` | Mevcut nesneyi veya aynı sınıftaki başka bir constructor'ı ifade eder. |
| `super` | Üst sınıfı veya üst sınıftan miras alınan üyeleri ifade eder. |

- `this(...)`: Aynı sınıftaki başka bir constructor'ı çağırır.
- `super(...)`: Üst sınıfın constructor'ını çağırır.
- `this.property`: Mevcut nesnenin property'sine erişir.
- `super.function()`: Üst sınıfta tanımlanan fonksiyonu çağırır.

Primary Constructor üzerinden üst sınıfa parametre gönderirken `: SuperClass(...)` biçimi kullanılır. Secondary Constructor üzerinden üst sınıf constructor'ı çağrılırken ise `: super(...)` kullanılır.

## Gerçek Hayatta Kullanım Alanları

- **Employee ve Developer:** Çalışan sınıfındaki ortak bilgilerin yazılımcı sınıfına aktarılması.
- **Vehicle ve Car:** Araç sınıfındaki marka ve model bilgilerinin otomobil sınıfına aktarılması.
- **Shape ve Rectangle:** Geometrik şeklin adı ve rengi gibi ortak bilgilerin dikdörtgen sınıfına aktarılması.

Kalıtımda constructor ilişkisi, alt sınıfların oluşturulması sırasında üst sınıfın ihtiyaç duyduğu başlangıç bilgilerinin doğru şekilde aktarılmasını sağlar.