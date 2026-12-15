# Object-Oriented Programming (OOP)

Nesne tabanlı programlama ile ilgili araştırma yaparken birçok başlıkla karşılaşabilirsiniz: nesneye odaklı programlama, nesneye yönelik programlama, nesne tabanlı programlama. Bunların hepsinde anlatılanlar aslında **Object-Oriented Programming (OOP)** kavramının farklı Türkçe karşılıklarıdır.

Bu farklılıkların sebebi, İngilizce terimin Türkçeye çevrilmesinden kaynaklanmaktadır. Temelde *Object-Oriented Programming*, bu programlama yaklaşımının İngilizce adıdır.

İngilizce makalelerden yararlanabiliyorsanız bu başlığı kullanmanız, daha kapsamlı kaynaklara ulaşmanızı sağlayacaktır.

## 1. Genel Özellikler

Nesne tabanlı programlama öncesinde klasik programlama yöntemleri kullanılıyordu. Eğitimde şu ana kadar kullandığımız değişkenler, if-else yapıları ve döngüler gibi yapılar üzerinden geliştirmeler yapılıyordu.

Ancak yazılımın giderek hayatımızın daha fazla içine girmesiyle birlikte gerçek hayattaki ihtiyaçlarımızı yazılımsal olarak karşılayabilmek için farklı bir yaklaşıma ihtiyaç duyuldu. Bunun sonucunda gerçek hayat modeline uyumlu, nesneler üzerinden çalışan nesne tabanlı programlama yaklaşımı ortaya çıktı.

Nesne tabanlı programlamanın çok fazla detayı bulunuyor. Biz bu eğitim içerisinde bu yaklaşımın temel özelliklerini öğrenip ihtiyacımız oldukça detaylarına gireceğiz. Çünkü amacımız, nesne tabanlı programlama yaklaşımıyla Kotlin öğrenmek.

### Gerçek Hayat Modeline Uyumlu

Nesne tabanlı programlama, gerçek hayattaki varlıkları ve bu varlıkların davranışlarını yazılım içerisinde modellememize olanak sağlar.

Gerçek hayattaki işlemlerimizi ve ihtiyaçlarımızı yazılımsal olarak karşılayabilmek için bu modele ihtiyaç duyulmuştur.

### Modüler

Nesne tabanlı programlama modüler bir yapıya sahiptir. Geliştirilen yapılar parçalar halinde oluşturulup daha sonra farklı yerlerde de kullanılabilir.

Böylece aynı iş tekrar tekrar yapılmaz. Zamandan tasarruf sağlanır ve daha kısa sürede daha fazla iş yapılabilir.

### Güvenli

Nesne tabanlı programlamada güvenlik ön plandadır. Burada bahsedilen güvenlik, kod güvenliğidir.

Geliştirilen kodların diğer geliştiriciler tarafından erişiminin kontrol altına alınması anlamına gelir. Yazılan kodların erişimi belirlenebilir ve üzerinde kısıtlamalar yapılabilir.

### Ekip Çalışması İçin Uygun

Her geçen gün ihtiyaçların artmasıyla birlikte yazılım projeleri de büyümektedir. Dolayısıyla geliştirici ekipleri de büyümekte ve ekip üyeleri birbirinden farklı konularda geliştirmeler yapabilmektedir.

Nesne tabanlı programlamanın modüler yapısı, farklı konularda çalışan ekip üyelerinin birbiriyle uyumlu şekilde çalışmasına olanak sağlar.

## 2. Teknik Özellikler

Nesne tabanlı programlama, geliştirme süreçlerinde sağladığı kolaylıkların yanında teknik özellikleriyle de yazılım dünyasına farklı bir boyut kazandırmıştır.

### Esnek ve Genişletilebilir

En önemli özelliklerinden birisi esnek ve genişletilebilir olmasıdır.

