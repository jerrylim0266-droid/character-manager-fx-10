# Character Manager FX v0.7 — Kelompok [kelompok 10]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran
| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| [Priscilla Chyntia Simanullang ] | [ 253303621212] | Model Manager      | [username] | feature/model |
| [Santa Mariani Elisabeth Simangunsong] | [253303621241] | View Manager       | [username] | feature/view |
| [Jerry Lim] | [253303621237] | Controller Manager | [username] | feature/controller |

## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
    git clone [url-repo]
    cd [nama-repo]
    mvn javafx:run

## Struktur Project
    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot
![Aplikasi kosong](docs/01-kosong.png)
![Aplikasi berisi data](docs/02-data.png)
![Pesan error validasi](docs/03-error.png)
![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih
Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: (kosong)

## Tabel Uji
| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|----|-------|------------------|-------------|------------------------|
| 1  | Nama kosong   | Pesan "Nama wajib diisi" | [isi] | Model / Controller |
| 2  | Level 0       | Pesan level tidak valid  | [isi] | [isi] |
| ...| ...           | ...                      | ...   | ...   |
| 10 | [kasus sendiri] | [isi]                  | [isi] | [isi] |

## Kolaborasi Git
- Merge strategy: [Squash and merge / Merge commit]
- Pull Request yang sudah merged:
  - [PR #1 judul](url)
  - [PR #2 judul](url)
  - [PR #3 judul](url)

## Pembagian Kerja 
~ Model Manager bertanggung jawab pada Character.java, CharacterManager.java, CharacterType.java, dan ModelCheck.java.
~ View Manager bertanggung jawab pada CharacterView.fxml serta desain antarmuka menggunakan Scene Builder.
~ Controller Manager bertanggung jawab pada pom.xml, CharacterManagerApp.java, CharacterController.java, integrasi MVC, serta konfigurasi JavaFX dan Maven.

## Analisis Individu (Google Docs, Bagian E di AP22)
- [Priscilla Chyntia Simanullang]: [link]
- [Santa Mariani Elisabeth Simangunsong]: [link]
- [jerry lim]: [link]