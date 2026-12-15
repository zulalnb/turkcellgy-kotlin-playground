# Access Modifiers (Erişim Belirleyiciler)

Kotlin'de erişim belirleyiciler (Access Modifiers), sınıfların, fonksiyonların ve değişkenlerin hangi kapsamda erişilebilir olduğunu belirler.

Kotlin'de dört erişim belirleyici bulunur:

- `public`
- `internal`
- `protected`
- `private`

## Public

`public`, Kotlin'deki en geniş erişim kapsamına sahip erişim belirleyicisidir.

- **Her yerden erişilebilir:** Public olarak tanımlanan yapılar, erişimin mümkün olduğu tüm yerlerden kullanılabilir.
- **Varsayılan erişim belirleyicidir:** Bir yapıya herhangi bir erişim belirleyici atanmazsa Kotlin onu otomatik olarak `public` kabul eder.
- **Modüller arasında erişilebilir:** Başka kütüphanelerden veya modüllerden erişilebilen public sınıfları, fonksiyonları ve değişkenleri kendi projemizde kullanabiliriz.

```kotlin
class BankAccount {
    public var accountHolder = "Deniz"
    public var accountNumber = "TR123456"
}
```

Burada `accountHolder` ve `accountNumber` değişkenlerine sınıfın dışından erişilebilir.

**Not:** Bir sınıfın veya üyesinin `public` olması, onun otomatik olarak override edilebileceği anlamına gelmez. Override edilebilmesi için ayrıca `open` veya `abstract` gibi uygun bir tanımlamaya sahip olması gerekir.

## Internal

`internal`, yalnızca tanımlandığı modül içerisinden erişilebilen yapılarda kullanılır.

- **Modül kapsamındadır:** Internal olarak tanımlanan sınıf, fonksiyon veya değişkenlere aynı modül içerisinden erişilebilir.
- **Modüller arasında erişilemez:** Başka bir modülden doğrudan erişim sağlanamaz.
- **Override edilebilir:** Uygun şekilde `open` olarak tanımlanmış internal üyeler, aynı modül içerisindeki alt sınıflarda override edilebilir.

```kotlin
internal class PaymentService {
    internal fun processPayment() {
        println("Ödeme işlemi gerçekleştiriliyor.")
    }
}
```

Bu örnekte `PaymentService` sınıfına ve `processPayment()` fonksiyonuna yalnızca tanımlandıkları modül içerisinden erişilebilir.

## Protected

`protected`, sınıf üyelerinin yalnızca tanımlandıkları sınıf ve bu sınıftan türetilen alt sınıflar içerisinden erişilebilir olmasını sağlar.

- **Sınıf tanımlarında kullanılamaz:** Protected, sınıfların kendilerine değil, sınıf üyelerine uygulanır.
- **Tanımlandığı sınıftan erişilebilir:** Protected değişkenlere ve fonksiyonlara sınıfın kendi içerisinden erişilebilir.
- **Alt sınıflardan erişilebilir:** Bir sınıftan kalıtım alan alt sınıflar, üst sınıfta protected olarak tanımlanan üyelere erişebilir.
- **Extension fonksiyonlardan erişilemez:** Extension fonksiyonlar, sınıfın gerçek üyeleri olmadığından protected üyelere erişemez.

```kotlin
open class Employee {
    protected var salary = 45000

    protected fun calculateBonus(): Int {
        return salary / 10
    }
}

class Manager : Employee() {
    fun showBonus() {
        println(calculateBonus())
    }
}
```

`Manager` sınıfı, `Employee` sınıfından türetildiği için üst sınıfta protected olarak tanımlanan `salary` ve `calculateBonus()` üyelerine erişebilir.

Ancak `Employee` sınıfından türetilmeyen başka bir sınıf bu üyelere erişemez.

## Private

`private`, Kotlin'deki en kısıtlı erişim belirleyicisidir.

- **Sınıf üyelerinde:** Private olarak tanımlanan değişkenlere ve fonksiyonlara yalnızca tanımlandıkları sınıf içerisinden erişilebilir.
- **Sınıflarda:** Private olarak tanımlanan sınıflara yalnızca tanımlandıkları dosya içerisinden erişilebilir.
- **Extension fonksiyonlardan erişilemez:** Extension fonksiyonlar, private üyelere erişemez.

```kotlin
class BankAccount {
    private var balance = 10000

    fun getBalance(): Int {
        return balance
    }

    fun withdraw(amount: Int) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
        }
    }
}
```

Bu örnekte `balance` değişkeni private olduğu için sınıf dışından doğrudan erişilemez. Bakiye bilgisine `getBalance()` fonksiyonu üzerinden ulaşılabilir ve para çekme işlemi `withdraw()` fonksiyonuyla gerçekleştirilir.

