# Asynchronous Programming (Asenkron Programlama)

Asenkron programlama, bir işlemin tamamlanmasını beklerken uygulamanın diğer işlemleri gerçekleştirmeye devam edebilmesini sağlar. Mobil uygulamalarda bu yaklaşım oldukça önemlidir. Özellikle web servislerinden veri alınması gibi zaman alabilecek işlemlerde, veriler işlenip kullanıcıya gösterilene kadar uygulamanın yanıt vermeye devam etmesi gerekir. Böylece kullanıcı, arka planda veri yüklenirken uygulamayı kullanmayı sürdürebilir.

Kotlin'de asenkron işlemler gerçekleştirmek için Coroutines, callback mekanizmaları ve farklı eşzamanlılık yaklaşımları kullanılabilir. Android'in eski API'lerinden `AsyncTask` da bu amaçla geliştirilmişti ancak artık deprecated durumdadır. Günümüzde Kotlin tabanlı Android uygulamalarında Coroutines yaygın olarak tercih edilen yaklaşımlardan biridir.

Asenkron programlama ile paralel çalışma aynı şey değildir. Asenkronluk, bir işlemin tamamlanmasını beklerken başka işlerin ilerleyebilmesini ifade eder. İşlemlerin mutlaka aynı anda veya farklı işlemci çekirdeklerinde çalışması gerekmez.

## AsyncTask (Deprecated)

`AsyncTask`, Android SDK içerisinde bulunan ve uzun sürebilecek işlemleri ana iş parçacığının (main thread) dışında gerçekleştirmek için kullanılan eski bir yapıdır.

Örneğin bir web servisinden veri alınırken bu işlemin ana iş parçacığında gerçekleştirilmesi, uygulamanın kullanıcı etkileşimlerine yanıt verememesine ve donmuş gibi görünmesine neden olabilir. `AsyncTask`, bu tür işlemleri arka planda gerçekleştirip sonuçları tekrar ana iş parçacığına aktarmak amacıyla kullanılıyordu.

AsyncTask içerisinde temel olarak üç aşama bulunuyordu:

- `onPreExecute()`: Arka plan işlemi başlamadan önce ana iş parçacığında çalışır.
- `doInBackground()`: Asıl işlem arka planda gerçekleştirilir.
- `onPostExecute()`: Arka plan işlemi tamamlandığında sonuç ana iş parçacığında işlenir.

**Örnek:**

```kotlin
class DownloadTask : AsyncTask<Void, Void, String>() {

    override fun onPreExecute() {
        super.onPreExecute()
        println("İndirme başlıyor.")
    }

    override fun doInBackground(vararg params: Void?): String {
        Thread.sleep(3000)
        return "İndirme tamamlandı."
    }

    override fun onPostExecute(result: String) {
        super.onPostExecute(result)
        println(result)
    }
}
```

Bu örnekte işlem arka planda gerçekleştirilir ve tamamlandığında sonuç ana iş parçacığına aktarılır.

Ancak `AsyncTask`, Android 11 (API 30) ile deprecated olarak işaretlenmiştir. Yaşam döngüsü yönetimi, yapılandırma değişiklikleri ve bellek sızıntısı gibi konularda sorunlara yol açabilmesi nedeniyle yeni projelerde kullanılması önerilmez. Bunun yerine Kotlin Coroutines gibi modern yaklaşımlar tercih edilir.

## Coroutines (Kotlin Coroutines)

Coroutines, Kotlin'de asenkron ve eşzamanlı işlemleri daha kolay yönetmemizi sağlayan bir yapıdır. Uzun sürebilecek işlemleri ana iş parçacığını bloke etmeden gerçekleştirmemize olanak tanır.

Coroutines, thread'lerin yerini alan bir yapı değildir. Thread'ler üzerinde çalışabilen, işlemlerin askıya alınmasını ve devam ettirilmesini sağlayan daha hafif bir eşzamanlılık mekanizmasıdır.

Coroutines kullanabilmek için `kotlinx-coroutines` kütüphanesinden yararlanırız.

### Suspend Functions

Coroutine içerisinde çalıştırılabilen ve gerektiğinde yürütülmesi geçici olarak askıya alınabilen fonksiyonlara **suspend function (askıya alınabilir fonksiyon)** denir.

Bir fonksiyonu suspend olarak tanımlamak için `suspend` anahtar kelimesini kullanırız.

```kotlin
suspend fun fetchData(): String {
    delay(2000)
    return "Veriler alındı."
}
```

Burada `delay()` fonksiyonu iki saniyelik bekleme gerçekleştirir. Ancak `Thread.sleep()` fonksiyonundan farklı olarak çalıştığı thread'i bloke etmez; coroutine'in yürütülmesini geçici olarak askıya alır.

Suspend fonksiyonlar doğrudan normal bir fonksiyondan çağrılamaz. Bir coroutine içerisinden veya başka bir suspend fonksiyondan çağrılmaları gerekir.

### CoroutineScope

Coroutine'lerin hangi kapsam içerisinde çalışacağını belirlemek için `CoroutineScope` kullanılır.

Her coroutine bir scope içerisinde başlatılır. Scope, coroutine'lerin yaşam döngüsünü ve iptal edilmesini yönetmeye yardımcı olur.

### Launch

