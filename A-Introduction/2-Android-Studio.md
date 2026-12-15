# Android Studio

## Android Studio Nedir?

Android Studio, Android uygulamaları geliştirmek için kullanılan resmî tümleşik geliştirme ortamıdır (IDE – Integrated Development Environment).

Android Studio öncesinde Android uygulamaları geliştirmek için Eclipse, IntelliJ IDEA ve NetBeans gibi Java IDE'leri kullanılıyordu. Özellikle Eclipse üzerinde Android geliştirebilmek için Android Development Tools (ADT) eklentisinin ve Android SDK araçlarının ayrıca kurulup yapılandırılması gerekiyordu.

Google, Android geliştirme sürecini daha bütünleşik ve verimli hâle getirmek amacıyla JetBrains ile birlikte Android Studio'yu geliştirmeye başladı.

## Android Studio'nun Tarihçesi

16 Mayıs 2013 tarihinde düzenlenen Google I/O etkinliğinde Android Studio tanıtıldı. Android geliştirme ihtiyaçlarına özel olarak tasarlanan bu IDE, JetBrains tarafından geliştirilen IntelliJ IDEA Community Edition altyapısını temel alıyordu.

Android Studio'nun geliştirilmesindeki temel amaç, Android uygulamaları için gerekli araçları tek bir geliştirme ortamında bir araya getirmekti. Böylece geliştiricilerin farklı eklentileri ve araçları ayrı ayrı kurup yapılandırmasına duyulan ihtiyaç azaltıldı.

Android Studio'nun ilk sürümü 2013 yılında erken erişim önizlemesi (Early Access Preview) olarak yayınlandı. İlk kararlı sürümü olan Android Studio 1.0 ise Aralık 2014'te kullanıma sunuldu.

## Android Studio'nun Özellikleri

Android Studio, yalnızca kod yazmak için kullanılan bir editör değildir. Uygulama geliştirme sürecinin birçok aşamasını tek bir ortamda gerçekleştirebilmenizi sağlar.

Başlıca özellikleri şunlardır:

- **Code Editor:** Kod tamamlama, hata analizi, yeniden düzenleme (refactoring) ve kod navigasyonu gibi özellikler sunar.
- **Gradle Build System:** Projenin derlenmesini, bağımlılıkların yönetilmesini ve farklı yapılandırmalarla uygulama oluşturulmasını sağlar.
- **Android Emulator:** Fiziksel bir Android cihazına ihtiyaç duymadan sanal cihazlar üzerinde uygulamaları çalıştırıp test edebilirsiniz.
- **Layout Editor:** XML tabanlı arayüzleri görsel olarak tasarlamanıza ve farklı ekran boyutlarında önizlemenize imkân tanır.
- **Debugger:** Uygulamayı adım adım çalıştırarak değişkenleri ve programın çalışma akışını inceleyebilirsiniz.
- **Profiler:** Uygulamanın CPU, bellek ve ağ kullanımını analiz edebilirsiniz.
- **Testing Tools:** Uygulamanın farklı seviyelerinde testler yazabilir ve çalıştırabilirsiniz.
- **Jetpack Compose Support:** Modern Android arayüz geliştirme araçları, önizleme ve Live Edit gibi özelliklerden yararlanabilirsiniz.

Android Studio, Java ve Kotlin ile Android uygulamaları geliştirmeyi desteklediği gibi C++ geliştirmeleri için de NDK desteği sunar.

## Code Completion ve IntelliSense

Android Studio, kod yazarken geliştiriciye çeşitli öneriler sunar. Kod tamamlama (Code Completion) olarak adlandırılan bu özellik sayesinde değişkenler, fonksiyonlar, sınıflar ve kullanılabilir diğer yapılar için öneriler alabiliriz.

Örneğin bir değişkenin ismini yazmaya başladığımızda Android Studio daha önce tanımladığımız değişkenleri öneri olarak karşımıza çıkarabilir. Böylece kodu tamamen kendimiz yazmak yerine sunulan önerilerden yararlanabiliriz.

Bu özellik yalnızca kod yazmayı hızlandırmakla kalmaz, aynı zamanda yazım hatalarını azaltmaya ve mevcut API'leri doğru kullanmaya da yardımcı olur.

