# ToDoList-be (PHP Native + MySQL)

## Cara Menjalankan Backend
1. Buka **phpMyAdmin** (atau MySQL CLI) lalu import file `database/schema.sql`.
2. Sesuaikan konfigurasi database di `config/database.php` jika username/password MySQL berbeda (default: `root` tanpa password, host `127.0.0.1`, database `todolist_db`).
3. Jalankan PHP built-in server dari folder `ToDoList-be`:
   ```bash
   php -S 0.0.0.0:8000
   ```
   *(Atau pindahkan folder `ToDoList-be` ke `htdocs` XAMPP/Laragon dan sesuaikan `BASE_URL` di `ToDoList-fe/app/src/main/java/com/example/todolist/api/ApiClient.java`)*

## Akun Seeder Default
- **Admin**: `admin@sanfai.com` | Password: `password`
- **User (Karyawan)**: `karyawan@sanfai.com` | Password: `password`
