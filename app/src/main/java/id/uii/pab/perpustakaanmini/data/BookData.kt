package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book

// TODO T1: Isi daftar ini dengan minimal 5 book buatan Anda sendiri.
//  - Gunakan data class Book(id, title, author, year, synopsis).
//  - id unik, dimulai dari 1.
//  - year berisi tahun terbit, misalnya 2015.
//  - synopsis cukup satu kalimat.
//  Contoh format satu baris (jangan dipakai apa adanya):
//  Book(1, "Judul Buku", "Nama Penulis", 2015, "Sinopsis singkat buku."),
val dummyBooks: List<Book> = listOf(
    Book(1, "Cara Membuat Permen", "Tere Liye", 2020, "Permen banyak rasanya nih ada yang manis, pahot, asem."),
    Book(2, "Bore Up Motor Sampai 1000Cc", "Udin Pudidin", 2018, "Rekomendasi beberapa bengkel motor terbaik untuk BoreUp motor sama apa saja yang perlu disiapin ."),
    Book(3, "Kecerdasan Buatan", "Seto", 2022, "Pengantar machine learning dan penerapannya di industri."),
    Book(4, "Dilema Anak Muda", "Thaahir", 2021, "Sering badmood karena hal sepele? ini solusinya"),
    Book(5, "Ini Apa Ya?", "Pais", 2019, "Anda bingung? Sama, Saya juga.")
)
