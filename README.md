
## a. Penjelasan Program

Program ini adalah solver untuk game Queens. Program dirancang dengan GUI menggunakan JavaFX

### Deskripsi:
- **Tujuan Queens game**: Menempatkan N ratu di papan catur NxN sedemikian rupa sehingga tidak ada dua ratu yang saling serang.
- **Aturan**: 
  - Ratu tidak boleh berada di kolom yang sama
  - Ratu tidak boleh berdekatan (dalam 8 ubin sekitar ratu lain)
  - Ratu tidak boleh berada di zona warna yang sama

Papan dibagi menjadi beberapa zona yang ditandai dengan huruf berbeda.

### Fitur Utama:
- Interface GUI yang user-friendly
- Load konfigurasi dari file `.txt`
- Visual representation dengan warna berbeda untuk setiap zona
- Real-time display solusi dengan counter langkah dan waktu
- Export solusi sebagai gambar PNG
- Simpan solusi sebagai file text

---

## b. Requirement Program dan Instalasi

### Requirement:
1. **Java Development Kit (JDK)**
   - Minimal: Java 11
   - Recommended: Java 17 atau lebih baru
   - Download dari: https://www.oracle.com/java/technologies/downloads/

2. **JavaFX SDK**
   - Minimal: JavaFX 11
   - Recommended: JavaFX 17 atau lebih baru
   - Download dari: https://gluonhq.com/products/javafx/

### Instalasi:

#### Windows:
1. **Install JDK:**
   - Download JDK dari Oracle
   - Jalankan installer dan ikuti petunjuk
   - Set environment variable `JAVA_HOME` ke path instalasi JDK
   - Tambahkan `%JAVA_HOME%\bin` ke PATH

2. **Setup JavaFX:**
   - Download JavaFX SDK dari Gluon
   - Extract ke folder, misal: `C:\javafx-sdk-17`
   - Catat path tersebut untuk digunakan saat kompilasi

#### Linux/macOS:
```bash
sudo apt update
sudo apt install default-jdk

```

---

## c. Cara Mengkompilasi Program

#### Windows:
```bash
cd /path/to/Tucil1
javac --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.controls,javafx.fxml,javafx.swing -d bin src/application/Queens.java
```

#### Linux/macOS:
```bash
cd ~/path/to/Tucil1
javac --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.controls,javafx.fxml,javafx.swing -d bin src/application/Queens.java
```

---

## d. Cara Menjalankan dan Menggunakan Program

### Menjalankan Program:

**Windows:**
```bash
cd ~/path/to/Tucil1/
java --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.controls,javafx.fxml,javafx.swing -jar bin/Tucil1.jar
```

**Linux/macOS:**
```bash
cd ~/path/to/Tucil1/
java --module-path %PATH_TO_FX% --add-modules javafx.controls,javafx.controls,javafx.fxml,javafx.swing -jar bin/Tucil1.jar
```

### Menggunakan Program:

#### 1. **Load Konfigurasi:**
   - Klik tombol "Load .txt"
   - Pilih file konfigurasi (format: NxN grid dengan huruf yang merepresentasikan zona)
   - Contoh format file `config.txt`:
     ```
     AABBB
     AACCC
     DDDCC
     DEEFF
     EEFFF
     ```
   - Program akan secara otomatis mulai mencari solusi

#### 2. **Visualisasi:**
   - Papan akan ditampilkan dengan warna berbeda untuk setiap zona
   - Ratu ("Q") akan ditampilkan secara real-time saat pencarian
   - Status, jumlah langkah, dan waktu akan diperbarui setiap 100ms

#### 3. **Output:**
   - **Jika solusi ditemukan:**
     - Status akan berubah menjadi "Solution found!"
     - File `solution.txt` akan dibuat otomatis di folder project
     - File berisi representasi solusi dengan '#' untuk posisi ratu

#### 4. **Menyimpan Gambar:**
   - Setelah solusi ditemukan, klik "Save as image"
   - Pilih lokasi dan nama file
   - Solusi akan disimpan sebagai gambar PNG

#### 5. **Jika Tidak Ada Solusi:**
   - Status akan berubah menjadi "No solution found"
   - Total waktu komputasi akan ditampilkan


**Author**: Billy Ontoseno Irawan (13524121)
