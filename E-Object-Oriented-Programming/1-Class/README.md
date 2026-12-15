# Class (Sınıf)

Nesne tabanlı programlamada nesneler oluşturabilmek için öncelikle bu nesnelerin sınıflarını tanımlamamız gerekir.

**Sınıflar (class)**, nesnelerin standartlarını, özelliklerini ve kabiliyetlerini belirlediğimiz yapılardır. Bir sınıfı, o sınıftan üretilecek nesnelerin nasıl olması gerektiğini tanımlayan bir şablon olarak düşünebiliriz.

Örneğin bardak üreten bir fabrikayı ele alalım. Seri üretime geçilmeden önce üretilecek bardakların malzemesi, deseni, boyutu ve diğer özellikleri belirlenir. Daha sonra bu standartlara uygun bardaklar üretilir.

Yazılımda da benzer bir yaklaşım kullanırız. Öncelikle `class` ile nesnelerin standartlarını tanımlarız. Ardından bu sınıfı kullanarak aynı standartlara sahip birden fazla nesne oluşturabiliriz.

## Sınıf Tanımlama

Kotlin'de sınıf tanımlamak için `class` anahtar kelimesini kullanırız. Anahtar kelimenin ardından sınıfın adını yazarız.

### Syntax

```kotlin
class ClassName {
    // Sınıfın içeriği
}
```

Sınıfın gövdesini süslü parantezler (`{ }`) arasında tanımlarız. Sınıfın özellikleri ve fonksiyonları bu parantezlerin içerisine yazılır.

**Sınıf İsimlendirme Kuralları**

Sınıf adları anlamlı olmalı ve temsil ettikleri yapıyı açıklamalıdır. **PascalCase**, Kotlin'de sınıf ve nesne türü bildiren isimler için yaygın olarak kullanılan isimlendirme biçimidir.

Örneğin:

```kotlin
class UserAccount {
}

class BankAccount {
}

class ProductCategory {
}
```

Henüz sınıfın içerisine herhangi bir özellik veya fonksiyon eklemeden de boş bir sınıf tanımlayabiliriz.

```kotlin
class Chair {
}
```

## Nesne Oluşturma (Instance)

Bir sınıf tanımladıktan sonra bu sınıfı kullanarak nesneler oluşturabiliriz. Oluşturulan her nesne, sınıfın bir örneğidir (instance).

Kotlin'de nesne oluşturmak için sınıf adının ardından parantez açıp kapatırız.

```kotlin
class Chair {
}

val officeChair = Chair()
val gamingChair = Chair()
val diningChair = Chair()
```

Yukarıdaki örnekte `Chair` sınıfından üç farklı nesne oluşturduk. Her biri aynı sınıftan üretilmiş olsa da birbirinden bağımsız nesnelerdir.

Bir sınıftan yalnızca bir nesne oluşturmak zorunda değiliz. İhtiyacımız doğrultusunda aynı sınıftan birden fazla instance oluşturabiliriz.

## Gerçek Hayatta Kullanım Alanları

Sınıflar, yazılım geliştirirken gerçek hayattaki varlıkları ve kavramları modellemek için kullanılır. Böylece uygulama içerisinde birbirinden farklı nesneleri ortak bir şablon üzerinden oluşturabiliriz.

Örneğin:

- **E-ticaret uygulamaları:** `Product` sınıfı ile ürünleri modelleyebiliriz. Bu sınıftan farklı ürünler için ayrı nesneler oluşturabiliriz.
- **Kullanıcı yönetimi:** `User` sınıfı ile uygulamaya kayıt olan kullanıcıları temsil edebiliriz. Her kullanıcı ayrı bir nesne olabilir.
- **Bankacılık uygulamaları:** `BankAccount` sınıfı ile banka hesaplarını modelleyebiliriz. Farklı müşterilerin hesapları bu sınıftan oluşturulabilir.
- **Oyun geliştirme:** `Character` sınıfı ile oyun karakterlerini modelleyebiliriz. Aynı sınıftan farklı karakter nesneleri oluşturabiliriz.
- **Rezervasyon sistemleri:** `Reservation` sınıfı ile otel, uçak veya restoran rezervasyonlarını temsil edebiliriz.

Bu örneklerde ortak nokta, aynı türden varlıkların bir sınıf üzerinden modellenmesi ve ihtiyaç duyulduğunda bu sınıftan birden fazla nesne oluşturulabilmesidir.

## Java ve Kotlin'de Sınıf Tanımlama

Java'da `public` olarak tanımlanan bir sınıfın adı, bulunduğu dosyanın adıyla aynı olmak zorundadır. Kotlin'de ise böyle bir zorunluluk bulunmaz.

Kotlin'de aynı dosya içerisinde birden fazla sınıf tanımlayabiliriz. Sınıf adının dosya adıyla aynı olması gerekmez.

Bu sayede sınıfları dosyalara yerleştirirken daha esnek bir yapıya sahip oluruz.

## Genel Değerlendirme

Sınıflar, nesne tabanlı programlamanın temel yapı taşlarından biridir. Nesneleri doğrudan tanımlamak yerine önce bir sınıf oluşturur, ardından bu sınıftan nesneler üretiriz.

İlerleyen konularda sınıfların içerisine özellikler ve fonksiyonlar ekleyerek nesnelerin nasıl yapılandırıldığını ve davranışlarının nasıl belirlendiğini öğreneceğiz.