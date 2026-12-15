# ArrayList

Dizilerde oluşturulma sırasında belirlenen eleman sayısı sabittir. Sonradan doğrudan eleman ekleyerek veya silerek dizinin boyutunu değiştiremeyiz.

Bu durum, eleman sayısını önceden bilmediğimiz veya çalışma sırasında yeni elemanlar eklememiz gereken senaryolarda kısıtlayıcı olabilir.

Bu gibi durumlarda **ArrayList** gibi dinamik koleksiyon yapılarından yararlanabiliriz.

ArrayList, eleman sayısının ihtiyaç doğrultusunda artıp azalmasına izin veren bir liste sınıfıdır. Arka planda dinamik olarak büyüyebilen bir dizi kullanır. Kapasitesi dolduğunda daha büyük bir dizi oluşturup mevcut elemanları buraya taşıyabilir.

## ArrayList Oluşturma

Kotlin'de `arrayListOf()` fonksiyonu ile ArrayList oluşturabiliriz:

```kotlin
val taskList = arrayListOf<String>()

taskList.add("Complete Kotlin notes")
taskList.add("Review Android project")
taskList.add("Prepare GitHub README")
```

Bu örnekte String türünde elemanlar tutan boş bir ArrayList oluşturulmuş ve sonradan elemanlar eklenmiştir.

Başlangıçta elemanlar vererek de ArrayList oluşturabiliriz:

```kotlin
val examScores = arrayListOf(85, 90, 75, 95)
```

## MutableList ve ArrayList Arasındaki Fark

Bu iki kavramı birbirinden ayırmak önemlidir.

**MutableList bir interface, ArrayList ise bir class'tır.**

### MutableList

`MutableList`, Kotlin'in standart koleksiyon arayüzlerinden biridir. Eleman ekleme, silme ve güncelleme gibi değişiklik işlemlerini destekleyen listelerin hangi özelliklere sahip olması gerektiğini tanımlar.

`mutableListOf()` fonksiyonu ile değiştirilebilir bir liste oluşturabiliriz:

```kotlin
val tasks: MutableList<String> = mutableListOf(
    "Design homepage",
    "Fix login bug"
)

tasks.add("Write tests")
tasks.removeAt(0)
```

Burada `tasks` değişkeninin tipi `MutableList<String>` olarak belirtilmiştir.

### ArrayList

`ArrayList`, MutableList arayüzünü uygulayan somut bir sınıftır. Yani MutableList tarafından tanımlanan işlemleri gerçekleştirir.

`arrayListOf()` fonksiyonu ile ArrayList oluşturabiliriz:

```kotlin
val tasks: ArrayList<String> = arrayListOf(
    "Design homepage",
    "Fix login bug"
)

tasks.add("Write tests")
tasks.removeAt(0)
```

Bu örnekte değişkenin tipi doğrudan `ArrayList<String>` olarak belirtilmiştir.

### İkisi Arasındaki İlişki

Bir ArrayList aynı zamanda MutableList olarak kullanılabilir. Çünkü ArrayList, MutableList arayüzünü uygular.

```kotlin
val tasks: MutableList<String> = arrayListOf(
    "Design homepage",
    "Fix login bug"
)

tasks.add("Write tests")
```

Burada oluşturulan nesne bir ArrayList'tir ancak değişkenin tipi MutableList olarak tanımlanmıştır.

Bu yaklaşım, kodun belirli bir sınıfa bağımlı kalmasını önler. İleride farklı bir MutableList uygulamasına geçmek istediğimizde değişkenin kullanımını değiştirmemiz gerekmeyebilir.

| Özellik | MutableList | ArrayList |
|---|---|---|
| Türü | Interface | Class |
| Görevi | Değiştirilebilir liste davranışını tanımlar. | Bu davranışı gerçekleştirir. |
| Oluşturma | `mutableListOf()` | `arrayListOf()` |
| Eleman ekleme | Destekler | Destekler |
| Eleman silme | Destekler | Destekler |
| Eleman güncelleme | Destekler | Destekler |
| Arka plan yapısı | Uygulamaya bağlıdır. | Dinamik dizi kullanır. |

### Ne Zaman ArrayList Kullanırız?

Genel Kotlin geliştirmesinde çoğunlukla `MutableList` tipini kullanmak yeterlidir. Ancak belirli durumlarda doğrudan ArrayList sınıfına ihtiyaç duyabiliriz:

