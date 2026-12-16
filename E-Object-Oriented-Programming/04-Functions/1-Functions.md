# Functions (Fonksiyonlar)

Fonksiyonlar, belirli bir görevi yerine getirmek için yazılmış, ihtiyaç duyulduğunda çağrılarak çalıştırılabilen kod bloklarıdır.

Nesne tabanlı programlamanın önemli özelliklerinden biri modüler bir yapıya sahip olmasıdır. Fonksiyonlar, programı daha küçük ve yönetilebilir parçalara ayırmamızı sağlayarak bu modüler yapıyı destekler.

Bir programdaki bütün işlemleri tek bir yerde yazmak yerine, her görevi ayrı fonksiyonlar halinde tanımlayabiliriz. Böylece aynı işlemi tekrar tekrar yazmak yerine ilgili fonksiyonu çağırmamız yeterli olur.

## Fonksiyonların Tanımlanması

Kotlin'de fonksiyon tanımlamak için `fun` anahtar kelimesi kullanılır.

**Syntax:**

```kotlin
fun functionName() {
    // Fonksiyonun gerçekleştireceği işlemler
}
```

- `fun`: Fonksiyon tanımlamak için kullanılan anahtar kelimedir.
- `functionName`: Fonksiyonun ismidir.
- `()`: Fonksiyonun parametrelerini belirtmek için kullanılır. Parametre almayacak fonksiyonlarda parantezler boş bırakılır.
- `{ }`: Fonksiyonun gövdesini oluşturur. Gerçekleştirilecek işlemler bu alana yazılır.

Fonksiyon isimlendirme kuralları değişken isimlendirme kurallarıyla benzerdir. Genellikle `camelCase` kullanılır ve fonksiyonun gerçekleştirdiği işi açıklayan isimler tercih edilir.

**Örnek:**

```kotlin
fun displayMessage() {
    println("Hoş geldiniz!")
}
```

## Fonksiyonların Çağrılması

Bir fonksiyon tanımlandığında içerisindeki kodlar hemen çalıştırılmaz. Fonksiyonun çalışması için çağrılması gerekir.

**Syntax:**

```kotlin
functionName()
```

**Örnek:**

```kotlin
fun displayMessage() {
    println("Hoş geldiniz!")
}

displayMessage()
```

**Çıktı:**

```text
Hoş geldiniz!
```

Fonksiyonu birden fazla kez çağırabiliriz. Her çağrıldığında fonksiyon gövdesindeki işlemler yeniden gerçekleştirilir.

```kotlin
fun showNotification() {
    println("Yeni bir bildiriminiz var.")
}

showNotification()
showNotification()
showNotification()
```

**Çıktı:**

```text
Yeni bir bildiriminiz var.
Yeni bir bildiriminiz var.
Yeni bir bildiriminiz var.
```

## Fonksiyonların Sınıflar İçerisinde Tanımlanması

Kotlin'de fonksiyonlar dosya seviyesinde bağımsız olarak tanımlanabildiği gibi sınıfların içerisinde de tanımlanabilir.

Bir sınıfın içerisinde tanımlanan fonksiyonlar, o sınıfa ait nesnelerin davranışlarını temsil edebilir. Bu tür fonksiyonlara üye fonksiyonlar (*member functions*) denir.

**Örnek:**

```kotlin
class BankAccount {
    fun showBalance() {
        println("Hesap bakiyesi görüntülendi.")
    }
}

val account = BankAccount()
account.showBalance()
```

Burada `showBalance()` fonksiyonu `BankAccount` sınıfına aittir ve sınıftan oluşturulan nesne üzerinden çağrılır.

## Gerçek Hayatta Kullanım Alanları

Fonksiyonlar, uygulamalardaki tekrarlanan veya belirli bir sorumluluğu yerine getiren işlemleri ayrı parçalara ayırmak için kullanılır.

- **E-ticaret:** Ürün detaylarını görüntüleme, sepete ürün ekleme ve sipariş oluşturma.
- **Bankacılık:** Bakiye görüntüleme, para yatırma ve para çekme.
- **Sosyal medya:** Gönderi paylaşma, yorum ekleme ve bildirim gösterme.
- **Oyun geliştirme:** Karakteri hareket ettirme, puan hesaplama ve oyunu başlatma.

Fonksiyonlar sayesinde kod tekrarını azaltabilir, kodun okunabilirliğini artırabilir ve uygulamanın farklı bölümlerini daha kolay yönetebiliriz.