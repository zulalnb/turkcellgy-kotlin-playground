# Numeric Types (Sayısal Veri Tipleri)

Kotlin'deki sayısal veri tiplerini iki temel kategoride inceleyebiliriz:

- **Tam sayı tipleri (Integer Types)**
- **Ondalıklı sayı tipleri (Floating-Point Types)**

## Tam Sayı Tipleri (Integer Types)

Tam sayıları saklamak için Kotlin'de `Byte`, `Short`, `Int` ve `Long` veri tipleri kullanılır. Bu tipler bellekte kapladıkları alan ve temsil edebildikleri değer aralıkları bakımından birbirinden farklıdır.

| Veri Tipi | Bellek | Minimum Değer | Maksimum Değer |
|---|---:|---:|---:|
| `Byte` | 8 bit | -128 | 127 |
| `Short` | 16 bit | -32.768 | 32.767 |
| `Int` | 32 bit | -2.147.483.648 | 2.147.483.647 |
| `Long` | 64 bit | -9.223.372.036.854.775.808 | 9.223.372.036.854.775.807 |

### Hangi Tip Ne Zaman Kullanılır?

- **Byte:** Çok küçük tam sayı aralıklarının yeterli olduğu durumlarda veya dosya ve ağ işlemlerinde tek baytlık verilerle çalışırken kullanılabilir.
- **Short:** `Byte` aralığından daha büyük ancak `Int` aralığından küçük değerler için kullanılabilir. Günlük uygulama geliştirmede kullanımına daha az rastlanır.
- **Int:** Genel amaçlı tam sayı işlemlerinde varsayılan tercihtir. Sayaçlar, yaş, adet ve indeks gibi değerlerde kullanılabilir.
- **Long:** `Int` sınırlarını aşabilecek büyük sayılar için tercih edilir. Zaman damgaları, büyük sayaçlar ve yüksek aralıklı sayısal değerler buna örnektir.

Kotlin'de tam sayıların varsayılan tipi `Int`'tir. Bir sayıyı `Long` olarak tanımlamak istediğimizde sonuna `L` ekleriz.

```kotlin
var number = 100       // Int
var largeNumber = 100L // Long
```

`L` son eki, sayısal değerin `Long` tipinde değerlendirilmesini sağlar.

## Ondalıklı Sayı Tipleri (Floating-Point Types)

Ondalıklı sayıları saklamak için `Float` ve `Double` veri tipleri kullanılır.

| Veri Tipi | Bellek | Yaklaşık Hassasiyet | Yaklaşık Maksimum Mutlak Değer |
|---|---:|---:|---:|
| `Float` | 32 bit | 6-7 basamak | 3.4 × 10³⁸ |
| `Double` | 64 bit | 15-16 basamak | 1.8 × 10³⁰⁸ |

Bu tipler negatif ve pozitif değerleri temsil edebilir. Ayrıca sıfır dışında çok küçük, sıfıra yakın değerleri de saklayabilirler.

Kotlin'de ondalıklı sayıların varsayılan tipi `Double`'dır. Bir sayıyı `Float` olarak tanımlamak için sonuna `f` veya `F` eklenmelidir.

```kotlin
var decimal = 45.6       // Double
var floatNumber = 45.6f  // Float
```

Ondalıklı sayılar yazılırken virgül yerine nokta (`.`) kullanılır.

### Float ve Double Arasındaki Fark

`Double`, `Float`'a göre daha fazla bellek kullanır ancak daha yüksek hassasiyet ve daha geniş değer aralığı sunar.

- **Float:** Daha düşük hassasiyetin yeterli olduğu, bellek kullanımının önemli olduğu veya bir API'nin özellikle `Float` beklediği durumlarda tercih edilebilir. Örneğin bazı grafik ve oyun geliştirme işlemlerinde kullanılır.
- **Double:** Daha yüksek hassasiyet gerektiren matematiksel ve bilimsel hesaplamalarda tercih edilir. Kotlin'de ondalıklı sayıların varsayılan tipi olduğu için genel kullanımda da yaygın tercihtir.

**Not:** `Float` ve `Double` kayan noktalı sayı tipleridir. Bu nedenle bazı ondalıklı değerleri tam olarak temsil edemezler. Finansal hesaplamalarda kesin ondalık hassasiyet gerektiğinde `BigDecimal` gibi alternatifler değerlendirilmelidir.