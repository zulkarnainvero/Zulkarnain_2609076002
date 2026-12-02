# Zulkarnain_2609076002
tugas pengganti uts mata kuliah algoritma dan pemrograman 

Studi Kasus:
Air minum merupakan kebutuhan pokok yang digunakan setiap hari oleh masyarakat. Saat ini banyak rumah tangga, kos-kosan, dan perkantoran memilih air minum isi ulang karena harganya yang lebih terjangkau dan mudah didapat. Hal ini membuat usaha depot air minum isi ulang terus berkembang dan melayani banyak pelanggan setiap hari.
Dalam pelayanannya, setiap pelanggan memiliki kebutuhan yang berbeda, mulai dari jumlah galon yang diisi ulang, pembelian galon baru, status sebagai member, hingga layanan antar ke rumah. Perbedaan ini membuat perhitungan biaya menjadi lebih rumit karena harus memperhitungkan diskon dan biaya pengantaran. Jika dilakukan secara manual, perhitungan tersebut berisiko menimbulkan kesalahan hitung, memakan waktu, dan dapat merugikan penjual maupun pembeli.
Perkembangan teknologi pemrograman dapat dimanfaatkan untuk mengatasi permasalahan tersebut. Dengan bahasa pemrograman Java dan konsep percabangan if-else, program dapat dibuat untuk menghitung biaya isi ulang galon secara otomatis berdasarkan data yang dimasukkan pengguna. Oleh karena itu, dibuatlah sistem perhitungan biaya isi ulang galon yang mampu menentukan diskon, biaya antar, total pembayaran, dan kembalian secara cepat dan akurat.

Algoritma perhitungan biaya isi ulang galon
1. 	Mulai.
2. 	Masukkan data: nama pelanggan, jumlah galon isi ulang, jumlah galon baru, status member (ya/tidak), dan status diantar        (ya/tidak).
3. 	Hitung subtotal isi ulang: jumlah galon × Rp5.000.
4. 	Hitung subtotal galon baru: jumlah galon baru × Rp40.000.
5. 	Jika jumlah galon isi ulang ≥ 10, diskon jumlah = 10% dari subtotal isi ulang. Jika tidak, diskon jumlah = 0.
6. 	Jika pelanggan member, diskon member = 5% dari (subtotal isi ulang − diskon jumlah). Jika tidak, diskon member = 0.
7. 	Jika diantar dan jumlah galon < 5, biaya antar = Rp3.000. Jika tidak, biaya antar = 0.
8. 	Hitung total = subtotal isi ulang + subtotal galon baru − diskon jumlah − diskon member + biaya antar.
9. 	Tampilkan struk rincian biaya dan total.
10. Masukkan uang yang dibayar.
11. Jika uang dibayar ≥ total, kembalian = uang dibayar − total, lalu tampilkan kembalian. Jika tidak, tampilkan kekurangan =     total − uang dibayar.
12. Selesai.

<img width="662" height="992" alt="tugas uts alpro drawio" src="https://github.com/user-attachments/assets/0ffbe7d8-9313-4d7c-92a8-05721616df1e" />
