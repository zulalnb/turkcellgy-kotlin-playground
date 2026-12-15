# Exception Handling (Hata Yönetimi)

Programlarımızı geliştirirken bazı durumlarda beklenmeyen hatalarla karşılaşabiliriz. Kullanıcıdan alınan hatalı veriler, bulunamayan dosyalar veya başarısız ağ istekleri bunlara örnektir.

Bu tür durumlarda programın kontrolsüz şekilde sonlanmasını önlemek ve hataları yönetebilmek için Kotlin'de **Exception Handling (Hata Yönetimi)** mekanizmasını kullanırız.

Bunun yanı sıra, kullanıcıya karşılaştığı sorunla ilgili anlaşılır geri bildirimler (feedback) sunmak, hatanın nasıl giderilebileceğini göstermek ve kullanıcıyı doğru şekilde yönlendirmek açısından da hata yönetimi önemli bir yere sahiptir.

## Try-Catch

Şu ana kadar yazdığımız kodlarda bazı durumlarda ön kontroller yaparak hata oluşmasının önüne geçtik. Örneğin, kullanmak istediğimiz bir nesnenin `null` olup olmadığını kontrol ederek `NullPointerException` oluşmasını engelleyebiliriz.

Ancak her hatayı önceden kontrol etmek mümkün değildir. Bazı hatalar program çalışırken ortaya çıkar. Bu gibi durumlarda `try-catch` yapısından yararlanırız.

### Try

`try` bloğunun içerisine hata oluşma ihtimali bulunan kodları yazarız.

```kotlin
try {
    // Hata oluşma ihtimali bulunan kodlar
}
```

Try bloğunda herhangi bir satırda exception oluşursa o satırdan sonraki kodlar çalıştırılmaz ve uygun bir `catch` bloğuna geçilir.

### Catch

`catch`, try bloğunda oluşan exception'ları yakalamak ve yönetmek için kullanılır.

```kotlin
try {
    val quantity = "abc".toInt()
} catch (e: NumberFormatException) {
    println("Geçersiz sayı formatı.")
}
```

Bu örnekte `"abc"` metni bir tam sayıya dönüştürülemediği için `NumberFormatException` oluşur. Hata, ilgili catch bloğu tarafından yakalanır ve hata mesajı yerine belirlediğimiz işlem gerçekleştirilir.

Birden fazla `catch` bloğu tanımlayabiliriz. Böylece farklı exception türlerini ayrı ayrı yönetebiliriz.

```kotlin
try {
    val quantity = "abc".toInt()
} catch (e: NumberFormatException) {
    println("Girilen değer bir sayı değil.")
} catch (e: Exception) {
    println("Beklenmeyen bir hata oluştu: ${e.message}")
}
```

Burada dikkat etmemiz gereken önemli bir nokta vardır: Catch blokları spesifik exception türünden daha genel exception türüne doğru sıralanmalıdır.

Örneğin `NumberFormatException`, `Exception` sınıfından türediği için önce `NumberFormatException`, sonra `Exception` yazılmalıdır. Aksi durumda daha genel olan `Exception` bloğu hatayı zaten yakalayacağından sonraki catch bloğuna ulaşılamaz.

**Exception türlerinden bazıları:**

| Exception | Açıklama |
|---|---|
| `NumberFormatException` | Bir metnin sayısal türe dönüştürülememesi |
| `NullPointerException` | Null bir referans üzerinden işlem yapılmaya çalışılması |
| `IndexOutOfBoundsException` | Bir koleksiyon veya dizinin geçersiz indeksine erişilmesi |
| `IllegalArgumentException` | Bir fonksiyona geçersiz argüman gönderilmesi |
| `IllegalStateException` | Bir nesnenin geçerli olmayan durumdayken kullanılması |

Eğer oluşan exception hiçbir catch bloğuyla eşleşmezse hata yakalanmadan çağrı zincirinde üst seviyelere aktarılır. Daha üst seviyelerde de yakalanmazsa ilgili iş parçacığı sonlanabilir ve uygulamanın çalışması etkilenebilir.

### Finally

Bazı durumlarda hata oluşsa da oluşmasa da belirli kodların çalışmasını isteriz. Bu gibi durumlarda `finally` bloğunu kullanırız.

```kotlin
try {
    println("Dosya okunuyor.")
} catch (e: Exception) {
    println("Dosya okunurken hata oluştu.")
} finally {
    println("İşlem tamamlandı.")
}
```

`finally` bloğu, try-catch işleminin sonucundan bağımsız olarak normal program akışında çalıştırılır.

Özellikle dosya, veritabanı veya ağ bağlantısı gibi kaynakların kapatılması ve temizlenmesi gereken durumlarda kullanılabilir.

### Try Expression

Kotlin'de `try-catch` yalnızca bir kontrol yapısı değildir; aynı zamanda bir expression olarak da kullanılabilir. Yani `try-catch` sonucunu bir değişkene atayabiliriz.

```kotlin
val quantity = try {
    "25".toInt()
} catch (e: NumberFormatException) {
    -1
}

println(quantity) // 25
```

Bu örnekte dönüşüm başarılı olursa `quantity` değişkenine `25`, hata oluşursa `-1` atanır.

`finally` bloğunun değeri, try expression sonucunu belirlemek için kullanılmaz.

## Throw

