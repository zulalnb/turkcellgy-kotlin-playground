# Async Task ve Coroutines

## Alıştırma: Arka Plan İşlemleri

### Amaç

Uzun süren bir hesaplama işlemini ana iş parçacığını (main thread) bloklamadan gerçekleştirmek ve sonucu işlem tamamlandıktan sonra ekrana yazdırmak.

### Senaryo

Bir milyara kadar olan sayıların toplamı hesaplanacaktır. Bu işlem iki farklı yaklaşımla gerçekleştirilir:

- `AsyncTask`: Eski Android uygulamalarında kullanılan, artık kullanımdan kaldırılmış yaklaşım.
- `Coroutines`: Kotlin'de eşzamansız işlemleri yönetmek için kullanılan yaklaşım.

### Kullanılan Konular

- Asenkron işlemler
- Arka plan işlemleri
- `AsyncTask`
- Kotlin Coroutines
- `CoroutineScope`
- `runBlocking`
- `launch`
- `withContext`
- `Dispatchers.Default`
- `Job`
- Lambda ifadeleri
- Fonksiyon referansları

### Kaynak Kod

Alıştırmanın iki farklı uygulaması ayrı dosyalarda bulunmaktadır:

- `Deprecated/Main.kt`: AsyncTask kullanılarak gerçekleştirilen uygulama.
- `Coroutines/Main.kt`: Kotlin Coroutines kullanılarak gerçekleştirilen uygulama.

### Not

`AsyncTask`, Android API'sinde kullanımdan kaldırılmıştır. Bu uygulama eski yaklaşımı tanımak amacıyla tutulmaktadır. Coroutines uygulaması ise aynı hesaplama işlemini daha güncel bir yaklaşımla gerçekleştirir.