# pbo2-2410010505

# P03 - Komponen GUI Swing dan FlatLaf

### Tampilan saat dijalankan

**Tema terang**

![FormTiketTravel tema terang](img/formTravelTerang_p03.png)

**Tema gelap**

![FormTiketTravel tema gelap](img/formTravelGelap_p03.png)

### Tampilan tab Design (jendela Navigator)

![Tab Design FormTiketTravel dengan jendela Navigator](img/tabDesign_p03.png)

### Refleksi

1. isian kembali pada normal sizenya, saat dilebarkan dia hanya berada di center dan tidak ikut melebar menyesuaikan lebaran jendela windows.

2. isiannya jadi berantakan, seharusnya saat ditinggikan hanya bagian bawah yang kosong tetapi karna dirubah menjadi center label dan isian menjadi ikut ketarik saat ditinggikan.

3. bagian isiPanel yang didalamnya ada formPanel akan rusak terlebih dahulu. Selanjutnya bagian tombolPanel.


## P04 - Layout Manager dan Desain Form

### Sketsa
![Sketsa Rancangan](/img/sketsa_p04.jpg)


### Tabel Rancangan

| Bagian | Panel | Layout |
|---|---|---|
| Jendela | JFrame | BorderLayout |
| Header (North) | headerPanel | BoxLayout |
| Pembungkus (Center) | isiPanel | BorderLayout |
| Isi form (North di isiPanel) | anggotaPanel | GridBagLayout |
| Jenis anggota (di dalam anggotaPanel) | radioPanel | FlowLayout |
| Tombol (South) | tombolPanel | FlowLayout |


### Tangkapan Layar
**Ukuran awal** 

![Ukuran Awal](/img/formAnggotakecil_p04.png)

**Saat dilebarkan**

![Ukuran Lebar](/img/formAnggotaBesar_p04.png)

**Tab Design dan Navigator**

![Ukuran Awal](/img/tabDesign_p04.png)

### Eksperimen 1
1. Buttonnya akan berpindah tempat menjadi ketengah saat dikecilkan buttonnya tetap akan mengambil posisi tengah pada panel. baris yang berubah ada pada flowpanel.setLayout()
  flowPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 8, 8)); (sesudah dirubah)
  flowPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8)); (sebelum dirubah)

2. ada 2 baris yang terbentuk karna kita mengubah columnsnya jadi 2. columns = baris 

3.  lebar tombol berubah mengikuti border JFrame jadi dia melebarkan dirinya selebar ukuran JFrame. Vertical Strut menambahkan gap/jarak diantara tombol tombol pada boxPanel.

### Eksperimen 2
1. isian kembali pada normal sizenya, saat dilebarkan dia hanya berada di center dan tidak ikut melebar menyesuaikan lebaran jendela windows.

2. isiannya jadi berantakan, seharusnya saat ditinggikan hanya bagian bawah yang kosong tetapi karna dirubah menjadi center label dan isian menjadi ikut ketarik saat ditinggikan.

3. bagian isiPanel yang didalamnya ada formPanel akan rusak terlebih dahulu. Selanjutnya bagian tombolPanel.

### Saling Menilai

| No | Pemeriksaan | Ya atau Belum |
|---|---|---|
| 1 | Label singkat, jelas, dan sejajar | Ya |
| 2 | Isian dikelompokkan dengan judul bagian | Ya |
| 3 | Placeholder dipakai untuk isian yang punya format | Ya |
| 4 | Komponen sesuai jenis data | Ya |
| 5 | Tombol utama menonjol dan berada di kanan bawah | Ya |
| 6 | Jarak antar komponen konsisten | Ya |
| 7 | Form tetap rapi saat jendela dilebarkan dan ditinggikan | Ya |
| 8 | Tampilan dibuat dengan JFrame Form dan layout manager, bukan Null Layout atau Absolute Layout | Ya |

### Saran Perbaikan
1. Nama komponen `jScrollPane1` masih bawaan NetBeans.


## Deklarasi Penggunaan AI
Saya menggunakan AI untuk membantu memahami modul lebih mendalam agar tidak ada kesalahan dalam pengumpulan penugasan kedepannya. Serta membantu dalam penulisan README.md

## P05 - Event Handling
 
### Peta Event
 
