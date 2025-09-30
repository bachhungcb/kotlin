fun main() {
    val list: MutableList<PhanSo> = ArrayList()

    // Nhập mảng phân số
    for (i in 0 until 10) {
        println("Nhập vào phân số thứ ${i + 1}/10: ")
        val ps = PhanSo(1, 1)
        ps.nhap()
        list.add(ps)
    }

    // In mảng phân số
    println("\nMảng phân số đã nhập sau tối giản là:")
    list.forEach { it.inPhanSo() }

    // Tính tổng
    var sum = PhanSo(0, 1)
    list.forEach { ps ->
        sum = sum.tong(ps)
    }
    println("\nTổng của các phân số đã nhập là: $sum")

    // Tìm phân số lớn nhất
    val maxPs = list.maxWithOrNull { a, b -> a.compareTo(b) }
    println("\nPhân số lớn nhất là: $maxPs")

    // Sắp xếp giảm dần
    val sortedList = list.sortedWith { a, b -> b.compareTo(a) }
    println("\nDanh sách sau khi sắp xếp giảm dần:")
    sortedList.forEach { println(it) }
}