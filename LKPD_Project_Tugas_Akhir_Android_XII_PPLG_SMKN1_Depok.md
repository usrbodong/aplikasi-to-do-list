**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

### **SMK NEGERI 1 DEPOK** 

**KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM KEYSHA AURA PUTRI** 

# **LEMBAR KERJA PESERTA DIDIK (LKPD)** 

## **PROJECT TUGAS AKHIR APLIKASI ANDROID** 

#### **KELAS XII PPLG 1** 

Pedoman Pengembangan, Dokumentasi, dan Penilaian 

Project setelah Praktik Kerja Lapangan (PKL) 

##### **TAHUN PELAJARAN 2026/2027** 

Jl. Raya Tapos Gg. Bhakti Suci No. 100, Cimpaeun, Tapos, Cimpaeun, Tapos, Kota Depok, Jawa Barat 16459, Indonesia 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 1 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

#### **IDENTITAS DAN PENGENDALIAN DOKUMEN** 

|**Komponen**|**Keterangan**|
|---|---|
|Nama Dokumen|LKPD Project Tugas Akhir Aplikasi Android Kelas XII PPLG 1 dan 2|
|Satuan Pendidikan|SMK Negeri 1 Depok|
|Konsentrasi Keahlian|Pengembangan Perangkat Lunak dan Gim(PPLG)|
|Tahun Pelajaran|2026/2027|
|Nomor Dokumen|........................................................|
|Tanggal Terbit|........................................................|
|Revisi|00|
|Status Dokumen|Dokumen kerja/pedomanpembelajaran|



_Catatan: Nomor dokumen, tanggal terbit, alamat sekolah, dan logo resmi diisi/disahkan oleh pihak sekolah sebelum dokumen digunakan._ 

#### **LEMBAR PENGESAHAN** 

Dokumen Lembar Kerja Peserta Didik (LKPD) Project Tugas Akhir Aplikasi Android Kelas XII Konsentrasi Keahlian PPLG Tahun Pelajaran 2026/2027 ini disusun sebagai pedoman pelaksanaan, penyelesaian, dan penilaian project peserta didik setelah melaksanakan Praktik Kerja Lapangan (PKL). 

Dokumen ini dapat digunakan setelah mendapatkan persetujuan dari pihak sekolah. 

|||Depok, ................................ 2026|
|---|---|---|
|**Mengetahui,**<br>**Kepala Sekolah**|**Ketua Konsentrasi Keahlian PPLG**|**Penyusun/Guru Pembimbing**|
|(................................)|(................................)|(................................)|
|NIP. ............................|NIP. ............................|NIP. ............................|



_Nama Kepala Sekolah: Yudi Heriyawan, M.Pd. (periksa kembali sebelum pengesahan)_ 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 2 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

#### **LEMBAR KERJA PESERTA DIDIK (LKPD)** 

###### **PROJECT TUGAS AKHIR APLIKASI ANDROID – KELAS XII PPLG** 

###### **Tahun Pelajaran 2026/2027** 

###### **A. Identitas Peserta Didik** 

|**Keterangan**|**Isian**|
|---|---|
|Nama Peserta Didik|Keysha Aura Putri|
|NIS|........................................................................|
|Kelas|XII PPLG 1|
|Nama Sekolah|SMK Negeri 1 Depok|
|Guru Pembimbing|Cicih Sri Rahayu S.Kom.,M.Kom.|



###### **B. Identitas Tempat PKL** 

|**Keterangan**|**Isian**|
|---|---|
|Nama Perusahaan|PT. SanFai Property|
|Alamat Perusahaan|Jl.Meran Gg.Salpinah No.rt 005/005,Cilodong,Kec.Cilodong,Kota Depok|
|BidangUsaha|Developer PropertySyariah|
|Periode Pelaksanaan PKL|28 Juni - 31 Oktober|
|PembimbingIndustri|Sakina Salsabila|



###### **C. Judul Project** 

Judul Aplikas: Aplikasi To Do List Berbasis Android 

_Contoh: Aplikasi Absensi Siswa Berbasis Android._ 

#### **BAB I. PENDAHULUAN** 

###### **1.1 Latar Belakang** 

Pengelolaan tugas harian sering kali tidak optimal tanpa sistem pencatatan yang terstruktur, sehingga agenda penting mudah terlewat dan progres pekerjaan (selesai maupun belum selesai) sulit dipantau secara akurat. 