| Komponen | Menu Events | Aksi |
|---|---|---|
| setujuCheck | Item: itemStateChanged | Tombol Daftar hanya aktif jika dicentang |
| batalButton | Action: actionPerformed | Kosongkan semua isian dan kembalikan fokus ke NPM |
| daftarButton | Action: actionPerformed | Tampilkan ringkasan data dengan JOptionPane |
| npmField | Key: keyReleased | Label kecil menampilkan jumlah digit, misalnya "8 dari 10 digit" |
| Form (JFrame di Navigator) | Window: windowClosing | Minta konfirmasi sebelum aplikasi ditutup |
 
Jenis anggota (radio button) dan program studi (combo box) tidak memiliki event sendiri. Nilainya dibaca langsung di dalam event handler tombol Daftar.
 
### Tangkapan Layar
**Jendela Properties bagian Events untuk tombol Daftar**
 
![Properties Events tombol Daftar](/img/tombolDaftarEvents_p05.png)
 
**Dialog ringkasan**
 
![Dialog ringkasan](/img/ringkasanDialog_p05.png)
 
**Dialog konfirmasi keluar**
 
![Dialog konfirmasi keluar](/img/ringkasanDialogKeluar_p05.png)
 
### Tabel Pengamatan
 
| No | Tindakan | Event yang tercatat |
|---|---|---|
| 1 | Arahkan kursor ke tombol, lalu jauhkan | Kursor masuk ke tombol, kursor keluar dari tombol |
| 2 | Klik tombol Klik saya | Tombol diklik |
| 3 | Centang lalu hapus centang Aktifkan fitur | Kotak dicentang, centang dihapus |
| 4 | Ganti pilihan dari Pagi menjadi Malam | Memilih Malam |
| 5 | Klik isian, lalu ketik kata "abc" | Isian mendapat fokus, mengetik huruf a, mengetik huruf b, mengetik huruf c |
| 6 | Klik tombol setelah mengetik di isian | Isian kehilangan fokus, tombol diklik |
 
### Eksperimen Praktikum 3
1. Pesan tercetak 2 kali setiap pilihan diganti.
2. Karena saat keyPressed terpicu, karakter yang baru diketik belum masuk ke isian, sehingga getText() membaca teks yang lama. Saat angka 3 diketik, event keyPressed memproses isian yang masih kosong, sehingga hasilnya terlambat satu karakter.
3. Di jendela Output muncul `Exception in thread "AWT-EventQueue-0" java.lang.NumberFormatException: For input string: "a"`.
### Eksperimen Praktikum 4
1. Pesan tercetak dua kali. Sebaiknya satu tombol memakai satu cara saja, karena jika memakai dua cara maka hitung('x') akan berjalan dua kali.
2. Perubahan di tab Design: tombol `%` ditambahkan ke operatorPanel dengan teks `%` dan nama variabel `modulus`. Karena sebelumnya Grid Layout hanya memiliki 4 kolom, jumlah kolom ditambah menjadi 5.
   Perubahan di tab Source: event handler tombol dibuat melalui GUI Builder (Events, Action, actionPerformed), lalu di method `hitung` ditambahkan case baru beserta rumus modulus.
3. Karena di method `hapus` terdapat `requestFocusInWindow()` untuk angka1Field. Jadi setelah tombol Hapus ditekan dan baris-baris sebelumnya dijalankan, fokus kembali ke angka1Field.
### Deklarasi Penggunaan AI
Saya menggunakan AI untuk membantu memahami modul lebih mendalam agar tidak ada kesalahan dalam pengumpulan penugasan kedepannya. Serta membantu dalam penulisan README.md

## P06 - Validasi Input dan Kegunaan

### Lembar Peer Review

Lembar peer review yang saya terima dari teman (peninjau: Muhammad Aidanoor).

[Scan lembar peer review (PDF)](/img/scanPeerReview_p06.jpg)

### Temuan Teman dan Perbaikan

Semua heuristik pada lembar bernilai 0 atau 1. Tidak ada temuan skor 3 (mayor) atau 4 (kritis). Temuan bernilai 1 tetap saya perbaiki.

| No | Heuristik | Temuan dari teman | Skor | Perbaikan yang saya lakukan | Commit |
|---|---|---|---|---|---|
| 1 | Visibilitas status sistem | Tombol Daftar nonaktif tanpa keterangan | 1 | Mengisi toolTipText pada tombol Daftar | 111094c |
| 6 | Mengenali, bukan mengingat | Aturan nomor HP baru terlihat setelah salah mengisi | 1 | Mengisi toolTipText pada nomorField | c9f1960 |

Heuristik no. 2, 3, 4, 5, 7, 8, 9, dan 10 bernilai 0, jadi tidak ada perbaikan.