- **Java ile birlikte çalışırken:** Java kütüphaneleri veya metotları özellikle `ArrayList` bekliyorsa.
- **Kapasiteyi yönetmek istediğimizde:** JVM üzerinde ArrayList'in sunduğu `ensureCapacity()` ve `trimToSize()` gibi metotlardan yararlanmak istediğimizde.
- **Belirli bir implementasyona ihtiyaç duyduğumuzda:** Kodumuzda özellikle ArrayList sınıfının kullanılmasını istediğimizde.

Genel kullanımda `MutableList` tipini tercih etmek daha esnektir. Çünkü kodumuzu belirli bir uygulamaya bağımlı hâle getirmemiş oluruz.

## ArrayList'e Özgü Kapasite Metotları

ArrayList'in önemli özelliklerinden biri, eleman sayısından bağımsız olarak bir kapasiteye sahip olmasıdır.

- **Size:** Listenin mevcut eleman sayısını ifade eder.
- **Capacity:** Listenin mevcut elemanları saklamak için ayırdığı alanı ifade eder.

Örneğin 5 elemanlı bir ArrayList'in kapasitesi 10 olabilir. Bu durumda yeni elemanlar eklenirken hemen yeni bir dizi oluşturulması gerekmez.

JVM üzerindeki ArrayList sınıfında kapasiteyi yönetmek için iki önemli metot bulunur:

### ensureCapacity()

Listenin belirli bir sayıda elemanı saklayabilecek kapasiteye sahip olmasını sağlar. Gerekirse iç dizinin kapasitesini önceden artırır.

```kotlin
val products = arrayListOf<String>()

products.ensureCapacity(100)

products.add("Laptop")
products.add("Monitor")
```

Bu örnekte listeye ileride çok sayıda eleman ekleneceği öngörülerek kapasite önceden hazırlanmıştır. Böylece büyüme sırasında tekrar tekrar kapasite artırılması ihtiyacı azaltılabilir.

### trimToSize()

Listenin kapasitesini mevcut eleman sayısına yaklaştırır. Kullanılmayan fazla kapasitenin azaltılmasına yardımcı olur.

```kotlin
val products = arrayListOf(
    "Laptop",
    "Monitor",
    "Keyboard"
)

products.trimToSize()
```

Bu işlem özellikle çok sayıda elemanın silinmesinden sonra kullanılabilir.

**Not:** `ensureCapacity()` ve `trimToSize()` Java/JVM ArrayList implementasyonuna özgü metotlardır. Her Kotlin platformunda aynı şekilde kullanılabilir oldukları varsayılmamalıdır.

## Eleman Ekleme

`add()` metodu ile listeye yeni eleman ekleyebiliriz. İndeks belirtilirse eleman ilgili konuma eklenir.

```kotlin
val notificationList = arrayListOf(
    "New message",
    "Payment received"
)

notificationList.add("New follower")
notificationList.add(1, "Order shipped")

println(notificationList)
```

## Elemanlara Erişme

Elemanlara indeks numaralarıyla veya `get()` metodu kullanılarak erişilebilir.

```kotlin
val notificationList = arrayListOf(
    "New message",
    "Payment received",
    "Order shipped"
)

println(notificationList[0])
println(notificationList.get(1))
```

## Eleman Güncelleme ve Silme

Mevcut elemanları indeks üzerinden güncelleyebilir, `remove()` veya `removeAt()` metotlarıyla silebiliriz.

```kotlin
val tasks = arrayListOf(
    "Design homepage",
    "Fix login bug",
    "Write tests"
)

tasks[0] = "Redesign homepage"
tasks.remove("Fix login bug")
tasks.removeAt(1)
```

## ArrayList ve Veri Tipleri

ArrayList oluştururken hangi veri tipinde elemanlar saklayacağımızı belirtebiliriz:

```kotlin
val productNames = arrayListOf<String>()
val productPrices = arrayListOf<Double>()
```

Belirlenen veri tipine uygun olmayan elemanlar eklenemez.

Farklı veri tiplerini aynı ArrayList içerisinde saklamak istediğimizde ortak bir üst tip olan `Any` kullanılabilir:

```kotlin
val mixedValues = arrayListOf<Any>()

mixedValues.add("Laptop")
mixedValues.add(25000)
mixedValues.add(2.5)
```

Ancak farklı veri tiplerini aynı koleksiyonda tutmak her zaman gerekli değildir. Mümkün olduğunda belirli bir veri tipine bağlı kalmak, verilerin daha tutarlı ve güvenli yönetilmesini sağlar.

## Filtreleme (Filter)

ArrayList üzerinde kullanabileceğimiz metotlardan biri de `filter()` metodudur.

`filter()`, belirtilen koşulu sağlayan elemanlardan oluşan yeni bir liste döndürür. Bu koşul, bir **predicate** (koşul ifadesi) olarak tanımlanır.

