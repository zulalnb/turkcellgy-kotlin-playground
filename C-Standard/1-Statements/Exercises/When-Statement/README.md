# When İfadesi

## Alıştırma: EFT İşlem Zamanı Kontrolü

### Amaç

Bu alıştırmada Kotlin `when` ifadesi kullanılarak bir EFT işleminin hangi gün ve saatte gerçekleştirilebileceği kontrol edilir.

Kullanıcının işlem yapmak istediği gün ve saat bilgisine göre işlemin hemen gerçekleştirilip gerçekleştirilemeyeceği veya en yakın hangi zamanda yapılacağı belirlenir.

### Senaryo

Bir bankacılık uygulamasında EFT işlemi yapılmak istenmektedir.

İşlem yapılacak gün ve saat bilgisinin mesai günleri ve saatleri içerisinde olup olmamasına göre kullanıcının işleminin gerçekleştirilebileceği en yakın zaman hakkında bilgilendirme yapılması gerekir.

- Hafta içi günlerde (1–5) saat 09:00–17:00 arasında işlem gerçekleştirilir.
- Hafta içi saat 00:00–08:00 arasında yapılan işlem talepleri aynı gün saat 09:00'da gerçekleştirilir.
- Hafta içi saat 18:00–24:00 arasında yapılan işlem talepleri bir sonraki gün saat 09:00'da gerçekleştirilir.
- Cuma günü mesai saatleri sonrasında yapılan işlemler 3 gün sonra saat 09:00'da gerçekleştirilir.
- Cumartesi günü yapılan işlemler 2 gün sonra saat 09:00'da gerçekleştirilir.
- Pazar günü yapılan işlemler ertesi gün saat 09:00'da gerçekleştirilir.

### Kullanılan Konular

- `when` ifadesi
- İç içe `when` ifadeleri
- Aralık ifadeleri (`in`)
- `else` bloğu

### Kaynak Kod

Alıştırmanın Kotlin kodu `Main.kt` dosyasında bulunmaktadır.