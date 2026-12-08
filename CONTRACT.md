# CONTRACT — Character Manager v0.7

## 1. Model (milik: Priscilla Chyntia Simanullang)
Package: com.unpri.charactermanager.model

| Class            | Anggota yang dipakai Controller                          |
|------------------|----------------------------------------------------------|
| Character        | `new Character(name, type, level)`; melempar `IllegalArgumentException` jika nama kosong, lebih dari 20 karakter, tipe null, level di luar 1-99, atau MAGE memiliki level di atas 60 |
|                  | `getName()`, `getType()`, `getLevel()`                   |
|                  | `getHitPoints()`, `getAttackPower()` untuk perbandingan statistik |
| CharacterType    | Enum: `WARRIOR`, `MAGE`, `ARCHER`, `HEALER`             |
| CharacterManager | `boolean add(Character)` (false jika null atau nama sudah digunakan; nama dibandingkan tanpa membedakan huruf besar/kecil) |
|                  | `List<Character> getAllCharacter()` (mengembalikan salinan daftar) |
|                  | `int getTotal()`                                         |
|                  | `double getAverageLevel()` (0.0 jika daftar kosong)     |

Kebutuhan Controller -> method Model (hanya ini yang dipakai):
| Kebutuhan                    | Method                              |
|------------------------------|-------------------------------------|
| Tolak nama dobel             | add(character) (false jika nama sudah digunakan) |
| Buat karakter dari input     | new Character(name, type, level)    |
| Simpan                       | add(character)                      |
| Gambar kartu                 | getAllCharacter() + getName(), getType(), getLevel() |
| Bandingkan statistik         | getLevel(), getHitPoints(), getAttackPower() |
| Bar status: jumlah           | getTotal()                           |
| Bar status: rata-rata level  | getAverageLevel()                   |

Aturan: model TIDAK mengimpor javafx.* maupun javax.swing.*.

## 2. View / FXML (milik: Santa Mariani Elisabeth Simangungsong)
Berkas: src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml
fx:controller = com.unpri.charactermanager.view.CharacterController

| fx:id                    | Tipe node | Fungsi                                      |
|--------------------------|-----------|---------------------------------------------|
| nameField                | TextField | Input nama; `onAction = #handleSave`        |
| typeComboBox             | ComboBox  | Pilihan `CharacterType`                     |
| levelSpinner             | Spinner   | Input level 1-99                            |
| characterCardsContainer  | VBox      | Wadah kartu karakter                        |
| statusLabel              | Label     | Pesan validasi/sukses/reset dan jumlah karakter |
| averageLevelLabel        | Label     | Rata-rata level dengan dua angka desimal   |

| Tombol        | fx:id      | onAction       |
|---------------|------------|----------------|
| Simpan        | saveButton | #handleSave    |
| Reset         | resetButton| #handleReset   |

## 3. Controller (milik: Jerry Lim)
Class: com.unpri.charactermanager.view.CharacterController

| Method                           | Keterangan                                   |
|----------------------------------|----------------------------------------------|
| initialize()                     | Mengisi `typeComboBox`, mengatur level Spinner ke 1-99, dan membuat panel perbandingan secara programatis |
| setManager(CharacterManager)     | Memasang Model dan memanggil `refreshList()` |
| handleSave()                     | Memvalidasi tipe, membuat karakter, menyimpan melalui Model, lalu memperbarui tampilan dan mengosongkan formulir jika berhasil |
| handleReset()                    | Mengosongkan formulir dan menampilkan pesan reset |
| handleCompare()                  | Membandingkan level, HP, dan attack power dari dua karakter berbeda |
| refreshList()                    | Memperbarui pilihan perbandingan, membangun ulang kartu karakter, dan memperbarui jumlah serta rata-rata level |

## 4. Aturan Perubahan
- Mengubah nama fx:id / method WAJIB lewat PR yang di-approve ketiga anggota.
- PR yang mengubah kontrak diberi label "contract".