### Tangkapan Layar

**Form dengan pesan kesalahan**

![Form dengan pesan kesalahan](/img/pesanKesalahan_p06.png)

**Jendela Navigator yang memperlihatkan label pesan**

![Navigator label pesan](/img/tabNavigator_p06.png)

### Eksperimen Praktikum 4

1. Tidak bisa diketik meggunakan huruf. baris yang menyebabkannya if (!Character.isDigit(evt.getKeyChar()) || penuh) {
            evt.consume();
2. Setelah menekan tab
3. Karna tidak field belum diisi apapun jadi kode untuk mengeceknya belum jalan
4. isian NPM karna itu kesalahan paling awal
5. isian nama yang kena focus. Properti Mnemonic yang menganturnya
6. tetap ada karna kode kosongkan() tidak jalan saat kita memilih No

### Deklarasi Penggunaan AI
Saya menggunakan AI untuk membantu memahami modul lebih mendalam agar tidak ada kesalahan dalam pengumpulan penugasan kedepannya. Serta membantu dalam penulisan README.md

## P07 - Tabel, Menu, dan Mini Proyek GUI
 
## Bagian 1: p07-tabel-dan-menu
 
### Eksperimen Praktikum 5
 
1. Tidak, tabel tidak langsung berubah. Data sudah masuk ke list tetapi tabel tidak diberi tahu ada baris baru, karena `fireTableRowsInserted` yang memberi tahu tabel untuk menggambar ulang.
2. Yang muncul di dialog konfirmasi adalah Budi Santoso, bukan Ahmad Fauzi. Karena nomor baris tampilan (1) dipakai langsung sebagai nomor baris model, padahal Ahmad Fauzi ada di baris model 2.
3. Jendela utama tidak terkunci dan masih bisa diklik saat dialog terbuka. Kontak yang ditambahkan tidak masuk ke tabel, karena `setVisible(true)` tidak lagi menunggu dialog ditutup sehingga `tampilkan()` langsung mengembalikan `null`.
4. Karena `ubahItem` dan `hapusItem` dinonaktifkan oleh `perbaruiTombol()` saat tidak ada baris yang dipilih. Accelerator pada menu item yang nonaktif tidak bisa dijalankan, sedangkan Ctrl+N tetap bekerja karena `tambahItem` selalu aktif.
5. Baris pada `initComponents()` yang berubah ada di accelerator hapusItem.
```java
   hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0)); // sesudah diubah
   hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK)); // sebelum diubah
```
 
6. Muncul error `java.lang.IllegalArgumentException: Cannot set a null TableModel`. Karena `initComponents()` dipanggil di awal konstruktor dan menjalankan `kontakTable.setModel(model)`, saat itu `model` masih `null` karena baru dibuat setelah `initComponents()`.
---
 
## Bagian 2: p07-mini-proyek (Katalog Buku Perpustakaan)
 
### Peta Event
 
| Komponen | Menu Events | Aksi |
|---|---|---|
| tambahButton, tambahItem | Action: actionPerformed | Memanggil tambah() |
| ubahButton, ubahItem | Action: actionPerformed | Memanggil ubah() |
| hapusButton, hapusItem | Action: actionPerformed | Memanggil hapus() |
| cariField | Key: keyReleased | Memanggil saring() |
| bukuTable | Mouse: mouseClicked | Klik dua kali memanggil ubah() |
| keluarItem | Action: actionPerformed | Menutup jendela |
| batalButton | Action: actionPerformed | Menutup dialog tanpa menyimpan |
| simpanButton | Action: actionPerformed | Memanggil simpan() |
 
### Video Demo
 
[Video demo KatalogBuku (maksimal 3 menit)](https://drive.google.com/file/d/19B8dN-bljDWR2MobmAsw65GVTMyoWnYY/view?usp=sharing)
 
### Deklarasi Penggunaan AI
Saya menggunakan AI untuk membantu memahami modul lebih mendalam agar tidak ada kesalahan dalam pengumpulan penugasan kedepannya. Serta membantu dalam penulisan README.md

## P10 - Class Diagram dan Struktur Proyek MVC


### Eksperimen Praktikum 6

1. Saat aplikasi dibuka, tampil jendela dengan tabel kosong dan label status "Menampilkan 0 buku", karena `new BukuDaoMemori()` tidak berisi data contoh. Kelas yang perlu diubah hanya `AplikasiBuku`, yaitu satu baris pembuatan DAO di method `main`. `BukuDaoMemori`, `BukuController`, dan `PanelBuku` tidak diubah, karena controller hanya mengenal interface `BukuDao`.

2. Muncul dialog peringatan bahwa kode PBO-001 sudah dipakai buku lain. Setelah dialog ditutup, form tambah buku terbuka kembali dengan isian yang tadi diketik, sehingga pengguna tidak perlu mengetik ulang.

3. Kelas yang harus diimpor `PanelBuku` adalah `BukuDao` dari paket `id.ac.uniska.pbo2.siperpus.dao`. Hal ini melanggar pola MVC karena view tidak boleh memanggil DAO secara langsung dan DAO tidak boleh mengenal komponen Swing. Jika view memegang DAO, view menjadi bergantung pada cara data disimpan dan ikut berubah saat penyimpanan diganti (misalnya ke `BukuDaoJdbc`). Keputusan seperti konfirmasi hapus dan pemuatan ulang tabel juga berpindah dari controller ke view.

4. `BukuDaoMemori` langsung error. Kelas ini `implements BukuDao`, sedangkan method `stokHabis()` yang baru ditambahkan di interface belum ditulis di `BukuDaoMemori`, sehingga muncul pesan bahwa kelas tidak meng-override abstract method. `BukuController` tidak error karena hanya memakai `BukuDao`, tidak mengimplementasikannya. Error muncul saat kompilasi, sebelum aplikasi dijalankan.

5. Kelas yang perlu diubah adalah `PanelBuku` dan `BukuController`. Di `PanelBuku` ditambahkan getter untuk `cetakButton`. Di `BukuController` ditambahkan pemasangan listener pada tombol itu di konstruktor dan method `cetak()`. Aksinya tidak ditulis di `PanelBuku` karena view hanya menampilkan dan menyediakan akses ke komponen, sedangkan keputusan apa yang terjadi saat tombol ditekan ada di controller.

## P11 - Akses Database dengan JDBC

### Keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](/img/ssCrudAnggotaKonsol1.png)


### Eksperimen Praktikum 6

1. Setelah MySQL di Laragon dihentikan (Stop), `UjiKoneksi` menampilkan pesan `Koneksi gagal: Communications link failure`. Aplikasi tidak dapat menjangkau server MySQL karena server tidak aktif, sehingga `SQLException` ditangkap oleh blok `catch` di `UjiKoneksi`.

2. Exception yang terjadi adalah `IllegalStateException` dengan pesan `File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.` Exception ini dilempar dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase`, karena `Files.exists(FILE_KONFIGURASI)` bernilai false saat file sudah diganti namanya menjadi `config.txt`.

3. INSERT ditolak karena di tabel `buku` sudah ada buku dengan kode `PBO-001`. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode` (`kode VARCHAR(10) NOT NULL UNIQUE`), sehingga MySQL menolak dua baris dengan kode yang sama. Exception yang muncul adalah `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`, dilempar dari method `tambah()` saat `executeUpdate()` dijalankan.

4. Muncul `java.sql.SQLException: No value specified for parameter 1`. Query di `cariJudul` memiliki satu tanda tanya (`LIKE ?`) yang nilainya diisi oleh `ps.setString(1, ...)`. Setelah baris itu dihapus, parameter 1 masih kosong saat `executeQuery()` dipanggil, sehingga `PreparedStatement` tidak dapat mengirim query ke MySQL.

## P12 - Integrasi GUI dan Database dengan DAO
 
### Eksperimen
 
1. Data buku yang ditambahkan tersimpan ke dalam database, sehingga data tetap tersimpan saat aplikasi ditutup.
 
2. Penghapusan ditolak karena buku sedang dipinjam. Pesan tersebut berasal dari `DataAksesException`.
 
3. Data buku gagal dibaca, dengan pesan `Communications link failure`.
 
4. Karena data diubah langsung di HeidiSQL, data di aplikasi juga ikut berubah.
 
5. Aplikasi tidak bisa dijalankan saat MySQL mati, karena diganti dengan `BukuDaoMemori.denganContoh`, sedangkan aplikasi sudah memakai database.

## P13 - Exception Handling dan Unit Test

### Eksperimen Praktikum 6

1. Ubah `DENDA_PER_HARI` menjadi 2000.

   Test yang gagal:
   ```
   PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[3]
   org.opentest4j.AssertionFailedError: expected: <2000> but was: <1000>
   ```
   Test ini gagal karena denda yang dihitung `hitungDenda` tidak lagi sama dengan nilai yang diharapkan test (Rp1.000 per hari). Test lain yang memakai tarif lama, seperti `kembaliTerlambatDikenaiDenda` yang mengharapkan Rp3.000, ikut terpengaruh. Artinya test berfungsi sebagai pengaman: jika aturan bisnis berubah, test langsung memberi tahu bahwa ada perilaku yang berbeda dari spesifikasi.

2. Ganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`.

   Test yang gagal:
   ```
   PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[1]
   org.opentest4j.AssertionFailedError: expected: <0> but was: <-2000>
   ```
   Data test `-2, 0` berarti buku dikembalikan 2 hari sebelum jatuh tempo. Tanpa `Math.max(0, ...)`, selisih hari bernilai negatif sehingga denda menjadi -2000. Kegagalan ini berarti pengembalian lebih awal akan menghasilkan denda negatif. `Math.max(0, ...)` memastikan denda minimal 0.

3. Jadikan pemeriksaan `sudahKembali()` pada `kembalikan` sebagai komentar.

   Test yang gagal:
   ```
   PeminjamanServiceTest.kembalikanDuaKaliDitolak
   AturanPeminjamanException tobe thrown, but nothing was thrown
   ```
   Tanpa pemeriksaan tersebut, peminjaman yang sudah dikembalikan bisa diproses lagi tanpa penolakan, sehingga `assertThrows` tidak menemukan exception. Dampaknya, stok buku bisa bertambah setiap kali tombol Kembalikan ditekan, padahal buku fisiknya hanya satu. Karena itu test ini juga memeriksa stok tidak bertambah dua kali.

4. Hapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`.

   Hasilnya 1 failure dan 7 error:
   ```
   Failures:
     PeminjamanServiceTest.pinjamDitolakJikaAnggotaTidakAda:90 Unexpected exception type thrown,
     expected: <...AturanPeminjamanException> but was: <java.lang.NullPointerException>
   Errors:
     PeminjamanServiceTest.kembaliTepatWaktu:97 NullPointer Cannot invoke "...Anggota.id()" because "this.anggota" is null
     PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:109 NullPointer ... "this.anggota" is null
     PeminjamanServiceTest.kembalikanDuaKaliDitolak:120 NullPointer ... "this.anggota" is null
     PeminjamanServiceTest.pinjamDitolakJikaMencapaiBatas:78 NullPointer ... "this.bukuDao" is null
     PeminjamanServiceTest.pinjamDitolakJikaStokHabis:68 NullPointer ... "this.buku" is null
     PeminjamanServiceTest.pinjamMengurangiStokDanMenetapkanJatuhTempo:58 NullPointer ... "this.anggota" is null
     PeminjamanServiceTest.tanggalKembaliSebelumPinjamDitolak:131 NullPointer ... "this.anggota" is null
   ```
   Method `siapkanData()` yang berfungsi menyiapkan `bukuDao`, `service`, `buku`, dan `anggota` tidak pernah dijalankan, sehingga semua atribut bernilai `null` dan memunculkan `NullPointerException`. Test `hitungDendaSesuaiHariTerlambat` tetap lulus karena hanya memanggil method static `hitungDenda` yang tidak butuh data persiapan. Satu test berstatus failure, bukan error, karena `assertThrows` mengharapkan `AturanPeminjamanException`, tetapi yang muncul `NullPointerException`.

   ### Keluaran Test Result

![Keluaran TestResult](/img/hasilTest_p13.png)

## P14 - Transaksi, Laporan, dan Uji Kegunaan

### Eksperimen Praktikum 6

1. Data tidak muncul pada tabel peminjaman, tetapi aplikasi tetap berjalan.

2. Muncul pesan "... sudah meminjam 3 buku. Kembalikan 1 buku". Pesan tersebut dihasilkan oleh `PeminjamanService`.

3. Karena ada `stateChanged` pada `JendelaUtama`, data dimuat ulang setiap ada yang mengembalikan buku.

### Eksperimen Tugas 2

1. Karena ada filter rentang waktu, jika memilih rentang waktu yang berbeda, data yang terfilter kemungkinan juga berbeda.

2. Bisa.

3. Sudah sesuai.

### Hasil Test

![Hasil test P14](/img/hasilTest_p14.png)



### Deklarasi Penggunaan AI
Saya menggunakan AI untuk membantu memahami modul lebih mendalam agar tidak ada kesalahan dalam pengumpulan penugasan kedepannya. Serta membantu dalam penulisan README.md