Sebagai penerapan kompetensi keahlian Pengembangan Perangkat Lunak dan Gim (PPLG) serta pengalaman Praktik Kerja Lapangan (PKL), dikembangkan **Aplikasi** **_To-Do List_ Berbasis Android** . Berdasarkan rancangan _flowchart_ dan _Entity Relationship Diagram_ (ERD), aplikasi ini dibangun untuk memfasilitasi autentikasi pengguna ( _login_ dan _register_ ), pengelolaan data tugas secara menyeluruh (tambah, lihat detail, ubah, dan hapus), pengaturan jadwal/pengingat, serta rekap laporan tugas selesai dan belum selesai guna meningkatkan produktivitas pengguna secara praktis melalui perangkat _mobile_ . 

###### **1.2 Tujuan Pembelajaran** 

- Menganalisis kebutuhan pengguna dan merancang alur serta basis data aplikasi _To-Do List_ melalui 

- _flowchart_ dan ERD. 

- Mengembangkan antarmuka dan fitur utama aplikasi Android (autentikasi, pengelolaan tugas, 

- jadwal/pengingat, serta laporan progres). 

- Mengintegrasikan database, melakukan pengujian sistem hingga bebas _bug_ , serta menyusun 

- dokumentasi project 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 3 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

#### **BAB II. PETUNJUK DAN PELAKSANAAN PROJECT** 

###### **2.1 Alat dan Bahan** 

- Laptop atau komputer. 

- Android Studio. 

- Android SDK. 

- Bahasa pemrograman Kotlin atau Java. Dart, Fluter 

- Database SQLite atau Firebase. 

- Smartphone Android atau emulator. 

- Git/GitHub (jika digunakan). 

###### **2.2 Petunjuk Pengerjaan** 

1. Mengidentifikasi permasalahan pengelolaan tugas harian serta merumuskan judul dan deskripsi Aplikasi To-Do List Berbasis Android. 

2. Menganalisis kebutuhan sistem dan memetakan alur kerja aplikasi (login/register, dashboard, manajemen tugas, serta laporan) menggunakan flowchart. 

3. Merancang struktur basis data (entitas pengguna, tugas, kategori/status, jadwal, pengingat, serta riwayat/pembagian) melalui Entity Relationship Diagram (ERD) dan desain antarmuka (UI/UX). 

4. Mengimplementasikan kode program, integrasi database, serta fitur pengingat dan laporan di Android Studio. 

5. Melakukan pengujian seluruh alur dan fitur aplikasi (autentikasi, CRUD tugas, pengingat, dan laporan) serta memperbaiki bug yang ditemukan. 

6. Menyusun dokumentasi project (laporan PDF, screenshot, file APK, source code, dan video demonstrasi) lalu mempresentasikannya di depan penguji 

###### **2.3 Tahapan Pelaksanaan Project** 

|**Tahap**|**Kegiatan**|**Hasilyang Diharapkan**|
|---|---|---|
|1. Analisis Kebutuhan|Identifikasi masalah, pengguna,dan kebutuhan sistem.|Dokumen analisis|
|2. Perancangan|Membuat flowchart,use case diagram,UI/UX,dan database.|Desain sistem|
|3. Implementasi|Membuat project Android Studio, halaman, fitur, dan integrasi<br>database/API.|Aplikasi Android|
|4. Pengujian|Menguji login,menu, penyimpanan data,dan memperbaiki bug.|Hasilpengujian|
|5. Dokumentasi dan<br>Presentasi|Menyusun laporan, screenshot, APK, video, dan presentasi.|Laporan dan demonstrasi|



#### **BAB III. HASIL PROJECT** 

###### **3.1 Deskripsi Aplikasi** 

Jelaskan secara singkat aplikasi yang dikembangkan, tujuan pembuatan, manfaat, serta pengguna aplikasi. 

Aplikasi _To-Do List_ Berbasis Android adalah aplikasi manajemen dan pemantauan tugas berbasis _mobile_ yang dirancang untuk mempermudah koordinasi kerja antara Karyawan dan Admin menggunakan bahasa pemrograman Java (XML) dengan database MySQL (phpMyAdmin). Aplikasi ini memungkinkan karyawan mengelola daftar tugas berdasarkan periode harian, mingguan, dan bulanan (tambah, lihat, ubah, dan hapus) serta mengirimkan laporan ( _report_ ) saat tugas telah selesai. Di sisi lain, admin dapat memantau laporan penyelesaian tugas dari karyawan sekaligus mengirimkan pengingat ( _reminder_ ) agar setiap pekerjaan diselesaikan tepat waktu 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 4 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

