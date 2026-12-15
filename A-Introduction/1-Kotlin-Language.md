# Kotlin

## Kotlin Nedir?

Kotlin, JetBrains tarafından geliştirilen, statik tipli, genel amaçlı ve modern bir programlama dilidir. İlk olarak JVM (Java Virtual Machine) üzerinde çalışmak üzere tasarlanmıştır. Java ile tamamen uyumlu olması sayesinde mevcut Java kütüphanelerini kullanabilir ve Java ile Kotlin kodlarını aynı proje içerisinde birlikte çalıştırabilirsiniz.

Kotlin yalnızca Android geliştirmek için tasarlanmış bir dil değildir. Günümüzde JVM, JavaScript, Native ve WebAssembly gibi farklı hedef platformlar için derleme yapabilir. Kotlin Multiplatform sayesinde farklı platformlar arasında ortak kod paylaşımı da sağlayabilirsiniz.

## Kotlin'in Tarihçesi

Kotlin'in geliştirilmesine 2010 yılında JetBrains tarafından başlandı. JetBrains, Java ile uyumlu, daha modern ve geliştirici deneyimini iyileştiren bir programlama dili oluşturmayı hedefliyordu.

- **Temmuz 2011:** JetBrains, Project Kotlin'i duyurdu. Dil tasarlanırken Scala, Java, C# ve Groovy gibi dillerden esinlenildi. Scala'nın güçlü özelliklerine rağmen derleme performansı ve araç desteği gibi konular Kotlin'in tasarımında farklı kararlar alınmasına neden oldu.
- **Şubat 2012:** Kotlin, Apache 2.0 lisansı altında açık kaynaklı olarak yayınlandı.
- **15 Şubat 2016:** Kotlin'in ilk kararlı sürümü olan 1.0 yayınlandı.
- **Mayıs 2017:** Google I/O etkinliğinde Android için Kotlin'e resmî destek duyuruldu. Android Studio 3.0 ile Kotlin desteği IDE'ye entegre edildi.
- **Mayıs 2019:** Google, Android geliştirmede Kotlin öncelikli (Kotlin-first) yaklaşımını duyurdu. Böylece yeni Android kütüphaneleri, araçları ve dokümantasyonları öncelikli olarak Kotlin düşünülerek geliştirilmeye başlandı.
- **Mayıs 2024:** Kotlin 2.0 yayınlandı ve K2 derleyicisi kararlı hâle geldi. Bu sürüm, derleyici mimarisinde önemli bir gelişme sağladı.

JetBrains, Kotlin'in gelişimini sürdürürken dilin geriye dönük uyumluluğunu da önemli tasarım ilkelerinden biri olarak benimsemiştir.

## Kotlin'in Temel Özellikleri

Kotlin'i diğer programlama dillerinden ayıran bazı temel özellikler bulunmaktadır.

### Statically Typed

Kotlin statik tipli bir dildir. Değişkenlerin ve ifadelerin tipleri derleme zamanında belirlenir. Bu sayede birçok tip hatası program çalıştırılmadan önce tespit edilebilir.

Kotlin, tür çıkarımı (Type Inference) özelliğine de sahiptir. Yani bazı durumlarda değişkenin tipini açıkça belirtmenize gerek kalmaz; derleyici atanan değerden hareketle tipi belirleyebilir.

### Type Safety

Kotlin, tip güvenliğini sağlamaya yönelik bir tip sistemine sahiptir. Bir değişkene tanımlandığı tip ile uyumsuz bir değer atanması engellenir. Böylece birçok tip uyuşmazlığı kaynaklı hata derleme aşamasında yakalanır.

### Null Safety

Kotlin'in önemli özelliklerinden biri Null Safety mekanizmasıdır. Bu mekanizma, null değerlerden kaynaklanan hataları azaltmayı amaçlar.

Kotlin'de bir değişken varsayılan olarak null değer alamaz. Null değer kabul etmesi isteniyorsa tipin sonuna `?` eklenir.

### Object-Oriented and Functional Programming

Kotlin, nesne yönelimli programlama özelliklerinin yanında fonksiyonel programlama özelliklerini de destekler.

Class, inheritance, encapsulation ve interface gibi nesne yönelimli programlama kavramlarının yanı sıra lambda ifadeleri, higher-order functions ve extension functions gibi özellikler de sunar.

### Java Interoperability

Kotlin, Java ile tamamen uyumludur. Java kütüphanelerini Kotlin projelerinde kullanabilir, mevcut Java kodlarını Kotlin ile birlikte çalıştırabilirsiniz.

Bu özellik, Java ile geliştirilmiş mevcut Android uygulamalarına Kotlin'in aşamalı olarak dahil edilmesini kolaylaştırır.

### Concise and Expressive Syntax

Kotlin, Java'ya kıyasla daha az kod yazarak aynı işlemleri gerçekleştirebilmenizi sağlayan sade ve ifade gücü yüksek bir sözdizimine sahiptir.

Type inference, data classes, extension functions ve null safety gibi özellikleri sayesinde gereksiz kod tekrarını azaltır.

## Kotlin ve Android

Android geliştirme başlangıçta ağırlıklı olarak Java kullanılarak gerçekleştiriliyordu. Bunun yanında C ve C++ dilleri de Android NDK aracılığıyla yerel (native) geliştirme ve performans gerektiren işlemler için kullanılabiliyordu.

2017 yılında Google, Kotlin'e Android geliştirme için birinci sınıf (first-class) dil desteği sunduğunu açıkladı. 2019 yılında ise Kotlin-first yaklaşımını benimseyerek yeni Android geliştirme araçlarını, kütüphanelerini ve dokümantasyonlarını öncelikli olarak Kotlin için tasarlamaya başladı.

Günümüzde Android geliştirmeye başlamak isteyen geliştiricilere Kotlin önerilmektedir. Bununla birlikte Java desteği devam etmektedir ve iki dil aynı Android projesinde birlikte kullanılabilmektedir.

## Kotlin Dokümantasyonu ve Öğrenme Kaynakları

Kotlin öğrenmek ve dilin özelliklerini daha ayrıntılı incelemek için JetBrains tarafından sağlanan resmi Kotlin dokümantasyonunu kullanabilirsiniz.

- [Kotlin Documentation](https://kotlinlang.org/docs/home.html): Dilin temel özellikleri, sözdizimi ve ileri seviye konular.
- [Kotlin Playground](https://play.kotlinlang.org/): Kotlin kodlarını tarayıcı üzerinden yazıp çalıştırabileceğiniz çevrim içi ortam.
- [Kotlin Standard Library](https://kotlinlang.org/api/latest/jvm/stdlib/): Kotlin standart kütüphanesinin API referansı.

Android geliştirmeye yönelik kaynaklar için Android'in resmi geliştirici dokümantasyonunu inceleyebilirsiniz.

- [Kotlin for Android](https://developer.android.com/kotlin): Android geliştirmede Kotlin kullanımı.
- [Learn Kotlin for Android](https://developer.android.com/kotlin/learn): Kotlin ile Android geliştirmeye başlamak için eğitim ve örnekler.
- [Android Developers](https://developer.android.com/): Android platformu, araçları ve geliştirme kaynakları.