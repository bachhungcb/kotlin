import kotlin.math.abs

class PhanSo(private var tu: Int, private var mau: Int) {

    init {
        if (mau == 0) throw IllegalArgumentException("Mẫu số không thể bằng 0")
        toiGian()
    }

    fun nhap() {
        while (true) {
            print("Nhập tử số: ")
            tu = readln().toInt()
            print("Nhập mẫu số: ")
            mau = readln().toInt()
            if (mau != 0) break
            println("Mẫu số phải khác 0, vui lòng nhập lại!")
        }
        toiGian()
    }

    fun inPhanSo() {
        println("$tu/$mau")
    }

    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) abs(a) else gcd(b, a % b)
    }

    fun toiGian() {
        val ucln = gcd(tu, mau)
        tu /= ucln
        mau /= ucln
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    fun soSanh(ps: PhanSo): Int {
        val left = tu * ps.mau
        val right = ps.tu * mau
        return when {
            left < right -> -1
            left > right -> 1
            else -> 0
        }
    }

    operator fun compareTo(ps: PhanSo): Int {
        return this.soSanh(ps)
    }

    fun tong(ps: PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + ps.tu * mau
        val mauMoi = mau * ps.mau
        return PhanSo(tuMoi, mauMoi)
    }

    override fun toString(): String {
        return "$tu/$mau"
    }
}