## Property Accessors (Getter and Setter)

Kotlin'de property'lerin değerini okumak ve değiştirmek için getter ve setter mekanizmaları kullanılır.

Getter ve setter'ların erişim seviyeleri ayrı ayrı belirlenebilir. Böylece bir property'nin değerini dışarıdan okumaya izin verirken değiştirilmesini kısıtlayabiliriz.

### Varsayılan Getter ve Setter

Bir property için özel bir erişim belirleyici belirtilmediğinde getter ve setter, property'nin erişim seviyesini kullanır.

```kotlin
class User {
    var username: String = "deniz"
}
```

Bu örnekte `username` property'si public olduğu için hem okunabilir hem de değiştirilebilir.

### Setter Erişimini Kısıtlama

Bir property'nin dışarıdan okunabilmesini ancak yalnızca tanımlandığı sınıf içerisinden değiştirilebilmesini istiyorsak setter'ı `private` yapabiliriz.

```kotlin
class BankAccount {
    var balance: Int = 1000
        private set

    fun deposit(amount: Int) {
        if (amount > 0) {
            balance += amount
        }
    }
}
```

Bu örnekte:

- `balance` property'si public olduğu için sınıf dışından okunabilir.
- `private set` nedeniyle sınıf dışından değiştirilemez.
- Sınıfın kendi fonksiyonları `balance` değerini değiştirebilir.

```kotlin
val account = BankAccount()

println(account.balance) // 1000

// account.balance = 2000 // Hata: Setter private
```

### Getter ve Setter İçin Erişim Belirleyiciler

Getter ve setter için erişim seviyeleri ayrı ayrı tanımlanabilir. Ancak accessor'ların erişim seviyesi, property'nin erişim seviyesinden daha geniş olamaz.

Örneğin, public bir property'nin setter'ını private yapabiliriz:

```kotlin
class User {
    var email: String = "user@example.com"
        private set
}
```

Bu kullanımda getter public, setter ise private olur.

**Önemli:** Kotlin'de getter ve setter'ların erişim seviyeleri property'nin erişim seviyesine bağlıdır. Varsayılan olarak ikisi de property ile aynı erişim seviyesini kullanır.

## Erişim Belirleyicilerin Karşılaştırılması

| Erişim belirleyici | Erişim kapsamı |
|---|---|
| `public` | Her yerden erişilebilir. |
| `internal` | Tanımlandığı modül içerisinden erişilebilir. |
| `protected` | Tanımlandığı sınıf ve alt sınıflar içerisinden erişilebilir. |
| `private` | Sınıf üyelerinde tanımlandığı sınıftan; üst düzey bildirimlerde tanımlandığı dosyadan erişilebilir. |

**Önemli:** Kotlin'de `protected` ve `private` erişim belirleyicileri sınıf üyeleri ve üst düzey bildirimler açısından farklı kurallara sahiptir. Özellikle üst düzey (top-level) bildirimlerde `protected` kullanılamaz; `private` ise dosya kapsamındadır.

## Gerçek Hayatta Kullanım Alanları

Erişim belirleyiciler, uygulamalarda verilerin ve fonksiyonların kimler tarafından kullanılabileceğini kontrol ederek kod güvenliğini, kapsüllemeyi ve sürdürülebilirliği sağlamaya yardımcı olur.

- **Veri güvenliğini sağlamak:** Kullanıcı şifresi, hesap bakiyesi veya ödeme bilgisi gibi hassas verilerin doğrudan erişime açık olmasını engellemek için `private` kullanılabilir.
- **Modül içi yapıları sınırlandırmak:** Bir uygulamanın yalnızca kendi modülü içerisinde kullanılmasını istediğimiz servis ve yardımcı sınıfları `internal` olarak tanımlayabiliriz.
- **Kalıtımda kontrollü erişim sağlamak:** Üst sınıfta tanımlanan ve yalnızca alt sınıfların kullanması gereken özellikler veya fonksiyonlar için `protected` tercih edilebilir.
- **Uygulamanın dışarıya açılan arayüzünü belirlemek:** Başka modüllerin veya uygulama bölümlerinin kullanmasını istediğimiz sınıf ve fonksiyonları `public` olarak tanımlayabiliriz.
- **Property değerlerinin değiştirilmesini kontrol etmek:** Bir verinin dışarıdan okunmasına izin verirken yalnızca sınıf içerisindeki belirli fonksiyonlar aracılığıyla değiştirilmesini sağlamak için setter erişimi kısıtlanabilir.