###### **3.2 Fitur Utama Aplikasi** 

|**No.**|**Nama Fitur**|**Deskripsi Fungsi**|
|---|---|---|
|1|Login|Autentikasi akun untuk masuk ke sistem sesuai_role_pengguna (Karyawan atau<br>Admin)menggunakan email dan _password_ yangterdaftar.|
|2|Registrasi|Pendaftaran akun baru bagi pengguna (karyawan/admin) yang belum memiliki akun<br>dengan validasi data sebelum disimpan ke database.|
|3|Pengelolaan Data (CRUD<br>Tugas)|Fitur bagi Karyawan untuk menambahkan, melihat detail, mengubah, dan<br>menghapus daftar tugas yang terbagi ke dalam kategori harian, mingguan, dan<br>bulanan.|
|4|Laporan (Report)|Fitur bagi Karyawan untuk mengirimkan laporan tugas yang telah selesai (harian,<br>mingguan, bulanan) serta bagi Admin untuk memantau rekap dan status pengerjaan<br>tugas karyawan.|
|5|Fitur Tambahan<br>(Pengingat/ Reminder)|Fitur bagi Admin untuk mengirimkan pesan atau notifikasi pengingat kepada<br>karyawan agar tugasyangbelum selesai dapat segera dikerjakan sesuaijadwal.|



###### **3.3 Teknologi yang Digunakan** 

|**No.**|**Teknologi**|**Kegunaan**|
|---|---|---|
|1|Java & XML|Bahasapemrograman logika aplikasi danperancangan antarmuka(UI)Android.|
|2|Android Studio & Android<br>SDK|IDE dan perangkat pengembangan utama untuk membangun aplikasi Android.|
|3|MySQL & phpMyAdmin|Sistem manajemen basis data (_database_) untuk menyimpan data akun, tugas,<br>laporan,danpengingat.|
|4|REST API (PHP / Web<br>Service)|Penghubung komunikasi data antara aplikasi Android dengan database MySQL.|
|5|Git/GitHub|Pengelolaan_version control_danpenyimpanan_source code_ project.|



###### **3.4 Dokumentasi Tampilan Aplikasi** 

Lampirkan screenshot minimal lima halaman aplikasi berikut: 

- Halaman Splash Screen. 

- Halaman Login & Register. 

- Halaman Dashboard (Karyawan & Admin). 

- Halaman Pengelolaan Data atau Laporan (CRUD Tugas & Kirim _Report_ Selesai). 

- Halaman Terima _Report_ dan Pengingat (Pantauan _Report_ & Kirim _Reminder_ oleh Admin). 

#### **BAB IV. HASIL AKHIR DAN PENGUMPULAN** 

###### **4.1 Hasil Akhir yang Wajib Dikumpulkan** 

|**No.**|**Jenis Dokumen/Produk**|**Keterangan**|
|---|---|---|
|1|Laporan Project|Format PDF|
|2|File APK|Aplikasi Androidyangdapat dijalankan|
|3|Source Code|Kodeprogram lengkap|
|4|RepositoryGitHub|Jika tersedia|
|5|Screenshot|Minimal lima tampilan aplikasi|
|6|Video Demonstrasi|Durasi 3–5 menit|
|7|Presentasi|File PowerPoint|



###### **4.2 Refleksi Peserta Didik** 

###### **Kompetensi apa yang paling banyak digunakan selama mengembangkan project?** 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 5 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

Jawaban: Pemrograman aplikasi Android menggunakan Java dan XML, perancangan alur serta basis data (CRUD tugas harian, mingguan, dan bulanan, manajemen _role_ karyawan dan admin, fitur _report_ , serta pengingat), dan integrasi aplikasi dengan database MySQL. 

###### **Kendala apa yang ditemukan selama pembuatan aplikasi?** 

Jawaban: Menyelaraskan hak akses antara _role_ karyawan dan admin, menjaga konsistensi data tugas harian, mingguan, dan bulanan saat proses CRUD maupun pengiriman _report_ , serta memastikan koneksi database MySQL berjalan stabil. 

###### **Bagaimana cara mengatasi kendala tersebut?** 

