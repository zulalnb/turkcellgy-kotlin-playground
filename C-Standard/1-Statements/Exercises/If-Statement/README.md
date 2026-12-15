# If İfadesi

## Alıştırma: EFT İşlem Zamanı Kontrolü

### Amaç

Bu alıştırmada Kotlin `if`, `else if` ve `else` koşul ifadeleri kullanılarak bir EFT işleminin gerçekleştirilebilirliği kontrol edilir.

Kullanıcının işlem yapmak istediği gün ve saat bilgisine göre işlemin gerçekleştirilip gerçekleştirilemeyeceği veya en yakın hangi zamanda yapılabileceği belirlenir.

### Senaryo

Bir bankacılık uygulamasında EFT işlemi yapılmak istenmektedir.

İşlem yapılacak gün ve saat bilgisine göre kullanıcının işleminin ne zaman gerçekleştirilebileceği hakkında bilgilendirme yapılması gerekir.

- Haftanın günü 1 ile 7 arasında olmalıdır.
- Hafta içi günlerde (1–5) saat bilgisi 0–24 aralığında olmalıdır.
- Hafta içi saat 09:00–18:00 aralığından önceki işlem talepleri için işlem bir sonraki gün saat 09:00'da gerçekleştirilecektir.
- Mesai saatleri içerisinde yapılan işlemler gerçekleştirilir.
- Cuma günü mesai saatleri dışında yapılan işlemler 2 gün sonra saat 09:00'da gerçekleştirilir.
- Cumartesi günü yapılan işlemler 2 gün sonra saat 09:00'da gerçekleştirilir.
- Pazar günü yapılan işlemler ertesi gün saat 09:00'da gerçekleştirilir.
- Geçersiz gün ve saat bilgileri için hata mesajı gösterilir.

### Kullanılan Konular

- `if` koşul ifadesi
- `else if` koşul ifadesi
- `else` koşul ifadesi
- İç içe koşul ifadeleri
- Mantıksal operatörler (`&&`)
- Karşılaştırma operatörleri (`>`, `<`, `<=`, `==`)

### Kaynak Kod

Alıştırmanın Kotlin kodu `Main.kt` dosyasında bulunmaktadır.