`launch`, yeni bir coroutine başlatmak için kullanılır. Geriye `Job` nesnesi döndürür. Bu nesne üzerinden coroutine'in iptal edilmesi veya tamamlanmasının beklenmesi gibi işlemler gerçekleştirilebilir.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        delay(2000)
        println("İşlem tamamlandı.")
    }

    println("Coroutine başlatıldı.")

    job.join()
    println("Program devam ediyor.")
}
```

**Çıktı:**

```text
Coroutine başlatıldı.
İşlem tamamlandı.
Program devam ediyor.
```

Burada `launch` yeni bir coroutine başlatır. `delay()` işlemi askıya alırken ana coroutine çalışmaya devam eder. `job.join()` ise başlatılan coroutine'in tamamlanmasını bekler.

`runBlocking`, coroutine çalıştırmak için kullanılan ve çağrıldığı thread'i coroutine tamamlanana kadar bloke eden bir fonksiyondur. Genellikle öğrenme aşamasında ve testlerde kullanılır; Android arayüzünde doğrudan kullanılması önerilmez.

### Async ve Await

`async`, `launch` gibi yeni bir coroutine başlatır ancak farklı olarak `Deferred` nesnesi döndürür. Bu nesne, coroutine tamamlandığında elde edilecek sonucu temsil eder.

Sonucu almak için `await()` fonksiyonunu kullanırız.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val firstRequest = async {
        delay(2000)
        "Kullanıcı bilgileri"
    }

    val secondRequest = async {
        delay(2000)
        "Sipariş bilgileri"
    }

    println(firstRequest.await())
    println(secondRequest.await())
}
```

**Çıktı:**

```text
Kullanıcı bilgileri
Sipariş bilgileri
```

Burada iki işlem de ayrı coroutine'lerde başlatılır. Birbirlerini beklemeden çalışmaya başlarlar. `await()` çağrıldığında ilgili coroutine'in sonucunu bekleriz.

`launch` ile `async` arasındaki temel fark:

| launch | async |
|---|---|
| `Job` döndürür. | `Deferred` döndürür. |
| Bir sonuç değeri döndürmek için kullanılmaz. | Sonuç değeri elde etmek için kullanılır. |
| `join()` ile tamamlanması beklenir. | `await()` ile sonucu beklenir. |

### Dispatchers

Coroutine'lerin hangi thread veya thread havuzunda çalışacağını belirlemek için `Dispatchers` kullanılır.

Başlıca dispatcher türleri şunlardır:

| Dispatcher | Kullanım amacı |
|---|---|
| `Dispatchers.Main` | Android arayüzüyle ilgili işlemler |
| `Dispatchers.IO` | Dosya, ağ ve veritabanı gibi giriş/çıkış işlemleri |
| `Dispatchers.Default` | Yoğun işlemci gücü gerektiren hesaplamalar |

Örneğin web servisinden veri almak için `Dispatchers.IO` kullanabiliriz. Arayüzü güncellemek için ise `Dispatchers.Main` kullanılır.

### WithContext

Bir coroutine içerisindeyken belirli bir işlemi farklı bir dispatcher üzerinde gerçekleştirmek için `withContext()` kullanırız.

```kotlin
import kotlinx.coroutines.*

suspend fun fetchUserData(): String {
    return withContext(Dispatchers.IO) {
        delay(2000)
        "Kullanıcı bilgileri alındı."
    }
}
```

Bu örnekte işlem `Dispatchers.IO` üzerinde gerçekleştirilir. İşlem tamamlandığında sonuç coroutine'in devam ettiği bağlama geri döner.

### Android'de Coroutines Kullanımı

Android uygulamalarında coroutine başlatmak için `lifecycleScope` gibi yaşam döngüsüne bağlı scope'lar kullanılabilir.

Örneğin bir Activity içerisinde:

```kotlin
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

lifecycleScope.launch {
    val userData = withContext(Dispatchers.IO) {
        // Web servisinden veri alma işlemi
        "Kullanıcı bilgileri"
    }

    // Ana thread üzerinde arayüzü güncelleme
    println(userData)
}
```

Burada `lifecycleScope`, Activity'nin yaşam döngüsüne bağlı bir coroutine scope sağlar. Activity yok edildiğinde bu scope içerisindeki coroutine'ler de iptal edilir.

`withContext(Dispatchers.IO)` ile ağ işlemini arka plan için uygun bir dispatcher üzerinde gerçekleştiririz. İşlem tamamlandığında `lifecycleScope.launch` bloğunun devamı ana dispatcher üzerinde çalışır ve arayüz güncellenebilir.

Gerçek projelerde web servisleriyle çalışırken Retrofit gibi kütüphanelerle suspend fonksiyonlar tanımlayarak bu işlemleri daha kolay yönetebiliriz.

## Gerçek Hayatta Kullanım Alanları

Coroutines, Android uygulamalarında uzun sürebilecek işlemleri ana iş parçacığını bloke etmeden gerçekleştirmek için yaygın olarak kullanılır.

- **Web Servisleri:** API üzerinden kullanıcı, ürün veya sipariş bilgilerinin alınması ve gönderilmesi.
- **Veritabanı İşlemleri:** Verilerin okunması, eklenmesi, güncellenmesi ve silinmesi.
- **Dosya İşlemleri:** Dosyaların okunması, yazılması ve indirilmesi.
- **Görsel İşleme:** Büyük görsellerin yüklenmesi veya işlenmesi.
- **Arka Plan İşlemleri:** Birden fazla işlemin birbirini beklemeden yürütülmesi.
- **Kullanıcı Arayüzü:** Uzun süren işlemler devam ederken uygulamanın kullanıcı etkileşimlerine yanıt vermeye devam etmesi.