Günümüzde mevcut ihtiyaçlar çok hızlı bir şekilde değişebiliyor veya ihtiyaçlar üzerinde yeni düzenlemeler yapılabiliyor. Dolayısıyla yazılımların da aynı hızda değişebilmesi ve genişleyebilmesi gerekiyor.

Nesne tabanlı programlama ile bu değişimleri daha kolay karşılayabiliriz.

### Tekrar Kullanılabilir

Geliştirilen parçaların ve modüllerin gerek aynı projede gerekse farklı projelerde tekrar kullanılabilmesi, benzer ihtiyaçlara çok daha hızlı çözüm sağlamaya olanak tanır.

Daha önce geliştirilen ve tecrübe edilen yapılar, yeni projelerde yeniden kullanılabilir.

### Yönetimi ve Bakımı Kolay

Modüler ve esnek olan sistemlerin bakımı ve yönetimi de kolaylaşır.

Çünkü her bir parçanın sorumluluk alanı ve yeri bellidir. Bir hata ortaya çıktığında veya yeni bir geliştirme gerektiğinde ilgili parçaya odaklanılarak sorunun tespit edilmesi ve çözüm uygulanması kolaylaşır.

### Türetim - Kalıtım

Nesneler, temel yapılar kullanılarak oluşturulabilir ve çoğaltılabilir. Üretilecek olan her nesnenin önce bir modeli oluşturulur. Bu modeller başka modelleri de baz alarak geliştirilebilir.

Baz alınan modelin özellikleri tekrar tekrar yazılmadan yeni modele dahil edilebilir. Böylece ortak özellikler yeniden kullanılabilir.

Bu kavramlarla ilişkili olarak **türetim (inheritance)** ve **kalıtım** ifadeleri kullanılır.

Örneğin bir araba fabrikasında üretim öncesinde her şey belirlenir, gerekli hazırlıklar yapılır ve sonrasında seri üretime geçilir. Böylece aynı standartlarda istenildiği kadar araba üretilebilir.

Benzer şekilde yazılımda da nesneleri oluşturmadan önce modellerini belirleyip ihtiyaç halinde bu modellerden nesneler üretebiliriz.

### Erişim Belirleme - Kısıtlama

Güvenlikten bahsederken erişim kısıtlamalarından söz etmiştik.

Bu kısıtlama ve belirlemeleri **erişim belirleyiciler (access modifiers)** ile yaparız. Erişim belirleyiciler, sınıf, özellik ve fonksiyon gibi yapıların nerelerden erişilebileceğini kontrol etmemizi sağlar.

### Class - Struct

Nesne modellerimizi `class` ve `struct` gibi yapılarla oluşturabiliriz.

Modeli oluştururken ihtiyacımızı karşılayan mimariye uygun bir yapı tercih edebiliriz.

**Not:** Kotlin'de `class` ve `data class` gibi yapılar kullanılır. `struct`, Kotlin'de ayrı bir dil yapısı değildir.

### Interface

Modelleri oluştururken belirli standartlar belirleyebiliriz. Bu standartları uygulayan tüm modellerin sağlaması gereken zorunlulukları tanımlayabiliriz.

Bunları **interface** yapıları sayesinde gerçekleştirebiliriz.

Buradaki interface ifadesi görsel bir arayüzü temsil etmez. Kod içerisinde belirli özellik ve davranışların uygulanmasını zorunlu kılan bir sözleşmeyi ifade eder.

Böylece kendi belirleyeceğimiz standartlara uygun modeller oluşturabiliriz.

## 3. Genel Değerlendirme

Nesne tabanlı programlamada detaylandırabileceğimiz birçok konu bulunmaktadır.

Biz de bu bölümde nesne tabanlı programlamanın temel işlevlerini ve özelliklerini detaylandıracağız. Bu bölümde Kotlin ile nesne tabanlı programlamanın ne olduğunu ve nasıl kullanılabileceğini öğreneceğiz.