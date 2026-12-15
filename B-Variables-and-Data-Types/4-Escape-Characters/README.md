# Escape Characters (Kaçış Karakterleri)

Kotlin'de String ifadeleri içerisinde normal şekilde yazılması mümkün olmayan veya özel anlam taşıyan karakterleri kullanmak için kaçış karakterlerinden (Escape Characters) yararlanılır.

Kaçış karakterleri ters slash (`\`) işaretiyle başlar.

## Temel Kaçış Karakterleri

| Kaçış Karakteri | Açıklama |
|---|---|
| `\t` | Tab boşluğu ekler. |
| `\n` | Yeni bir satıra geçer. |
| `\r` | Satır başına döner. |
| `\'` | Tek tırnak karakterini ekler. |
| `\"` | Çift tırnak karakterini ekler. |
| `\\` | Ters slash karakterini ekler. |
| `\$` | Dolar işaretini metin içerisinde gösterir. |
| `\b` | Backspace karakterini temsil eder. |

## Kullanım Örnekleri

### Tab Boşluğu (`\t`)

Metin içerisinde tab boşluğu oluşturmak için kullanılır.

```kotlin
val text = "Name:\tJohn"
println(text)
```

Çıktı:

```text
Name:   John
```

### Yeni Satır (`\n`)

Metni bir alt satırdan devam ettirmek için kullanılır.

```kotlin
val text = "Hello\nWorld"
println(text)
```

Çıktı:

```text
Hello
World
```

### Tırnak İşaretleri (`\'` ve `\"`)

String ifadeleri çift tırnakla tanımlandığı için metin içerisinde çift tırnak karakterini göstermek istediğimizde `\"` kullanabiliriz. Tek tırnak için de `\'` kullanılabilir.

```kotlin
val firstName = "\'John\'"
val message = "He said: \"Hello!\""

println(firstName)
println(message)
```

Çıktı:

```text
'John'
He said: "Hello!"
```

### Ters Slash (`\\`)

String içerisinde ters slash karakterini doğrudan kullanmak istediğimizde `\\` yazmamız gerekir.

```kotlin
val path = "C:\\Users\\John\\Documents"
println(path)
```

Çıktı:

```text
C:\Users\John\Documents
```

### Dolar İşareti (`\$`)

Kotlin'de `$` işareti String interpolation için kullanılır. Dolar işaretini özel anlamı olmadan metin içerisinde göstermek istediğimizde `\$` kullanırız.

```kotlin
val price = "Price: \$50"
println(price)
```

Çıktı:

```text
Price: $50
```

## Gerçek Hayatta Kullanım Alanları

- **Metin biçimlendirme:** Tab ve yeni satır karakterleriyle düzenli çıktılar oluşturmak.
- **Dosya yolları:** Dosya yollarındaki ters slash karakterlerini göstermek.
- **Mesaj içerikleri:** Metin içerisinde tırnak işaretleri kullanmak.
- **Para birimleri:** Dolar gibi özel karakterleri metin içerisinde göstermek.