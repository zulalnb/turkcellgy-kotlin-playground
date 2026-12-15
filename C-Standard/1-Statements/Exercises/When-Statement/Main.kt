// Bankacılık işlemlerinde EFT işlemi yapılmak isteniyor.

// İşlem yapılacak gün ve saat bilgisinin mesai günleri ve saatleri içinde olup olmamasına göre
// kullanıcının işlemin yapılabileceği en yakın zamanın bilgilendirmesinin yapılması

var userActionDay = 7
var userActionTime = 19

when (userActionDay) {
    in 1..5 -> {
        when (userActionTime) {
            in 9..17 -> {
                print("İşleminiz yapılmıştır.")
            }

            in 0..8 -> {
                println("işleminiz bugün saat 09:00'da yapılacaktır.")
            }

            in 18..24 -> {
                when (userActionDay) {
                    5 -> {
                        println("işleminiz 3 gün sonra saat 09:00'da yapılacaktır.")
                    }

                    else -> {
                        println("işleminiz yarın saat 09:00'da yapılacaktır.")
                    }
                }
            }
        }
    }

    6 -> {
        println("işleminiz 2 gün sonra saat 09:00'da yapılacaktır.")
    }

    7 -> {
        println("işleminiz yarın saat 09:00'da yapılacaktır.")
    }
}