`try-catch` yapısı program çalışırken oluşan exception'ları yakalamamızı sağlarken `throw` ifadesi kendi kodumuz içerisinden bilinçli olarak exception fırlatmamıza olanak tanır.

Bir fonksiyonun gerçekleştirdiği işlem sırasında hata oluşursa bu hatayı fonksiyonu çağıran tarafa bildirmek isteyebiliriz. Böylece fonksiyonu çağıran taraf, hatayı nasıl yöneteceğine kendisi karar verebilir.

`throw` ile bir exception nesnesi fırlatırız.

```kotlin
throw Exception("Bir hata oluştu.")
```

Kotlin'de farklı amaçlar için kullanabileceğimiz hazır exception türleri de bulunur. Örneğin:

- `IllegalArgumentException`: Fonksiyona geçersiz bir argüman gönderildiğinde.
- `IllegalStateException`: İşlem için uygun olmayan bir durumla karşılaşıldığında.
- `Exception`: Daha genel bir hata durumu ifade edilmek istendiğinde.

### Fonksiyon İçerisinde Exception Fırlatmak

Örneğin bir ürünün stok miktarını azaltan fonksiyonumuz olsun. Stok miktarının yeterli olmadığı durumda işlemi gerçekleştirmek yerine exception fırlatabiliriz.

```kotlin
fun decreaseStock(currentStock: Int, quantity: Int): Int {
    if (quantity <= 0) {
        throw IllegalArgumentException("Miktar sıfırdan büyük olmalıdır.")
    }

    if (quantity > currentStock) {
        throw IllegalStateException("Yeterli stok bulunmuyor.")
    }

    return currentStock - quantity
}
```

Fonksiyonun kullanımı:

```kotlin
val remainingStock = try {
    decreaseStock(10, 15)
} catch (e: IllegalStateException) {
    println(e.message)
    0
}

println(remainingStock) // 0
```

Burada stok miktarı yetersiz olduğu için fonksiyon `IllegalStateException` fırlatır. Bu exception, fonksiyonu çağıran taraftaki catch bloğunda yakalanır.

Böylece fonksiyon kendi sorumluluğu olan stok kontrolünü gerçekleştirirken hatanın nasıl yönetileceği kararını çağıran tarafa bırakır.

### Require ve Check

Kotlin, belirli koşullar sağlanmadığında exception fırlatmak için `require()` ve `check()` fonksiyonlarını da sunar.

- `require()`: Fonksiyona gönderilen argümanların geçerliliğini kontrol eder. Koşul sağlanmazsa `IllegalArgumentException` fırlatır.
- `check()`: Programın veya nesnenin mevcut durumunun geçerliliğini kontrol eder. Koşul sağlanmazsa `IllegalStateException` fırlatır.

```kotlin
fun calculateDiscount(price: Double, discountRate: Double): Double {
    require(price >= 0) {
        "Fiyat negatif olamaz."
    }

    require(discountRate in 0.0..1.0) {
        "İndirim oranı 0 ile 1 arasında olmalıdır."
    }

    return price * (1 - discountRate)
}
```

Bu örnekte fiyatın negatif olmaması ve indirim oranının geçerli aralıkta bulunması beklenir. Koşullardan biri sağlanmazsa ilgili exception otomatik olarak fırlatılır.

### Throws ve @Throws

Java'da bazı exception türleri checked exception olarak tanımlanır. Bu tür exception'ların fırlatılabileceği metotların `throws` bildirimi yapması gerekir.

Kotlin'de ise Java'daki gibi checked exception zorunluluğu bulunmaz. Bir fonksiyon exception fırlatabileceği için ayrıca bildirim yapmak zorunda değildir.

Ancak Kotlin fonksiyonlarının Java tarafından çağrılması durumunda Java tarafına exception bilgisini bildirmek için `@Throws` anotasyonu kullanılabilir.

```kotlin
@Throws(java.io.IOException::class)
fun readFile() {
    // Dosya okuma işlemi
}
```

Burada `@Throws`, Java tarafındaki birlikte çalışabilirlik (interoperability) için kullanılır.

## Gerçek Hayatta Kullanım Alanları

Exception handling, uygulamalarda beklenmeyen durumları kontrol altında tutmak ve işlemlerin güvenli şekilde yönetilmesini sağlamak için kullanılır.

- **Dosya İşlemleri:** Dosyanın bulunamaması, okunamaması veya yazma sırasında hata oluşması durumlarında.
- **API ve Ağ İstekleri:** Sunucuya ulaşılamaması, bağlantının kesilmesi veya beklenmeyen yanıtlar alınması durumlarında.
- **Veritabanı İşlemleri:** Veritabanı bağlantısının kurulamaması veya sorguların başarısız olması durumlarında.
- **Kullanıcı Girdileri:** Sayısal değer beklenen bir alana geçersiz veri girilmesi durumunda.
- **E-Ticaret Uygulamaları:** Yetersiz stok, geçersiz sipariş miktarı veya uygun olmayan ödeme işlemlerinde.
- **Kimlik Doğrulama:** Yetkisiz işlem veya geçersiz oturum durumlarında.

Exception handling kullanmak, tüm hataları görmezden gelmek veya her hatayı genel bir catch bloğuyla gizlemek anlamına gelmez. Hataları mümkün olduğunca doğru yerde, uygun şekilde ele almak gerekir.