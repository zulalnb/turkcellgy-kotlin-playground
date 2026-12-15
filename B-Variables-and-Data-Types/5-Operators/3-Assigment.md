# Assignment Operators (Atama Operatörleri)

Atama operatörleri, değişkenlere değer atamak veya mevcut değerlerini güncellemek için kullanılır.

Kotlin'de temel atama operatörü `=` işaretidir. Bunun yanında aritmetik işlemlerle birlikte kullanılan bileşik atama operatörleri de bulunur.

## Atama Operatörleri

| Operatör | Örnek | Eşdeğeri |
|---|---|---|
| `=` | `a = 10` | Değişkene 10 değerini atar. |
| `+=` | `a += 5` | `a = a + 5` |
| `-=` | `a -= 5` | `a = a - 5` |
| `*=` | `a *= 5` | `a = a * 5` |
| `/=` | `a /= 5` | `a = a / 5` |
| `%=` | `a %= 5` | `a = a % 5` |

## Temel Atama (=)

Bir değişkene değer atamak için kullanılır.

```kotlin
var number = 10

number = 20

println(number) // 20
```

Bu örnekte değişkenin ilk değeri `10` iken daha sonra `20` olarak güncellenmiştir.

## Bileşik Atama Operatörleri

Bileşik atama operatörleri, bir değişkenin mevcut değeri üzerinde işlem yaparak yeni değeri aynı değişkene atamayı sağlar.

### Toplayarak Atama (+=)

Değişkenin mevcut değerine başka bir değer ekler.

```kotlin
var number = 10

number += 5

println(number) // 15
```

`number += 5` ifadesi, `number = number + 5` işlemiyle aynı sonucu verir.

### Çıkararak Atama (-=)

Değişkenin mevcut değerinden başka bir değer çıkarır.

```kotlin
var number = 10

number -= 3

println(number) // 7
```

### Çarparak Atama (*=)

Değişkenin mevcut değerini başka bir değerle çarpar.

```kotlin
var number = 10

number *= 2

println(number) // 20
```

### Bölerek Atama (/=)

Değişkenin mevcut değerini başka bir değere böler.

```kotlin
var number = 10

number /= 2

println(number) // 5
```

### Mod Alarak Atama (%=)

Bölme işleminden kalan değeri değişkene atar.

```kotlin
var number = 10

number %= 3

println(number) // 1
```

## Gerçek Hayatta Kullanım Alanları

- **Bakiye yönetimi:** Hesaba para eklendiğinde bakiyeyi `+=` ile artırma, para harcandığında `-=` ile azaltma.
- **Alışveriş sepeti:** Sepet toplamına ürün fiyatını ekleme veya toplamdan bir tutarı çıkarma.
- **Stok yönetimi:** Stok miktarını toplu olarak artırma veya azaltma.
- **Oyun geliştirme:** Oyuncunun puanını veya kaynak miktarını güncelleme.

> **Not:** Atama operatörleriyle değişkenin değeri güncellendiği için `var` ile tanımlanmış değişkenler kullanılmalıdır. `val` ile tanımlanan değişkenlere yeniden değer atanamaz.