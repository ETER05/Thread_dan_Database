# Tugas Thread dan Database
Pada tugas ini akan digunakan database buku_db yang kemudian data dari database akan difilter secara paralel dengan thread sehingga dapat dilihat perbedaan filter dengan thread dan tanpa thread.

## Menjalankan Kode
1. Import database buku_db.sql
2. Gunakan driver MySQL Connector pada folder lib (atau download driver di website resmi).
3. Jalankan Main.java

## Hasil 

![Output](/screenshot/Output.png)

Berdasarkan gambar dapat dilihat bahwa tanpa thread akan menampilkan data sesuai dengan fungsi filter yang dimana dilakukan filter pada tahun 2015 dilanjutkan dengan tahun 2020. Berbeda dengan yang menggunakan thread, dimana filter data yang ditampilkan bisa data yang tahun 2020 terlebih dahulu ataupun data tahun 2015.