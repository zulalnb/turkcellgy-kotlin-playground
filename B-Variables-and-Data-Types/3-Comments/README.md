# Comments (Yorum Satırları)

Kotlin'de yorum satırları, kod içerisine açıklama eklemek veya belirli kod parçalarını geçici olarak devre dışı bırakmak için kullanılır.

Yorum olarak işaretlenen ifadeler derleyici tarafından kod olarak değerlendirilmez ve programın çalışmasını etkilemez.

Kotlin'de iki farklı yorum biçimi bulunur:

- Tek satırlı yorumlar (Single-line Comments)
- Çok satırlı yorumlar (Multi-line Comments)

## Tek Satırlı Yorumlar (Single-line Comments)

Tek satırlı yorum oluşturmak için iki adet slash (`//`) kullanılır. Bu işaretlerden sonra yazılan ifade, satır sonuna kadar yorum olarak değerlendirilir.

```kotlin
fun main() {
    // Kullanıcının adını saklar
    var firstName = "John"

    println(firstName)
}
```

Tek satırlı yorumlar, kodun belirli bölümlerini açıklamak veya geçici olarak devre dışı bırakmak için de kullanılabilir.

Birden fazla satırı yorum haline getirmek istediğimizde her satırın başına ayrı ayrı `//` ekleyebiliriz.

```kotlin
fun main() {
    var firstName = "John"

    // println(firstName)
    // println("Hello World")
    // println("Welcome to Kotlin")
}
```

## Çok Satırlı Yorumlar (Multi-line Comments)

Birden fazla satırdan oluşan yorumlar için `/*` ve `*/` işaretleri kullanılır.

Bu iki işaret arasında kalan ifadeler, kaç satırdan oluştuğuna bakılmaksızın yorum olarak değerlendirilir.

```kotlin
fun main() {
    /*
       Bu bir çok satırlı yorum örneğidir.
       Birden fazla satır boyunca
       açıklama yazabiliriz.
    */

    println("Hello World")
}
```

Çok satırlı yorumlar tek satırda da kullanılabilir:

```kotlin
/* Bu da geçerli bir yorum satırıdır. */
```

## İç İçe Yorumlar (Nested Comments)

Kotlin, çok satırlı yorumların başka çok satırlı yorumlar içerisinde kullanılmasını destekler.

```kotlin
/*
    Ana yorum satırı

    /*
       İç içe yorum satırı
    */
*/
```

## Kullanım Notları

Her iki yorum biçimi de açıklama eklemek veya kod parçalarını geçici olarak devre dışı bırakmak için kullanılabilir.

- `//` genellikle tek satırlık açıklamalarda tercih edilir.
- Birden fazla satırı `//` ile yorumlamak için her satırın başına ayrı ayrı işaret eklenir.
- `/* */` birden fazla satırdan oluşan açıklamaları veya kod bloklarını tek seferde yorumlamak için kullanılabilir.
- Yorum biçimi seçimi geliştiricinin tercihine ve kodun okunabilirliğine bağlıdır.