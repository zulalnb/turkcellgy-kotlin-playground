# Kişi Yaşı Doğrulama

## Alıştırma: Person Age Validation

### Amaç

Bir kişinin yaş bilgisini belirli sınırlar içerisinde tutmak ve geçersiz yaş değerlerinde exception fırlatmak.

### Senaryo

Adı, soyadı ve yaşı bulunan bir `Person` sınıfı oluşturulmalıdır.

- `firstName` ve `lastName` özellikleri kişinin adını ve soyadını tutmalıdır.
- `age` özelliği başlangıçta `null` olabilmelidir.
- Yaş değerine sınıf dışından doğrudan atama yapılamamalıdır.
- Yaş bilgisi yalnızca `addAge` metodu üzerinden güncellenebilmelidir.
- Yaş değeri 0 ile 120 arasında olmalıdır.
- Bu aralığın dışında bir değer verilirse exception fırlatılmalıdır.
- Fırlatılan exception `try-catch` yapısıyla yakalanmalı ve mesajı ekrana yazdırılmalıdır.

### Kullanılan Konular

- Sınıf ve constructor
- Property kullanımı
- Nullable türler
- Private setter
- Fonksiyon tanımlama
- Koşullu ifadeler
- Exception fırlatma (`throw`)
- Hata yakalama (`try-catch`)

### Kaynak Kod

Kaynak kod `Main.kt` dosyasında bulunmaktadır.