# Pair (İkili Veri Yapısı)

Kotlin'de bir değişken genellikle tek bir değer tutar. Ancak bazı durumlarda birbiriyle ilişkili iki değeri tek bir yapı içerisinde saklamak isteyebiliriz. Bunun için Kotlin'de **Pair** yapısı kullanılır.

Pair, iki değeri tek bir nesne içerisinde bir arada tutmamızı sağlar. Bu iki değerin aynı veri tipinde olması zorunlu değildir; farklı veri tiplerinde değerler de içerebilir.

## Pair Tanımlama

Pair oluşturmak için `Pair()` yapısı kullanılır. İlk değer `first`, ikinci değer ise `second` özelliğiyle temsil edilir.

```kotlin
val coordinate = Pair(10, 25)

println(coordinate.first)  // 10
println(coordinate.second) // 25
```

Bu örnekte `coordinate` değişkeni iki değeri bir arada tutar:

- `first`: İlk değer (`10`)
- `second`: İkinci değer (`25`)

## Pair Veri Tipi

Pair tanımlarken içerisinde tutulacak iki değerin veri tipleri ayrı ayrı belirtilebilir.

```kotlin
val coordinate: Pair<Int, Int> = Pair(10, 25)
```

Bu örnekte:

- İlk `Int`, birinci değerin veri tipini belirtir.
- İkinci `Int`, ikinci değerin veri tipini belirtir.

İki değer farklı veri tiplerinde de olabilir:

```kotlin
val product: Pair<String, Double> = Pair("Laptop", 35000.0)
```

Bu örnekte ilk değer `String`, ikinci değer ise `Double` tipindedir.

## Farklı Veri Tipleriyle Kullanım

Pair içerisinde tutulan iki değer aynı veri tipinde olmak zorunda değildir.

```kotlin
val productInfo = Pair("Laptop", 35000)

println(productInfo.first)  // Laptop
println(productInfo.second) // 35000
```

Bu örnekte ilk değer `String`, ikinci değer ise `Int` tipindedir.

## Destructuring Declaration (Parçalayarak Tanımlama)

Pair içerisindeki değerleri ayrı değişkenlere aktarmak için destructuring declaration kullanılabilir.

```kotlin
val (productName, price) = Pair("Laptop", 35000)

println(productName) // Laptop
println(price)       // 35000
```

Bu kullanımda Pair içerisindeki ilk değer `productName`, ikinci değer ise `price` değişkenine aktarılır.

## Pair ile val ve var Kullanımı

Pair değişkenleri hem `val` hem de `var` ile tanımlanabilir. Ancak bu iki tanımlama biçimi farklı davranır.

- `val` ile tanımlanan değişkene başka bir Pair atanamaz.
- `var` ile tanımlanan değişkene yeni bir Pair atanabilir.

```kotlin
var coordinate = Pair(10, 25)

coordinate = Pair(20, 30)

println(coordinate.first)  // 20
println(coordinate.second) // 30
```

Bu örnekte `coordinate` değişkenine yeni bir Pair atanmıştır.

Ancak `var` kullanılması Pair içerisindeki `first` ve `second` değerlerinin doğrudan değiştirilebileceği anlamına gelmez:

```kotlin
var coordinate = Pair(10, 25)

// coordinate.first = 20 // Hata
```

Pair'in `first` ve `second` özellikleri read-only olduğu için doğrudan yeniden atanamaz.

Kısacası `var`, değişkenin başka bir Pair nesnesini referans gösterebilmesini sağlar; Pair'in kendi elemanlarını değiştirilebilir yapmaz.

## Gerçek Hayatta Kullanım Alanları

- **Koordinat sistemleri:** Bir konumun X ve Y koordinatlarını birlikte tutma.
- **Ürün bilgileri:** Ürün adı ve fiyatı gibi birbiriyle ilişkili iki değeri bir arada saklama.
- **Kullanıcı bilgileri:** Kullanıcı adı ve kullanıcı kimliği gibi iki değeri birlikte taşıma.
- **İşlem sonuçları:** Bir işlemden elde edilen değer ve işlem durumunu birlikte döndürme.

> **Not:** Pair yalnızca iki değeri bir arada tutmak için kullanılır. Daha fazla sayıda ilişkili değer gerektiğinde farklı veri yapıları tercih edilebilir.