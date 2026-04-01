## 📝 Reflection (CRUD API Petstore)

### 1. Pengalaman Menjalankan *automation* CRUD
buat CRUD proses dimulai dengan **POST** untuk membuat data (misal ID 12); jika tahap ini gagal, maka proses **GET** (memanggil data), **PUT** (update nama), hingga **DELETE** otomatis akan ikut gagal karena objek datanya tidak ditemukan di server.

Kendala utama yang dihadapi adalah error **415 Unsupported Media Type** saat pembaruan data, yang disebabkan karena lupa mengubah format *body* dari *text* ke **JSON**. Selain itu, sempat muncul **NullPointerException** saat mencoba menghapus ID yang sebenarnya sudah terhapus pada percobaan sebelumnya.

### 2. Pemahaman Tentang API Testing & Validasi Data
Pemahaman terpenting yang diperoleh adalah bahwa API merupakan komponen inti sistem; jika API bermasalah (seperti error 500), maka seluruh aplikasi akan menjadi tidak stabil. Pengujian API bukan sekadar mengejar status **200 OK**, melainkan menjaga **Integritas Data** agar informasi yang diproses benar-benar valid.

Peran pengujian sangat krusial untuk memastikan sistem dapat dipercaya. Sebagai contoh, setelah melakukan **DELETE**, kita tidak boleh langsung percaya pada respon sukses dari server. Harus dilakukan validasi berlapis melalui **GET** untuk memastikan statusnya benar-benar **404 Not Found**. Dengan cara ini, kita bisa menjamin bahwa data yang disajikan sistem kepada pengguna sudah akurat dan tidak ada data residu yang tertinggal.