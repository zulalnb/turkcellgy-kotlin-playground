# Çalışan ve Yönetici Arayüzleri

## Alıştırma: Employee Interfaces

### Amaç

Bir iş yerindeki çalışanlar ve yöneticiler için ortak standartları belirlemek amacıyla interface yapısını kullanmak.

### Senaryo

Bir iş yerinde müdür, müdür yardımcısı, yazılımcı ve temizlik görevlisi gibi farklı görevlerde çalışan kişiler bulunmaktadır.

Çalışanlar için sicil numarası, ad ve soyad bilgileri zorunludur. Ayrıca her çalışan izin kullanabilir.

Yöneticiler ise çalışanların tüm özelliklerine sahip olmakla birlikte, kendilerine bağlı çalışanları denetlemekle de sorumludur.

- `IEmployee` arayüzü çalışanların ortak özelliklerini ve izin kullanma davranışını tanımlamalıdır.
- `IManager` arayüzü `IEmployee` arayüzünden türetilmelidir.
- `IManager` ayrıca çalışanları denetleme davranışını tanımlamalıdır.
- `Employee` sınıfı `IEmployee` arayüzünü uygulamalıdır.
- `Manager` sınıfı `IManager` arayüzünü uygulamalıdır.

### Kullanılan Konular

- Interface tanımlama
- Interface uygulama (`: IEmployee`)
- Interface kalıtımı
- Özellikleri (`property`) override etme
- Fonksiyonları override etme

### Kaynak Kod

Kaynak kod `Main.kt` dosyasında bulunmaktadır.