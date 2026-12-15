# Özellik Doğrulama

## Alıştırma: Square Sınıfı ile Özellik Doğrulama

### Amaç

Bu alıştırmada Kotlin sınıflarında özelliklerin (`property`) getter ve setter metotlarını kullanarak değer kontrolü yapılması ve hesaplanan özelliklerin oluşturulması amaçlanmaktadır.

### Senaryo

Bir kareyi temsil eden `Square` sınıfı oluşturulmalıdır.

- `edge` özelliği karenin kenar uzunluğunu tutar.
- Kenar uzunluğu sıfırdan büyük olmalıdır. Negatif veya sıfır bir değer atanırsa özellik `0f` değerini almalıdır.
- `perimeter` özelliği karenin çevresini hesaplar. Çevre, kenar uzunluğunun dört ile çarpılmasıyla bulunur.
- `perimeter` özelliğinin setter metodu dışarıdan erişime kapalı olmalıdır.

### Kullanılan Konular

- Sınıf tanımlama
- Property kullanımı
- Custom getter ve setter
- `field` anahtar kelimesi
- Private setter
- Hesaplanan özellikler

### Kaynak Kod

Kaynak kod `Main.kt` dosyasında bulunmaktadır.