Jawaban: Memisahkan alur navigasi dan validasi data per _role_ sejak tahap perancangan, menguji setiap fitur (autentikasi, CRUD, _report_ , dan pengingat) secara bertahap, serta memperbaiki _bug_ pada query maupun respon data. 

###### **Apa hubungan pengalaman PKL dengan project yang dibuat?** 

Jawaban: Pengalaman PKL melatih kedisiplinan kerja, alur komunikasi dan pemantauan tugas/progres operasional, serta kebiasaan menyusun sistem yang terstruktur dan rapi sesuai kebutuhan pengguna. 

###### **Apa pengembangan aplikasi yang ingin dilakukan selanjutnya?** 

Jawaban: Menambahkan notifikasi _push_ otomatis untuk pengingat tugas, fitur filter atau ekspor rekap _report_ , serta peningkatan keamanan autentikasi dan performa aplikasi. 

###### **4.3 Tanda Tangan** 

|**Peserta Didik**|**Guru Pembimbing**|**Pembimbing Industri (jika**<br>**diperlukan)**|
|---|---|---|
|(................................)|(................................)|(................................)|



LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 6 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

#### **BAB V. RUBRIK PENILAIAN PROJECT TUGAS AKHIR ANDROID** 

Penilaian dilakukan menggunakan skala 1–4 berdasarkan tujuh aspek kompetensi dengan bobot penilaian sebagai berikut. 

###### **5.1 Komponen Penilaian** 

|**No.**|**Aspek Penilaian**|**Indikator**|**Bobot**|
|---|---|---|---|
|1|Analisis Kebutuhan|Identifikasi masalah dan kebutuhanpengguna|10%|
|2|Desain Sistem|Flowchart,database,dan UI/UX|15%|
|3|Implementasi Coding|Strukturprogram,kualitas kode,dan fungsiprogram|25%|
|4|Fitur Aplikasi|Kelengkapan dan keberhasilan fitur|20%|
|5|Pengujian|Pengujian fungsi danperbaikan bug|15%|
|6|Dokumentasi|Laporan,screenshot,APK,dan source code|10%|
|7|Presentasi|Demonstrasi dan kemampuan menjawabpertanyaan|5%|
||TOTAL||100%|



###### **5.2 Deskripsi Skala Penilaian** 

|**Skor**|**Kategori**|**Deskripsi**|
|---|---|---|
|4|Sangat Baik|Mandiri,lengkap,berfungsi baik,dan berkualitas.|
|3|Baik|Memenuhi sebagian besar kriteria dengan baik.|
|2|Cukup|Memenuhi sebagian kriteria,tetapi masihperluperbaikan.|
|1|Kurang|Belum memenuhi kriteriayangditentukan.|



###### **5.3 Rubrik Penilaian Terperinci** 

|**Aspek**|**Skor 4**|**Skor 3**|**Skor 2**|**Skor 1**|
|---|---|---|---|---|
|Analisis|Sangat lengkap|Lengkap|Cukup|Kurang|
|Desain|Konsisten dan<br>profesional|Baik|Cukup|Tidak sesuai|
|Coding|Rapi, modular, dan<br>berfungsi|Baik dan berfungsi|Masih ada kesalahan|Tidak berjalan|
|Fitur|Lengkapdan inovatif|Lengkap|Sebagian|Tidak berfungsi|
|Pengujian|Sistematis dan<br>terdokumentasi|Baik|Terbatas|Tidak diuji|
|Dokumentasi|Sangat lengkap|Lengkap|Kuranglengkap|Tidak lengkap|
|Presentasi|Menguasai seluruh<br>materi|Menguasai sebagian<br>besar|Kurang menguasai|Tidak menguasai|



###### **5.4 Rumus Perhitungan Nilai Akhir** 

###### **Nilai Aspek = (Skor Perolehan ÷ 4) × Bobot** 

Nilai akhir merupakan jumlah seluruh nilai aspek. 

###### **5.5 Contoh Perhitungan Nilai** 

|**No.**|**Aspek**|**Skor**|**Bobot**||**Nilai**|
|---|---|---|---|---|---|
|1|Analisis|4|10%|10||
|2|Desain|3|15%|11,25||
|3|Coding|4|25%|25||
|4|Fitur|3|20%|15||
|5|Pengujian|3|15%|11,25||
|6|Dokumentasi|4|10%|10||
|7|Presentasi|4|5%|5||
||TOTAL||100%|87,50||



LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 7 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

