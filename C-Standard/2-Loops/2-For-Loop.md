# For Loop (For Döngüsü)

Kotlin'de `for` döngüsü, belirli bir aralıkta bulunan değerler üzerinde tekrar eden işlemler gerçekleştirmek için kullanılır.

`for` döngüsü iki farklı amaçla kullanılabilir:

- Belirli bir sayı aralığında tekrar eden işlemler gerçekleştirmek.
- Liste ve diziler gibi koleksiyonların elemanları üzerinde işlem yapmak.

Bu bölümde öncelikle sayı aralıklarıyla `for` döngüsünün kullanımını inceleyeceğiz. Liste ve dizilerle kullanımını ilgili veri yapılarını öğrendikten sonra ele alacağız.

## For Yapısı

```kotlin
for (variable in range) {
    // Tekrar edilecek kodlar
}
```

Burada:

- `variable`: Her tekrarda aralıktaki değerlerden birini alır.
- `range`: Döngünün üzerinde işlem yapacağı değer aralığını belirtir.

Örneğin:

```kotlin
for (i in 1..5) {
    println(i)
}
```

Çıktı:

```text
1
2
3
4
5
```

Bu örnekte `1..5` ifadesi 1'den 5'e kadar olan sayıları kapsar. Döngü her tekrarında `i` değişkenine sıradaki değeri atar ve kod bloğunu çalıştırır.

## For Döngüsünde Veri Tipi Belirtme

`for` döngüsünde kullanılan değişkenin veri tipi Kotlin tarafından otomatik olarak belirlenebilir. İstenirse veri tipi açıkça da belirtilebilir.

```kotlin
for (i: Int in 1..3) {
    println(i)
}
```

Bu örnekte `i` değişkeninin veri tipi açıkça `Int` olarak belirtilmiştir.

Veri tipi belirtilmeden yazıldığında da aynı şekilde çalışır:

```kotlin
for (i in 1..3) {
    println(i)
}
```

## Artan Sayı Aralıkları

`..` operatörü ile oluşturulan aralık, başlangıç ve bitiş değerlerini kapsar.

```kotlin
for (i in 1..10) {
    println(i)
}
```

Bu örnekte döngü 1'den başlayarak 10'a kadar ilerler.

## Azalan Sayı Aralıkları

Azalan bir sayı aralığı oluşturmak için `downTo` kullanılır.

```kotlin
for (i in 5 downTo 1) {
    println(i)
}
```

Çıktı:

```text
5
4
3
2
1
```

Bu örnekte döngü 5'ten başlayarak 1'e doğru ilerler.

## Belirli Aralıklarla İlerleme

Döngünün her tekrarda birden fazla sayı ilerlemesini istiyorsak `step` kullanabiliriz.

```kotlin
for (i in 1..10 step 2) {
    println(i)
}
```

Çıktı:

```text
1
3
5
7
9
```

Bu örnekte döngü her tekrarda 2 artırılarak ilerler.

Azalan aralıklarda da `step` kullanılabilir:

```kotlin
for (i in 10 downTo 1 step 2) {
    println(i)
}
```

Çıktı:

```text
10
8
6
4
2
```

## Gerçek Hayatta Kullanım Alanları

- **Sayaç işlemleri:** Belirli sayıda tekrar gerçekleştirme.
- **Raporlama:** Belirli bir sayı aralığındaki kayıtlar için işlem yapma.
- **Zaman işlemleri:** Belirli zaman aralıklarını temsil eden değerler üzerinde işlem gerçekleştirme.
- **Oyun geliştirme:** Belirli sayıda oyun turu veya seviye oluşturma.
- **Matematiksel işlemler:** Sayı aralıkları üzerinde hesaplama yapma.

**Not:** `for` döngüsü listeler ve diziler gibi koleksiyonlar üzerinde yineleme yapmak için de kullanılabilir. Bu kullanım, ilgili veri yapılarını öğrendikten sonra ayrıca ele alınacaktır.