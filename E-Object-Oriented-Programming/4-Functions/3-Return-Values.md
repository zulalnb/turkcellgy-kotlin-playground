# Return Values (Geri Dönüş Değerleri)

Fonksiyonlar, kendilerine verilen işlemleri gerçekleştirdikten sonra çağrıldıkları yere bir değer döndürebilir.

Örneğin bir fonksiyonun hesaplama yapmasını ve elde ettiği sonucu başka bir işlemde kullanmayı isteyebiliriz. Bu gibi durumlarda geri dönüş değerlerinden yararlanırız.

Fonksiyonların parametre alması ve geri dönüş değeri döndürmesi birbirinden bağımsız özelliklerdir. Bir fonksiyon parametre almadan değer döndürebilir, parametre alıp değer döndürmeyebilir veya her ikisini de yapabilir.

## Geri Dönüş Tipinin Belirtilmesi

Fonksiyonun geri döndüreceği veri tipi, fonksiyon tanımlanırken parametre parantezlerinden sonra `:` ile belirtilir.

**Syntax:**

```kotlin
fun functionName(): DataType {
    return value
}
```

- `DataType`: Fonksiyonun geri döndüreceği değerin veri tipidir.
- `return`: Fonksiyondan değer döndürmek için kullanılan anahtar kelimedir.
- `value`: Fonksiyonun çağrıldığı yere gönderilecek değerdir.

Fonksiyonun döndürdüğü değer, belirtilen dönüş tipiyle uyumlu olmalıdır.

**Örnek:**

```kotlin
fun getApplicationName(): String {
    return "Instagram"
}

val applicationName = getApplicationName()

println(applicationName)
```

**Çıktı:**

```text
Instagram
```

Fonksiyonun döndürdüğü değeri bir değişkene atayarak daha sonra kullanabiliriz.

## Parametrelerle İşlem Yaparak Değer Döndürme

Fonksiyonlar yalnızca sabit değerler döndürmek zorunda değildir. Parametrelerden gelen veriler üzerinde işlemler gerçekleştirerek elde edilen sonucu da döndürebiliriz.

**Örnek:**

```kotlin
fun calculateTotal(price: Double, quantity: Int): Double {
    return price * quantity
}

val total = calculateTotal(149.90, 3)

println("Toplam tutar: $total TL")
```

**Çıktı:**

```text
Toplam tutar: 449.7 TL
```

Burada fonksiyon iki parametre alır, çarpma işlemini gerçekleştirir ve sonucu `Double` türünde döndürür.

## Döndürülen Değerin Kullanılmaması

Bir fonksiyon değer döndürmesine rağmen bu değeri kullanmak zorunda değiliz. İstersek fonksiyonu doğrudan çağırabiliriz.

```kotlin
calculateTotal(149.90, 3)
```

Bu durumda fonksiyon çalışır ancak döndürülen değer herhangi bir değişkene atanmadığı veya başka bir işlemde kullanılmadığı için sonuçla ilgilenilmez.

## Return İfadesi ve Early Return (Erken Dönüş)

`return` anahtar kelimesi, fonksiyondan değer döndürür ve fonksiyonun çalışmasını sonlandırır. `return` ifadesinden sonra aynı fonksiyon gövdesinde yer alan kodlar çalıştırılmaz.

Bir koşul gerçekleştiğinde fonksiyonun geri kalanını çalıştırmadan `return` ile sonlandırılmasına **early return (erken dönüş)** denir. Genellikle geçersiz veya beklenmeyen durumları önceden kontrol etmek ve bu durumlarda fonksiyondan çıkmak için kullanılır.

**Örnek:**

```kotlin
fun checkStock(stock: Int): String {
    if (stock <= 0) {
        return "Ürün stokta yok."
    }

    return "Ürün stokta mevcut."
}

println(checkStock(0))
println(checkStock(12))
```

**Çıktı:**

```text
Ürün stokta yok.
Ürün stokta mevcut.
```

