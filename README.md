# Kotlin Playground

Turkcell Geleceği Yazanlar Kotlin eğitimi kapsamında öğrendiğim konuları, aldığım ders notlarını ve Kotlin diline ilişkin örnekleri bir araya getirdiğim çalışma deposu.

Bu depoda eğitim sürecinde edindiğim bilgileri yalnızca ders notları olarak aktarmak yerine, konuları daha anlaşılır hâle getirmek amacıyla içerikleri yeniden düzenledim ve daha anlamlı, gerçek hayat senaryolarıyla ilişkilendirilebilecek kod örnekleri ekledim.

Dokümantasyonun temelini [Turkcell Geleceği Yazanlar - Kotlin Eğitimi](https://gelecegiyazanlar.turkcell.com.tr/egitimler/kotlin) oluşturuyor.

## Eğitim İçeriği

Turkcell Geleceği Yazanlar Kotlin eğitimi üç ana aşamadan oluşuyor:

- **Kotlin 101:** Temel programlama yapıları ve standart programlama yapıları.
- **Kotlin 201:** Listeleme yapıları ve listeleme yapıları üzerinde veri sorgulama işlemleri.
- **Kotlin 301:** Nesne tabanlı programlama yapıları ve bileşenleri.

### Kotlin 101 — Temel ve Standart Programlama Yapıları

Kotlin diline giriş, geliştirme ortamının hazırlanması, değişkenler, veri tipleri, operatörler, koşullu ifadeler ve döngüler gibi temel konuları kapsar.

**Kotlin'e Giriş**
- [Kotlin Language](A-Introduction/1-Kotlin-Language.md)
- [Android Studio](A-Introduction/2-Android-Studio.md)

**Değişkenler ve Veri Tipleri**
- [Değişkenler](B-Variables-and-Data-Types/1-Variables/README.md)
- [Sayısal Tpler](B-Variables-and-Data-Types/2-Data-Types/1-Numeric.md)
- [Metinsel Tipler](B-Variables-and-Data-Types/2-Data-Types/2-String.md)
- [Boolean](B-Variables-and-Data-Types/2-Data-Types/3-Boolean.md)
- [Tip Dönüşümleri](B-Variables-and-Data-Types/2-Data-Types/4-Type-Conversions.md)
- [Pair](B-Variables-and-Data-Types/2-Data-Types/5-Pair.md)
- [Null Safety](B-Variables-and-Data-Types/2-Data-Types/6-Null-Safety.md)

**Yorum Satırları ve Kaçış Karakterleri**
- [Yorum Satırları](B-Variables-and-Data-Types/3-Comments/README.md)
- [Kaçış Karakterleri](B-Variables-and-Data-Types/4-Escape-Characters/README.md)

**Operatörler**
- [Aritmetik Operatörler](B-Variables-and-Data-Types/5-Operators/1-Arithmetic.md)
- [Arttırma ve Azaltma Operatörleri](B-Variables-and-Data-Types/5-Operators/2-Increment-and-Decrement.md)
- [Atama Operatörleri](B-Variables-and-Data-Types/5-Operators/3-Assigment.md)
- [Karşılaştırma Operatörleri](B-Variables-and-Data-Types/5-Operators/4-Comparison.md)
- [Mantıksal Operatörleri](B-Variables-and-Data-Types/5-Operators/5-Logical.md)
- [String Operatörleri](B-Variables-and-Data-Types/5-Operators/6-String.md)

**Standart Programlama Yapıları**
- [If Yapıları](C-Standard/1-Statements/1-If-Statement.md)
- [When Yapıları](C-Standard/1-Statements/2-When-Statement.md)
- [Döngüler](C-Standard/2-Loops/README.md)
  - [While Döngüsü](C-Standard/2-Loops/1-While-Loop.md)
  - [For Döngüsü](C-Standard/2-Loops/2-For-Loop.md)
  - [Atlama İfadeleri](C-Standard/2-Loops/3-Jump-Expressions.md)

### Kotlin 201 — Listeleme Yapıları ve Veri Sorgulama

Bu bölümde Kotlin koleksiyonları, farklı veri saklama yapıları ve bu yapılar üzerinde gerçekleştirilebilen işlemler ele alınır.

**Collections**
- [Diziler](D-Collections/1-Arrays.md)
- [Listeler](D-Collections/2-Lists.md)
- [ArrayList](D-Collections/3-ArrayList.md)
- [Sets](D-Collections/4-Sets.md)
- [Maps](D-Collections/5-Maps.md)

### Kotlin 301 — Nesne Tabanlı Programlama ve İleri Kotlin

Bu bölümde nesne tabanlı programlamanın temel kavramları, sınıf yapıları, nesneler, kalıtım, kapsülleme ve diğer OOP bileşenleri ele alınır. Ayrıca hata yönetimi, asenkron programlama ve generic yapılar gibi ileri Kotlin konularına da yer verilir.

**Nesne Tabanlı Programlama**
- [Class Yapısı](E-Object-Oriented-Programming/01-Class/README.md)
- [Properties](E-Object-Oriented-Programming/02-Properties/README.md)
- [Encapsulation](E-Object-Oriented-Programming/03-Encapsulation/README.md)
- [Fonksiyonlar](E-Object-Oriented-Programming/04-Functions/1-Functions.md)
  - [Parametreler](E-Object-Oriented-Programming/04-Functions/2-Parameters.md)
  - [Değer Döndürme](E-Object-Oriented-Programming/04-Functions/3-Return-Values.md)
  - [Fonksiyon Overloading](E-Object-Oriented-Programming/04-Functions/4-Function-Overloading.md)
- [Constructors](E-Object-Oriented-Programming/05-Constructors/README.md)
- [Companion Object](E-Object-Oriented-Programming/06-Companion-Object/README.md)
- [Enumaration](E-Object-Oriented-Programming/07-Enumaration/README.md)
- [Kalıtım](E-Object-Oriented-Programming/08-Inheritance/README.md)
  - [Kalıtım](E-Object-Oriented-Programming/08-Inheritance/1-Inheritance.md)
  - [Kalıtım - Constructor İlişkisi](E-Object-Oriented-Programming/08-Inheritance/2-Inheritance-and-Constructors.md)
  - [Overriding](E-Object-Oriented-Programming/08-Inheritance/3-Overriding.md)
  - [Abstract Class - Interface](E-Object-Oriented-Programming/08-Inheritance/4-Abstract-Classes-and-Interfaces.md)
- [Extension Fonksiyonları](E-Object-Oriented-Programming/09-Extensions/README.md)
- [Erişim Belirleyiciler](E-Object-Oriented-Programming/10-Access-Modifiers/README.md)

**Advanced Kotlin**
- [Hata Yönetimi](F-Advanced/1-Exception-Handling.md)
- [Asenkron Programlama](F-Advanced/2-Asynchronous-Programming.md)
- [Generic](F-Advanced/3-Generic.md)

## Dokümantasyon Hakkında

Bu depodaki içerikler Turkcell Geleceği Yazanlar Kotlin eğitimi temel alınarak hazırlanmıştır.

Derslerdeki konu anlatımları kendi çalışma notlarıma dönüştürülürken:

- Konular daha anlaşılır ve takip edilebilir bir yapıda yeniden düzenlendi.
- Örneklerde daha anlamlı ve gerçek hayatla ilişkilendirilebilen senaryolar tercih edildi.
- Bazı konularda ek açıklamalar ve alternatif kullanım örnekleri eklendi.
- İlgili konular birbirleriyle bağlantılı olacak şekilde gruplandırıldı.
- Eğitim kapsamında yer alan alıştırmalar, ilgili konularla ilişkilendirilerek ayrı klasörlerde düzenlendi.

Dokümantasyonun amacı, Kotlin öğrenme sürecinde başvurulabilecek düzenli bir kaynak oluşturmak ve öğrenilen konuları örneklerle pekiştirmektir.

## Kaynak

- [Turkcell Geleceği Yazanlar — Kotlin Eğitimi](https://gelecegiyazanlar.turkcell.com.tr/egitimler/kotlin)

