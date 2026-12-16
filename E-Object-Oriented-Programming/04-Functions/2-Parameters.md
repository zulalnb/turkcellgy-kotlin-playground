# Parameters (Parametreler)

Fonksiyonlar her zaman aynı işlemi gerçekleştirmek zorunda değildir. Bazı durumlarda fonksiyonun dışarıdan gönderilen değerlere göre işlem yapmasını isteriz.

Bu amaçla fonksiyonlara parametreler tanımlayabiliriz. Parametreler, fonksiyonun çağrılması sırasında kendisine gönderilen değerleri almasını sağlar.

## Parametre Tanımlama

Fonksiyon tanımlanırken parametreler parantez içerisinde belirtilir. Her parametrenin bir ismi ve veri tipi bulunmalıdır.

**Syntax:**

```kotlin
fun functionName(parameterName: DataType) {
    // Parametre kullanılarak gerçekleştirilecek işlemler
}
```

- `parameterName`: Parametrenin ismidir.
- `DataType`: Parametrenin veri tipidir.

**Örnek:**

```kotlin
fun displayUsername(username: String) {
    println("Kullanıcı adı: $username")
}

displayUsername("zeynep")
```

**Çıktı:**

```text
Kullanıcı adı: zeynep
```

Burada `username`, fonksiyonun parametresidir. Fonksiyon çağrılırken gönderdiğimiz `"zeynep"` ise argümandır (*argument*).

Parametre, fonksiyon tanımlanırken belirtilen değişkeni; argüman ise fonksiyon çağrılırken bu değişkene gönderilen değeri ifade eder.

## Birden Fazla Parametre Kullanılması

Bir fonksiyon birden fazla parametre alabilir. Parametreler virgülle ayrılarak tanımlanır.

**Örnek:**

```kotlin
fun calculateTotal(price: Double, quantity: Int) {
    val total = price * quantity
    println("Toplam tutar: $total TL")
}

calculateTotal(149.90, 3)
```

**Çıktı:**

```text
Toplam tutar: 449.7 TL
```

Parametrelerin sırası önemlidir. Gönderilen argümanlar, fonksiyon tanımındaki parametrelerle sırasına ve veri tipine göre eşleştirilir.

## Named Arguments (İsimlendirilmiş Argümanlar)

Fonksiyon çağrılırken argümanları parametre isimleriyle birlikte gönderebiliriz. Bu kullanım, özellikle çok sayıda parametre içeren fonksiyonlarda okunabilirliği artırır.

**Örnek:**

```kotlin
fun createUser(username: String, age: Int) {
    println("Kullanıcı: $username")
    println("Yaş: $age")
}

createUser(age = 28, username = "zeynep")
```

**Çıktı:**

```text
Kullanıcı: zeynep
Yaş: 28
```

İsimlendirilmiş argümanlar sayesinde parametrelerin sırasını değiştirebiliriz.

## Default Arguments (Varsayılan Argümanlar)

Parametrelere varsayılan değerler atayabiliriz. Böylece fonksiyon çağrılırken ilgili argüman gönderilmezse varsayılan değer kullanılır.

**Örnek:**

```kotlin
fun displayMessage(message: String, repeatCount: Int = 1) {
    repeat(repeatCount) {
        println(message)
    }
}

displayMessage("İşlem tamamlandı.")
displayMessage("Yeni mesajınız var.", 3)
```

İlk çağrıda `repeatCount` gönderilmediği için varsayılan değer olan `1` kullanılır. İkinci çağrıda ise `3` değeri gönderildiğinden mesaj üç kez yazdırılır.

## Gerçek Hayatta Kullanım Alanları

Parametreler, fonksiyonların farklı verilerle çalışmasını ve tekrar kullanılabilir olmasını sağlar.

- **E-ticaret:** Ürün fiyatı ve miktarını alarak toplam tutarı hesaplama.
- **Kullanıcı yönetimi:** Kullanıcı adı, e-posta ve yaş bilgileriyle kullanıcı oluşturma.
- **Bankacılık:** Hesap numarası ve tutar bilgileriyle para transferi gerçekleştirme.
- **Oyun geliştirme:** Karakterin konumunu, hareket yönünü veya hasar miktarını belirleme.

Parametreler sayesinde her işlem için ayrı fonksiyonlar yazmak yerine aynı fonksiyonu farklı argümanlarla tekrar kullanabiliriz.