# Jump Expressions (Atlama İfadeleri)

Döngülerle çalışırken bazı durumlarda döngünün tamamen sonlandırılmasına veya mevcut adımın atlanarak bir sonraki adıma geçilmesine ihtiyaç duyabiliriz. Kotlin'de bu işlemler için `break` ve `continue` ifadeleri kullanılır.

## Continue

`continue`, döngünün mevcut adımını sonlandırarak bir sonraki adıma geçilmesini sağlar. `continue` ifadesinden sonraki kodlar o iterasyon için çalıştırılmaz.

```kotlin
for (i in 1..10) {
    if (i == 5) {
        continue
    }

    println(i)
}
```

Bu örnekte `i` değeri 5 olduğunda `continue` çalışır. Böylece `println(i)` çalıştırılmadan döngünün bir sonraki adımına geçilir. Çıktıda 5 değeri yer almaz.

## Break

`break`, içinde bulunduğu döngüyü sonlandırır ve döngünün dışına çıkılmasını sağlar.

```kotlin
for (i in 1..10) {
    if (i == 5) {
        break
    }

    println(i)
}
```

Bu örnekte `i` değeri 5 olduğunda döngü sonlandırılır. Dolayısıyla 5 ve sonraki sayılar ekrana yazdırılmaz.

## Labels (Etiketler)

Kotlin'de **label (etiket)**, bir ifadeye veya döngüye isim vermek için kullanılan bir yapıdır. Etiketler, özellikle iç içe döngülerde hangi döngünün hedefleneceğini belirtmemizi sağlar.

Bir etiketi tanımlamak için isimden sonra `@` işareti kullanılır:

```kotlin
outer@ for (i in 1..10) {
    inner@ for (j in 1..10) {
        println("$i, $j")
    }
}
```

Bu örnekte `outer` ve `inner` iki farklı döngüye verilmiş etiketlerdir.

### Labeled Break (Etiketli Break)

İç içe döngülerde etiketsiz `break`, yalnızca içinde bulunduğu en içteki döngüyü sonlandırır. Dış döngüden çıkmak istediğimizde `break@labelName` sözdizimini kullanırız.

```kotlin
var target = 4

outer@ for (i in 1..10) {
    inner@ for (j in 1..10) {
        if (j == target) {
            break@outer
        }
    }
}
```

Bu örnekte `break@outer`, `outer` etiketiyle işaretlenmiş dış döngüyü sonlandırır. Böylece iç içe iki döngüden de çıkılmış olur.

### Labeled Continue (Etiketli Continue)

Etiketli `continue`, belirtilen etikete sahip döngünün bir sonraki adımına geçilmesini sağlar. Özellikle iç içe döngülerde, yalnızca en içteki döngüyü değil, dış döngüyü de hedefleyebiliriz.

```kotlin
outer@ for (i in 1..3) {
    inner@ for (j in 1..3) {
        if (j == 2) {
            continue@outer
        }

        println("i: $i, j: $j")
    }
}
```

Bu örnekte `j` değeri 2 olduğunda `continue@outer` çalışır. Böylece iç döngünün kalan kısmı atlanır ve dış döngünün bir sonraki adımına geçilir.

**Önemli:** Etiketsiz `continue` yalnızca içinde bulunduğu en içteki döngünün sonraki adımına geçerken, `continue@outer` gibi etiketli kullanımlar belirtilen döngüyü hedefler.

## Gerçek Hayatta Kullanım Alanları

- **Continue:** Bir listedeki belirli koşulları sağlayan elemanları atlayarak diğer elemanları işlemeye devam etmek.
- **Break:** Aranan bir değere ulaşıldığında aramayı sonlandırmak.
- **Labeled Break:** İç içe döngülerde belirli bir koşul gerçekleştiğinde doğrudan dış döngüden çıkmak.
- **Labeled Continue:** İç içe döngülerde belirli bir koşul gerçekleştiğinde dış döngünün bir sonraki adımına geçmek.

`break` ve `continue`, döngülerin çalışma akışını kontrol etmemizi sağlayan Jump Expressions (Atlama İfadeleri) olarak adlandırılır.