**Nilai Akhir: 87,50 (Sangat Baik)** 

###### **5.6 Kriteria Ketuntasan** 

|**Rentang Nilai**|**Predikat**|**Keterangan**|
|---|---|---|
|90–100|Sangat Baik|Tuntas|
|80–89|Baik|Tuntas|
|75–79|Cukup|Tuntas|
|Di bawah 75|Perlu Bimbingan|Remedial/Perbaikan|



#### **BAB VI. PILIHAN PROJECT APLIKASI ANDROID** 

Peserta didik dapat memilih salah satu project berikut atau mengajukan ide aplikasi lain sesuai kebutuhan dan pengalaman PKL. 

|**No.**|**Judul Project**|**Fitur Utama**|
|---|---|---|
|1|Aplikasi Absensi Siswa|Login,absensi,rekapkehadiran,laporan|
|2|Aplikasi Kasir|Transaksi, produk,keranjang,laporan penjualan|
|3|Perpustakaan Digital|Katalog, peminjaman, pengembalian, pencarian|
|4|Aplikasi Pemesanan Makanan|Menu, pesanan, pembayaran,statuspesanan|
|5|Aplikasi Inventaris|Data barang,stok,barangmasuk dan keluar|
|6|Aplikasi Lowongan Kerja|Informasipekerjaan, profil,dan lamaran|



#### **BAB VII. LEMBAR PENILAIAN GURU PENGUJI** 

###### **7.1 Identitas Peserta Didik** 

|**Keterangan**|**Isian**|
|---|---|
|Nama Siswa|........................................................................|
|Kelas|XII PPLG|
|Judul Project|........................................................................|
|Tempat PKL|........................................................................|



###### **7.2 Tabel Penilaian** 

|**No.**|**Aspek Penilaian**|**Bobot**|**Skor(1–4)**|**Nilai**|
|---|---|---|---|---|
|1|Analisis Kebutuhan|10%|||
|2|Desain Sistem|15%|||
|3|Implementasi Coding|25%|||
|4|Fitur Aplikasi|20%|||
|5|Pengujian|15%|||
|6|Dokumentasi|10%|||
|7|Presentasi|5%|||
||TOTAL NILAI|100%|||



###### **7.3 Catatan Guru Penguji** 

###### **7.4 Keputusan Hasil Penilaian** 

☐ Tuntas 

☐ Perlu Perbaikan 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 8 

**SMK NEGERI 1 DEPOK KONSENTRASI KEAHLIAN PENGEMBANGAN PERANGKAT LUNAK DAN GIM (PPLG)** 

Tempat, Tanggal: ................................................................ 

Guru Penguji, 

(................................................) 

#### **BAB VIII. PELAKSANAAN PROJECT DI JURUSAN PPLG** 

Kegiatan Project Tugas Akhir dapat dilaksanakan sebagai program penguatan kompetensi peserta didik setelah menyelesaikan PKL. 

|**No.**|**Kegiatan**|**Deskripsi**|
|---|---|---|
|1|Pembekalan Project|Guru memberikanpanduan dan ketentuanproject.|
|2|Pengajuan Judul|Siswa mengajukanjudul dan rancangan aplikasi.|
|3|Pengembangan Project|Siswa mengembangkan aplikasi Android.|
|4|Monitoringdan Bimbingan|Guru memantau kemajuanproject.|
|5|Pengumpulan Hasil|Siswa menyerahkan APK,source code,dan laporan.|
|6|Uji Project dan Presentasi|Siswa mendemonstrasikan aplikasi di depanpenguji.|
|7|Pameran Karya PPLG|Aplikasi terbaik ditampilkan dalampameran karya siswa.|



#### **PENUTUP** 

Project Tugas Akhir Aplikasi Android diharapkan dapat menjadi sarana bagi peserta didik kelas XII PPLG untuk mengembangkan kreativitas, kemampuan pemrograman, kemampuan pemecahan masalah, dan kesiapan menghadapi dunia kerja maupun industri teknologi digital. 

Setiap peserta didik diharapkan menghasilkan aplikasi yang dapat dijalankan, memiliki fitur yang berfungsi, serta dapat dipertanggungjawabkan melalui demonstrasi dan presentasi. 

###### **ONEDEX HIBER ( HEBAT,INOVATIF,REPONSIF)** 

LKPD PROJECT TUGAS AKHIR APLIKASI ANDROID | KELAS XII PPLG | Halaman 9 