```kotlin
val productNames = arrayListOf(
    "Keyboard",
    "Monitor",
    "Mouse",
    "Headphones"
)

val filteredProducts = productNames.filter { it.length > 6 }

println(filteredProducts)
println(filteredProducts.size)
```

Bu örnekte karakter sayısı 6'dan fazla olan ürün isimleri filtrelenir.

Burada:

- `filter()` filtreleme işlemini gerçekleştirir.
- `{ ... }` lambda ifadesidir.
- `it`, o sırada kontrol edilen elemanı temsil eder.
- `it.length > 6` filtreleme koşuludur.

`filter()` orijinal listeyi değiştirmez; koşulu sağlayan elemanlardan yeni bir liste oluşturur.

**Not:** `filter()` yalnızca ArrayList'e özgü değildir. Kotlin koleksiyonlarında genel olarak kullanılabilen bir fonksiyondur.

## ArrayList Elemanları Üzerinde Döngü Kullanımı

ArrayList içerisindeki elemanlar üzerinde sırayla gezinmek ve her eleman için işlem yapmak amacıyla `for`, `forEach()` ve `forEachIndexed()` kullanılabilir.

### for Döngüsü

`for` döngüsü, ArrayList içerisindeki elemanlara sırayla erişmemizi sağlar.

```kotlin
val examScores = arrayListOf(85, 92, 76, 90)

for (score in examScores) {
    println(score)
}
```

İndeks numarasına da ihtiyaç duyduğumuzda `indices` özelliğini kullanabiliriz:

```kotlin
val products = arrayListOf("Laptop", "Tablet", "Phone")

for (index in products.indices) {
    println("${index}: ${products[index]}")
}
```

### forEach()

`forEach()`, ArrayList içerisindeki her eleman için belirlediğimiz işlemi gerçekleştirir. Lambda ifadesi kullanır.

```kotlin
val usernames = arrayListOf("ayse", "mehmet", "zeynep")

usernames.forEach { username ->
    println("Welcome, $username")
}
```

Lambda içerisinde eleman adına ihtiyaç duyulmuyorsa `it` anahtar kelimesiyle mevcut elemana erişebiliriz:

```kotlin
val temperatures = arrayListOf(18, 22, 25, 19)

temperatures.forEach {
    println("$it °C")
}
```

### forEachIndexed()

`forEachIndexed()`, `forEach()` metodundan farklı olarak her elemanla birlikte indeks numarasına da erişmemizi sağlar.

```kotlin
val tasks = arrayListOf(
    "Complete the design",
    "Run the tests",
    "Publish the app"
)

tasks.forEachIndexed { index, task ->
    println("${index + 1}. $task")
}
```

### Aralarındaki Farklar

| Kullanım | Açıklama |
|---|---|
| `for` | Elemanlar üzerinde döngü kurar. İndeks ve döngü kontrolü üzerinde daha fazla esneklik sağlar. |
| `forEach()` | Her eleman için belirtilen işlemi gerçekleştirir. |
| `forEachIndexed()` | Her elemanla birlikte indeks numarasını da verir. |

`for` döngüsünde `break` ve `continue` ifadeleri kullanılabilir. `forEach()` ve `forEachIndexed()` ise standart döngülerdeki gibi `break` ve `continue` kullanımını desteklemez.

**Not:** Bu üç yöntem ArrayList'e özgü değildir. Kotlin koleksiyonlarında genel olarak kullanılabilirler.

## Önemli Özellikleri

- ArrayList, MutableList arayüzünü uygulayan bir sınıftır.
- Eleman sayısı çalışma sırasında artırılabilir veya azaltılabilir.
- Elemanlara indeks numaralarıyla erişilebilir.
- Eleman ekleme, silme ve güncelleme işlemleri yapılabilir.
- Belirli bir veri tipiyle sınırlandırılabilir.
- `Any` kullanılarak farklı veri tipleri aynı koleksiyonda tutulabilir.
- `filter()` gibi fonksiyonlarla koleksiyon üzerinde filtreleme yapılabilir.
- Arka planda dinamik bir dizi kullanır.
- JVM üzerinde `ensureCapacity()` ve `trimToSize()` gibi kapasite yönetimi metotları sunar.

**Gerçek hayatta kullanım alanları:**

- Kullanıcının görev listesini yönetmek.
- Alışveriş sepetine ürün eklemek ve silmek.
- Uygulama bildirimlerini saklamak.
- Bir mesajlaşma uygulamasında mesaj listesini yönetmek.
- Çok sayıda elemanın ekleneceği bilinen listelerde kapasiteyi önceden ayarlamak.