## Bagian 1: Analisis Awal & Membaca Diagram

Jawablah pertanyaan-pertanyaan berikut dalam file `jawaban.md`. Fokus utama bagian ini adalah untuk memperdalam pemahaman Anda dalam membaca dan menginterpretasikan **Class Diagram** serta menghubungkannya dengan implementasi kode.

1.  **Analisis Kode:** Perhatikan kode `PasswordReminder` yang terikat pada `MySQLConnection`.
    - Apa yang akan terjadi pada kelas `PasswordReminder` jika method `connect` di `MySQLConnection` diubah parameternya menjadi `connect(String user, String pass)`? Di baris kode mana masalah akan muncul?
    *Jawaban:*
    Jika connect diubah menjadi connect(String user, String pass), maka di kelas MySQLConnection, method: *void connect(String connectionInfo)* diubah menjadi: *void connect(String user, String pass)*, lalu kelas PasswordReminder akan error di baris: *dbConnection.connect("jdbc:mysql://localhost/prod_db");* Karena method sekarang memerlukan dua parameter, sedangkan di kode tersebut hanya diberikan satu argumen

    - Apa yang akan terjadi pada kelas `PasswordReminder` jika method `executeQuery` di `MySQLConnection` diubah agar mengembalikan `String[]` (sebuah array) dan bukan `List<String>`? Perubahan apa yang harus Anda lakukan di `PasswordReminder` untuk menyesuaikannya?
    *Jawaban:*
    Jika executeQuery mengembalikan String[] bukan List<String>, maka executeQuery diubah dari: *List<String> executeQuery(String query)* menjadi: *String[] executeQuery(String query)* lalu baris di PasswordReminder: *List<String> usersToRemind = dbConnection.executeQuery("SELECT email FROM users WHERE reminder_due = true");* akan error karena tipe data kembalian tidak cocok (List<String> ≠ String[]). Untuk menyesuaikannya, ubah menjadi:
    *String[] usersToRemind = dbConnection.executeQuery("SELECT email FROM users WHERE reminder_due = true");*
    *System.out.println("Found " + usersToRemind.length + " users to remind.");*
    *for (String userEmail : usersToRemind) {*
        *System.out.println("Sending reminder to: " + userEmail);*
    *}*

2.  **Analisis Diagram:** Perhatikan **Class Diagram "Sebelum Refactoring"**.
    - Garis panah pada diagram menunjukkan bahwa `PasswordReminder` memiliki dependensi kaku ke `MySQLConnection`. Baris kode manakah di dalam kelas `PasswordReminder` yang paling bertanggung jawab atas terciptanya garis dependensi ini?
    *Jawaban:*
    Pada baris kode penyebab dependensi kaku: *MySQLConnection dbConnection = new MySQLConnection();* Jadi baris ini membuat PasswordReminder tergantung langsung pada kelas konkret MySQLConnection. Akibatnya, diagram kelas menampilkan panah dependensi dari PasswordReminder ke MySQLConnection.

    - Jelaskan mengapa dependensi ini membuat `PasswordReminder` sangat sulit diuji secara terpisah (misalnya untuk *unit testing*) tanpa harus menyediakan database MySQL yang aktif.
    *Jawaban:*
    Karena PasswordReminder secara langsung membuat dan menggunakan MySQLConnection, maka:
    1. Kelas ini harus memiliki koneksi MySQL aktif untuk dijalankan.
    2. Tidak bisa dilakukan unit testing terisolasi, karena tidak ada cara mengganti koneksi dengan versi mock atau fake.
    3. Ketika database MySQL mati, pengujian PasswordReminder juga gagal, padahal yang diuji hanyalah logika pengingat, bukan koneksi database.
    4. Dengan kata lain, tight coupling ini membuat PasswordReminder sulit diuji, dipelihara, dan diubah.


### Eksplorasi Tambahan (Opsional)

Untuk memperdalam pemahaman Anda, coba tantangan dan pertanyaan reflektif berikut. Jawablah pertanyaan dalam `jawaban.md` Anda.

**Bagian A: Implementasi & Penggunaan Koneksi "Simulasi"**

