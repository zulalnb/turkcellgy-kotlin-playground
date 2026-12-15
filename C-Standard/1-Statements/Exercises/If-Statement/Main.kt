// Bankacılık işlemlerinde EFT işlemi yapılmak isteniyor.

// İşlem yapılacak gün ve saat bilgisinin mesai günleri ve saatleri içinde olup olmamasına göre
// kullanıcının işlemin yapılabileceği en yakın zamanın bilgilendirmesinin yapılması

var userActionDay = 7 // Haftanın günü 1. pts
var userActionTime = 19

if (userActionDay > 0 && userActionDay <= 7) {

    if (userActionDay <= 5) {

        if (userActionTime > 0 && userActionTime <= 24) {

            if (userActionTime >= 9 && userActionTime < 18) {
                println("İşleminiz gerçekleştirilmiştir.")
            } else {

                if (userActionDay == 5) {
                    println("İşleminiz 2 gün sonra saat 09:00'da gerçekleştirilecektir.")
                } else {
                    println("İşleminiz yarın saat 09:00'da gerçekleştirilecektir.")
                }
            }

        } else {
            println("Geçersiz Saat")
        }

    } else if (userActionDay == 6) {
        println("İşleminiz 2 gün sonra saat 09:00'da gerçekleştirilecektir.")
    } else {
        println("İşleminiz yarın saat 09:00'da gerçekleştirilecektir.")
    }

} else {
    println("Geçersiz gün")
}
