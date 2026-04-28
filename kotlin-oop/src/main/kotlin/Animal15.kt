abstract class Animal {
    // Abstract property tidak boleh punya nilai, wajib di-override oleh pewarisnya
    abstract val age: Int

    // Property dengan keyword open boleh memiliki nilai dan di-override oleh pewarisnya, tapi sifatnya opsional
    open val isEating = true

    // Property dengan keyword `final` tidak bisa dioverride
    val isRespire = true
}

interface IWalk {
    // Property di interface wajib abstrak dan di-override oleh pewarisnya
    val numberOfLeg: Int

    // Method di interface wajib abstrak dan di-override oleh pewarisnya
    fun walk()
}

interface IDrink {

}

class Camel : Animal(), IWalk, IDrink {
    // Wajib di-override karena abstract class Animal mendefinisikan age sebagai abstract. Coba hapus untuk melihat error-nya.
    override val age: Int = 7

    // Boleh di-override karena isEating dideklarasikan open di Animal. Coba hapus untuk melihat hasilnya.
    override val isEating = true

    // Wajib di-override karena interface IWalk mendefinisikan numberOfLeg. Coba hapus untuk melihat error-nya.
    override val numberOfLeg = 2

    // Error ketika dijalankan
    // override val isRespire = false

    // Wajib di-override karena interface IWalk mendefinisikan fungsi walk(). Coba hapus untuk melihat error-nya.
    override fun walk() {
        println("Camel can walk")
    }
}

fun main(){
    val camel = Camel()
    camel.walk()
}