1.  **Buat Koneksi "Simulasi":** Selain `MySQLConnection` dan `PostgreSQLConnection`, buatlah satu lagi kelas yang mengimplementasikan `DBConnectionInterface` bernama    `SimulatedConnection`. Method `connect()` di dalam kelas ini tidak perlu terhubung ke database sungguhan, cukup mencetak pesan seperti `"SimulatedConnection: Simulasi koneksi untuk development."` dan method `executeQuery()` bisa mengembalikan `Arrays.asList("simulated_user1@example.com")`. Pastikan semua method `DBConnectionInterface` diimplementasikan.
2.  **Gunakan Koneksi "Simulasi":** Coba jalankan `PasswordReminder` dengan menyuntikkan objek `SimulatedConnection` Anda di method `main`.
3.  **Jelaskan Kegunaannya:** Menurut Anda, dalam situasi apa memiliki kelas "koneksi simulasi" seperti `SimulatedConnection` ini bisa sangat berguna selama proses pengembangan perangkat lunak?
*Jawaban:*
Kelas SimulatedConnection berguna saat pengujian atau pengembangan awal, karena memungkinkan developer menjalankan dan menguji logika program tanpa perlu koneksi ke database asli. Dengan begitu, pengujian jadi lebih cepat, aman, dan tidak bergantung pada server database nyata.

**Bagian B: Refleksi Kritis terhadap Desain**

Perhatikan method `sendReminders` di kelas `PasswordReminder` yang sudah di-refactor. Di dalamnya, kita masih menulis kode `dbConnection.connect("jdbc:mysql://localhost/prod_db");`.

1.  Meskipun `PasswordReminder` sekarang sudah tidak terikat pada kelas `MySQLConnection`, ia masih memiliki "pengetahuan" tentang `connection string` yang spesifik untuk MySQL. Menurut Anda, apakah ini masih bisa dianggap sebagai sebuah masalah atau "bau kode" (*code smell*) dalam desain kita? Jelaskan argumen Anda.
*Jawaban:*
Menurut saya, karena PasswordReminder tidak tahu sama sekali tentang detail koneksi, kita bisa menggunakan pendekatan Inversion of Control atau Dependency Injection lebih lengkap

2.  Tanpa perlu menulis kode, dapatkan Anda membayangkan sebuah cara atau strategi agar kelas `PasswordReminder` sama sekali tidak perlu tahu tentang detail `connectionString`? Jelaskan idenya secara konseptual.
*Jawaban:*
Menggunakan dependency injection sepenuhnya dengan menyuntikkan koneksi dan connectionString dari luar, atau gunakan konfigurasi eksternal/IoC container agar kelas ini benar-benar lepas dari detail teknis koneksi

**Langkah 6: Jawab Pertanyaan Refleksi**
Dalam file `jawaban.md` Anda, jawablah pertanyaan-pertanyaan berikut:

2.  Perhatikan *constructor* baru pada kelas `PasswordReminder`. Apa keuntungan utama dari memberikan objek dependensi (seperti `MySQLConnection`) melalui *constructor* dibandingkan membiarkan `PasswordReminder` membuatnya sendiri?
*Jawaban:*
Memberikan objek dependensi lewat constructor membuat kelas lebih fleksibel, mudah diuji, dan tidak bergantung pada implementasi tertentu. Maka PasswordReminder bisa menggunakan koneksi apa pun (MySQL, PostgreSQL, Simulated) tanpa harus mengubah kodenya sendiri

3.  **Kaitkan dengan Class Diagram:** Perhatikan kembali **Class Diagram "Sesudah Refactoring"**. Jelaskan bagaimana hasil eksekusi kode di `main` method (Langkah 5) membuktikan bahwa `PasswordReminder` sekarang bergantung pada `DBConnectionInterface` dan bukan pada implementasi konkret (`MySQLConnection` atau `PostgreSQLConnection`). Fokus pada bagaimana panah dependensi pada diagram tercermin dalam fleksibilitas kode yang Anda amati.
*Jawaban:*
Pada Class Diagram "Sesudah Refactoring", PasswordReminder hanya bergantung pada DBConnectionInterface, bukan pada kelas konkret. Jadi terbukti di main, sebab bisa menyuntikkan MySQLConnection, PostgreSQLConnection, atau SimulatedConnection tanpa mengubah isi PasswordReminder