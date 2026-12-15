# Function Overloading (Fonksiyon Aşırı Yükleme)

Function overloading, aynı isimde birden fazla fonksiyon tanımlayabilmemizi sağlayan bir özelliktir.

Bu fonksiyonların birbirinden ayırt edilebilmesi için parametre yapılarının farklı olması gerekir. Böylece aynı isimli fonksiyonlar farklı türde veya sayıda argümanlarla çağrılabilir.

## Function Signature (Fonksiyon İmzası)

Bir fonksiyonun imzası, onu diğer fonksiyonlardan ayıran özellikleri ifade eder.

Kotlin'de fonksiyon imzasını belirleyen temel unsurlar şunlardır:

- Fonksiyonun adı.
- Parametre sayısı.
- Parametrelerin veri tipleri.
- Parametrelerin sırası.

Fonksiyonun geri dönüş tipi tek başına imzayı farklılaştırmaz. Yani yalnızca dönüş tipi farklı olan iki fonksiyon aynı isim ve parametrelerle tanımlanamaz.

**Örnek:**

```kotlin
fun displayMessage() {}

fun displayMessage(message: String) {}

fun displayMessage(count: Int) {}

fun displayMessage(message: String, count: Int) {}

fun displayMessage(count: Int, message: String) {}
```

Burada aynı isimli beş farklı fonksiyon tanımlanmıştır. Parametre sayıları veya türleri ve sıraları farklı olduğu için fonksiyonlar birbirinden ayırt edilebilir.

Parametre isimlerinin farklı olması tek başına yeni bir fonksiyon imzası oluşturmaz.

## Function Overloading Örneği

Bir toplama işlemi için farklı sayıda parametre alan fonksiyonlar tanımlayabiliriz.

**Örnek:**

```kotlin
fun sum(num1: Int, num2: Int): Int {
    return num1 + num2
}

fun sum(num1: Int, num2: Int, num3: Int): Int {
    return num1 + num2 + num3
}

val total1 = sum(12, 18)
val total2 = sum(12, 18, 25)

println(total1)
println(total2)
```

**Çıktı:**

```text
30
55
```

Aynı isimli fonksiyonlar, gönderilen argümanların sayısına ve türlerine göre Kotlin tarafından ayırt edilir.

## Vararg (Değişken Sayıda Parametre)

Bazı durumlarda bir fonksiyona kaç adet argüman gönderileceğini önceden bilmeyebiliriz.

Kotlin'de bunun için `vararg` anahtar kelimesi kullanılır. `vararg`, fonksiyonun değişken sayıda argüman almasını sağlar.

**Syntax:**

```kotlin
fun functionName(vararg parameterName: DataType) {
    // İşlemler
}
```

`vararg` ile tanımlanan parametreye gönderilen değerler, fonksiyon içerisinde belirtilen türde bir dizi gibi kullanılabilir.

**Örnek:**

```kotlin
fun calculateTotal(vararg prices: Double): Double {
    var total = 0.0

    for (price in prices) {
        total += price
    }

    return total
}

val total1 = calculateTotal(120.50, 80.0)
val total2 = calculateTotal(120.50, 80.0, 45.90, 30.0)

println(total1)
println(total2)
```

**Çıktı:**

```text
200.5
276.4
```

Fonksiyon farklı sayıda argümanla çağrılabilir. Böylece her argüman sayısı için ayrı bir fonksiyon tanımlamaya gerek kalmaz.

### Vararg ile Dizi Gönderme

Bir dizi içerisindeki değerleri `vararg` parametresine göndermek istediğimizde spread (`*`) operatörünü kullanırız.

```kotlin
val prices = doubleArrayOf(120.50, 80.0, 45.90)

val total = calculateTotal(*prices)

println(total)
```

Spread operatörü, dizinin elemanlarının ayrı argümanlar olarak gönderilmesini sağlar.

### Vararg Parametresinin Konumu

Bir fonksiyon yalnızca bir adet `vararg` parametresi içerebilir.

`vararg` parametresi son sırada değilse, kendisinden sonraki parametreleri isimlendirilmiş argümanlarla göndermek gerekebilir.

**Örnek:**

```kotlin
fun createReport(vararg scores: Int, title: String) {
    println(title)

    for (score in scores) {
        println(score)
    }
}

createReport(85, 90, 95, title = "Sınav Sonuçları")
```

Burada `scores` değişken sayıda değer alırken `title` parametresi sabit bir değeri temsil eder.

## Gerçek Hayatta Kullanım Alanları

Function overloading ve `vararg`, farklı ihtiyaçlara göre esnek fonksiyonlar tasarlamamızı sağlar.

- **E-ticaret:** Farklı sayıda ürünün fiyatlarını toplayan fonksiyonlar.
- **Kullanıcı yönetimi:** Farklı parametre kombinasyonlarıyla kullanıcı oluşturma işlemleri.
- **Raporlama:** Değişken sayıda ölçüm veya puan üzerinden hesaplama yapma.
- **Oyun geliştirme:** Bir veya birden fazla karaktere hasar uygulama ya da farklı sayıda oyuncunun puanlarını hesaplama.

Function overloading, aynı işlemin farklı parametrelerle gerçekleştirilmesine olanak tanırken `vararg`, fonksiyonun değişken sayıda argümanla çalışmasını sağlar.

İki özellik birbirinden farklıdır ve ihtiyaç duyulan senaryoya göre tercih edilir.