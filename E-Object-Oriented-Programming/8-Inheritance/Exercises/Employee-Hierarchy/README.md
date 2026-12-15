# Çalışan Hiyerarşisi

## Alıştırma: Employee Hierarchy

### Amaç

Bir iş yerindeki farklı görevlerde çalışan kişilerin bilgilerinin tutulduğu bir yapıyı kalıtım kullanarak modellemek.

### Senaryo

Bir iş yerinde müdür, müdür yardımcısı, yazılımcı ve temizlik görevlisi gibi farklı görevlerde çalışan kişiler bulunmaktadır.

Tüm çalışanların ortak bilgilerini tutan bir `Employee` temel sınıfı oluşturulmalıdır.

- `Employee` sınıfı çalışan numarası, adı ve soyadı bilgilerini tutmalıdır.
- `Developer` sınıfı yazılım geliştiricileri temsil etmeli ve proje adını tutmalıdır.
- `Cleaner` sınıfı temizlik görevlilerini temsil etmeli ve sorumlu olduğu alanı tutmalıdır.
- `ManagerialEmployee` sınıfı yöneticileri temsil etmeli ve ekibindeki çalışanları tutmalıdır.
- `AssistantManager` sınıfı müdür yardımcılarını temsil etmeli ve sorumluluk alanını tutmalıdır.
- `Manager` sınıfı müdürleri temsil etmeli ve sorumlu olduğu direktörlüğü tutmalıdır.

### Kullanılan Konular

- Sınıf tanımlama
- Kalıtım (`Inheritance`)
- Açık sınıflar (`open`)
- Temel sınıf ve alt sınıflar
- Constructor kullanımı
- `init` bloğu
- Nullable özellikler
- `ArrayList`

### Kaynak Kod

Kaynak kod `Main.kt` dosyasında bulunmaktadır.