# Increment and Decrement (Artırma ve Azaltma Operatörleri)

Artırma ve azaltma operatörleri, sayısal bir değişkenin değerini bir artırmak veya bir azaltmak için kullanılır.

Kotlin'de bu işlemler için iki operatör bulunur:

| Operatör | Adı | Açıklama |
|---|---|---|
| `++` | Increment (Artırma) | Değişkenin değerini 1 artırır. |
| `--` | Decrement (Azaltma) | Değişkenin değerini 1 azaltır. |

## Increment (++)

Bir değişkenin değerini 1 artırmak için kullanılır.

```kotlin
var number = 5

number++
println(number) // 6
```

`number++` ifadesi, `number = number + 1` işlemiyle aynı sonucu verir.

## Decrement (--)

Bir değişkenin değerini 1 azaltmak için kullanılır.

```kotlin
var number = 5

number--
println(number) // 4
```

`number--` ifadesi, `number = number - 1` işlemiyle aynı sonucu verir.

## Prefix ve Postfix Kullanımı

Artırma ve azaltma operatörleri değişkenin önünde veya arkasında kullanılabilir. Bu kullanım biçimleri **prefix** ve **postfix** olarak adlandırılır.

- **Prefix:** Operatör değişkenin önünde kullanılır (`++number`, `--number`).
- **Postfix:** Operatör değişkenin arkasında kullanılır (`number++`, `number--`).

Aralarındaki fark, operatörün bulunduğu ifadenin hangi değeri ürettiğidir.

### Postfix (Sonradan Artırma / Azaltma)

Önce değişkenin mevcut değeri kullanılır, ardından değişkenin değeri değiştirilir.

```kotlin
var number = 5

var result = number++
println(result) // 5
println(number) // 6
```

### Prefix (Önceden Artırma / Azaltma)

Önce değişkenin değeri değiştirilir, ardından yeni değer kullanılır.

```kotlin
var number = 5

var result = ++number
println(result) // 6
println(number) // 6
```

Aynı davranış azaltma operatöründe de geçerlidir:

```kotlin
var number = 5

var result = --number
println(result) // 4
println(number) // 4
```

## Gerçek Hayatta Kullanım: Sayaç

Artırma ve azaltma operatörleri, bir uygulamada gerçekleşen işlemlerin sayısını takip etmek için kullanılabilir.

Örneğin bir dosya yükleme uygulamasında kullanıcının yüklediği dosya sayısını takip ettiğimizi düşünelim. Her yeni dosya yüklendiğinde sayaç bir artar. Kullanıcı bir dosyayı kaldırdığında ise sayaç bir azalır.

```kotlin
var uploadedFileCount = 0

// İlk dosya yüklendi
uploadedFileCount++
println(uploadedFileCount) // 1

// İkinci dosya yüklendi
uploadedFileCount++
println(uploadedFileCount) // 2

// Üçüncü dosya yüklendi
uploadedFileCount++
println(uploadedFileCount) // 3

// Bir dosya kaldırıldı
uploadedFileCount--
println(uploadedFileCount) // 2
```

Bu örnekte:

- Sayaç başlangıçta `0` değerindedir.
- Her dosya yüklendiğinde `uploadedFileCount++` ile bir artırılır.
- Bir dosya kaldırıldığında `uploadedFileCount--` ile bir azaltılır.
- Son durumda yüklenen dosya sayısı `2` olur.

## Diğer Kullanım Alanları

- **Stok yönetimi:** Bir ürün satıldığında stok miktarını azaltma.
- **Alışveriş sepeti:** Kullanıcı sepete ürün eklediğinde ürün miktarını artırma (`++`), ürün çıkardığında azaltma (`--`).
- **Oyun geliştirme:** Oyuncunun puanını veya can sayısını artırma ve azaltma.
- **Döngüler:** Tekrarlanan işlemlerde sayaç değişkenlerini güncelleme.

> **Not:** `++` ve `--` operatörleri yalnızca `var` ile tanımlanmış, değiştirilebilir değişkenlerde kullanılabilir. `val` ile tanımlanan değişkenlerin değeri yeniden atanamayacağı için bu operatörler kullanılamaz.