Android Studio, gerekli durumlarda import işlemlerini de otomatik olarak gerçekleştirebilir. Başka bir pakette bulunan bir sınıfı veya yapıyı kullandığımızda IDE, ilgili import ifadesini eklememizi önerebilir.

## Build System ve Derleme İşlemleri

Android Studio'da yazdığımız kodların çalıştırılabilir bir uygulamaya dönüştürülmesi için derleme (Build) işlemi gerçekleştirilir.

Android Studio, bu işlemleri gerçekleştirmek için Gradle Build System'ı kullanır. Gradle; kaynak kodların derlenmesi, bağımlılıkların yönetilmesi, uygulamanın paketlenmesi ve farklı yapılandırmalar için çıktılar oluşturulması gibi işlemleri yönetir.

Android Studio'da Build menüsü üzerinden farklı derleme işlemlerini gerçekleştirebiliriz.

### Build Project

Projede yapılan değişiklikleri derlemek için kullanılır. Derleme işlemi sonucunda kodumuzda veya proje yapılandırmamızda hata olup olmadığını görebiliriz.

### Rebuild Project

Projeyi yeniden derlemek için kullanılır. Mevcut derleme çıktıları temizlenerek proje yeniden derlenir. Özellikle önceki derleme çıktılarından kaynaklanabilecek sorunları kontrol etmek istediğimizde kullanılabilir.

### Clean Project

Daha önce oluşturulmuş derleme çıktılarının temizlenmesini sağlar. Projenin kaynak kodlarını silmez. Temizleme işleminden sonra yeniden derleme yapılabilir.

Derleme işlemi sırasında oluşan hataları Build penceresinden takip edebiliriz. Hatanın hangi dosyada ve hangi satırda meydana geldiğini inceleyerek gerekli düzeltmeleri yapabiliriz.

## Hata Analizi ve Sorun Giderme

Android Studio, kod yazarken karşılaşılan birçok hatayı daha derleme işlemi gerçekleştirilmeden önce tespit edebilir.

Örneğin henüz bir başlangıç değeri atanmamış veya tipi belirlenmemiş bir değişken tanımladığımızda IDE bu durumu hata olarak işaretleyebilir.

Derleme sırasında oluşan hataları Build penceresinden inceleyebiliriz. Burada hata mesajları, ilgili dosya ve satır bilgileri görüntülenir.

Ancak her IDE sorunu doğrudan koddan veya derleme hatasından kaynaklanmayabilir. Bazı durumlarda IDE önbelleğiyle (Cache) ilgili sorunlar da yaşanabilir.

Bu gibi durumlarda Android Studio'nun **File > Invalidate Caches** seçeneği kullanılabilir. Bu işlem IDE'nin önbelleklerini temizleyerek yeniden başlatılmasını sağlar. Ancak bu seçenek her derleme hatasında uygulanması gereken standart bir çözüm değildir. Öncelikle hata mesajını incelemek ve sorunun kaynağını belirlemek gerekir.

## Günümüzde Android Studio

Android Studio, ilk yayınlandığı günden bu yana Android geliştirme ekosisteminin ihtiyaçlarına göre sürekli güncellenmektedir.

Günümüzde Kotlin ve Jetpack Compose gibi modern Android teknolojileriyle geliştirme yapabileceğiniz, uygulamaları derleyebileceğiniz, test edebileceğiniz, hata ayıklayabileceğiniz ve performanslarını analiz edebileceğiniz kapsamlı bir geliştirme ortamıdır.

Android Studio'nun güncel sürümlerini, yeniliklerini ve kurulum yönergelerini resmî web sitesinden takip edebilirsiniz.

- [Android Studio](https://developer.android.com/studio): İndirme ve kurulum.
- [Meet Android Studio](https://developer.android.com/studio/intro): IDE'nin özellikleri ve kullanımına giriş.
- [Android Studio Release Notes](https://developer.android.com/studio/releases): Sürümlerle gelen yenilikler ve değişiklikler.
- [Gradle Documentation](https://docs.gradle.org/current/userguide/userguide.html): Gradle yapı sistemi ve kullanımına ilişkin dokümantasyon.