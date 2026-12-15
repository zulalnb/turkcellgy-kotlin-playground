# While Loop (While Döngüsü)

`while` döngüsü, belirtilen koşul doğru (`true`) olduğu sürece kod bloğunun tekrar tekrar çalışmasını sağlar.

Döngü her tekrardan önce koşulu kontrol eder. Koşul yanlış (`false`) olduğunda döngü sona erer.

## While Yapısı

```kotlin
while (condition) {
    // Koşul doğru olduğu sürece çalıştırılacak kodlar
}
```

`while` döngüsünde önce koşul kontrol edilir. Koşul doğruysa döngü bloğundaki kodlar çalıştırılır. Ardından koşul yeniden değerlendirilir.

Örneğin:

```kotlin
var counter = 1

while (counter <= 5) {
    println(counter)
    counter++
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

Bu örnekte `counter` değişkeni başlangıçta `1` değerine sahiptir. Döngü her çalıştığında değişkenin değeri ekrana yazdırılır ve bir artırılır.

`counter` değeri `5` olduğunda da döngü çalışır. Değer `6` olduğunda koşul artık sağlanmadığı için döngü sona erer.

## Koşulun Başlangıçta Sağlanmaması

`while` döngüsünde koşul ilk kontrolde yanlışsa döngü bloğu hiç çalıştırılmaz.

```kotlin
var counter = 20

while (counter < 10) {
    println(counter)
    counter++
}
```

Bu örnekte `counter` değeri başlangıçta `20` olduğu için `counter < 10` koşulu sağlanmaz. Dolayısıyla döngü bloğu hiç çalıştırılmaz.

## Do-While Yapısı

`do-while` döngüsü de koşula bağlı olarak kod bloklarının tekrarlanmasını sağlar. Ancak `while` döngüsünden farklı olarak koşul, kod bloğu çalıştırıldıktan sonra kontrol edilir.

```kotlin
do {
    // En az bir kez çalıştırılacak kodlar
} while (condition)
```

Bu nedenle `do-while` döngüsü, koşul başlangıçta yanlış olsa bile kod bloğunu en az bir kez çalıştırır.

Örneğin:

```kotlin
var counter = 20

do {
    println(counter)
    counter++
} while (counter < 10)
```

Çıktı:

```text
20
```

Bu örnekte `counter` değeri `20` olduğu için koşul sağlanmaz. Ancak koşul kontrol edilmeden önce döngü bloğu bir kez çalıştırılır ve `20` ekrana yazdırılır.

## While ve Do-While Arasındaki Fark

Her iki döngü de koşul doğru olduğu sürece tekrar çalışır. Aralarındaki temel fark, koşulun ne zaman kontrol edildiğidir.

| While | Do-While |
|---|---|
| Önce koşul kontrol edilir. | Önce kod bloğu çalıştırılır. |
| Koşul başlangıçta yanlışsa hiç çalışmaz. | Koşul yanlış olsa bile en az bir kez çalışır. |
| Koşul döngü bloğundan önce değerlendirilir. | Koşul döngü bloğundan sonra değerlendirilir. |

## Sonsuz Döngü (Infinite Loop)

Bir döngünün koşulu hiçbir zaman yanlış olmazsa döngü sürekli çalışmaya devam eder. Bu duruma **sonsuz döngü (infinite loop)** denir.

Örneğin:

```kotlin
var counter = 1

while (counter > 0) {
    println(counter)
}
```

Bu örnekte `counter` değişkeninin değeri hiç değiştirilmediği için koşul sürekli doğru kalır ve döngü sona ermez.

Sonsuz döngüler istenmeyen durumlarda uygulamanın işlemci kullanımını artırabilir, pil tüketimine neden olabilir ve uygulamanın yanıt vermemesine yol açabilir. Bazı durumlarda işletim sistemi uygulamayı sonlandırabilir.

Bu nedenle döngülerde koşulun hangi durumda yanlış olacağını ve döngünün nasıl sonlanacağını doğru şekilde planlamak gerekir.

## Gerçek Hayatta Kullanım Alanları

- **Sayaç işlemleri:** Belirli bir sayıya ulaşana kadar işlem gerçekleştirme.
- **Kullanıcı girdileri:** Kullanıcıdan geçerli bir girdi alınana kadar tekrar isteme.
- **Veri işleme:** Belirli bir koşul sağlandığı sürece verileri işlemeye devam etme.
- **Bağlantı kontrolü:** Bir bağlantının kurulmasını belirli koşullar altında tekrar deneme.
- **Oyun geliştirme:** Oyun devam ettiği sürece belirli işlemleri tekrarlama.