Burada stok miktarı sıfır veya daha az olduğunda ilk `return` çalışır ve fonksiyon hemen sonlanır. Bu nedenle sonraki `return` ifadesine ulaşılmaz. Bu kullanım early return yaklaşımına örnektir.

Early return, özellikle çok sayıda koşul içeren fonksiyonlarda gereksiz iç içe blokları azaltarak kodun okunabilirliğini artırabilir.

## Unit Dönüş Tipi

Bir fonksiyon herhangi bir anlamlı değer döndürmüyorsa dönüş tipi `Unit` olarak kabul edilir.

Önceki örneklerde kullandığımız fonksiyonlarda dönüş tipi belirtilmemişti. Bunun nedeni Kotlin'in dönüş tipi belirtilmeyen ve değer döndürmeyen fonksiyonlarda `Unit` tipini varsayılan olarak kullanmasıdır.

Aşağıdaki iki tanım aynı anlama gelir:

```kotlin
fun showWelcomeMessage() {
    println("Hoş geldiniz!")
}
```

```kotlin
fun showWelcomeMessage(): Unit {
    println("Hoş geldiniz!")
}
```

`Unit`, Java'daki `void` kavramına benzer. Ancak Kotlin'de `Unit` bir türdür ve fonksiyonun değer üretmediğini ifade eder.

## Birden Fazla Değer Döndürme

Kotlin'de bir fonksiyonun birden fazla bağımsız dönüş değeri tanımlaması mümkün değildir. Ancak birden fazla değeri tek bir nesne içerisinde bir araya getirerek döndürebiliriz.

Bunun için `Pair` veya `Triple` gibi yapıları kullanabiliriz.

### Pair ile İki Değer Döndürme

`Pair`, iki değeri tek bir yapı içerisinde tutmamızı sağlar. Değerlere `first` ve `second` özellikleri üzerinden erişebiliriz.

**Örnek:**

```kotlin
fun getUserInfo(): Pair<String, Int> {
    return Pair("Zeynep", 28)
}

val userInfo = getUserInfo()

println(userInfo.first)
println(userInfo.second)
```

**Çıktı:**

```text
Zeynep
28
```

### Triple ile Üç Değer Döndürme

`Triple`, üç değeri tek bir yapı içerisinde tutmamızı sağlar. Değerlere `first`, `second` ve `third` özellikleri üzerinden erişebiliriz.

```kotlin
fun getProductInfo(): Triple<String, Double, Int> {
    return Triple("Klavye", 1299.90, 15)
}

val productInfo = getProductInfo()

println(productInfo.first)
println(productInfo.second)
println(productInfo.third)
```

**Çıktı:**

```text
Klavye
1299.9
15
```

### Destructuring Declaration (Parçalayarak Atama)

`Pair` ve `Triple` içerisindeki değerleri ayrı değişkenlere doğrudan atayabiliriz. Bunun için destructuring declaration kullanılır.

```kotlin
val (productName, price, stock) = getProductInfo()

println(productName)
println(price)
println(stock)
```

Bu yöntem, özellikle bir fonksiyondan döndürülen birden fazla değeri ayrı değişkenlerde kullanmak istediğimizde faydalıdır.

## Gerçek Hayatta Kullanım Alanları

Geri dönüş değerleri, fonksiyonların gerçekleştirdiği işlemlerin sonuçlarını uygulamanın diğer bölümlerine aktarmasını sağlar.

- **E-ticaret:** Sepetin toplam tutarını veya ürünün stok durumunu döndürme.
- **Bankacılık:** Para transferi sonucunu veya güncel hesap bakiyesini döndürme.
- **Kullanıcı yönetimi:** Kullanıcının kimlik bilgilerini veya doğrulama sonucunu döndürme.
- **Oyun geliştirme:** Karakterin güncel can değerini veya hesaplanan puanı döndürme.

Fonksiyonların geri dönüş değerleri sayesinde bir işlemden elde edilen sonucu başka fonksiyonlarda, koşullarda veya hesaplamalarda kullanabiliriz.