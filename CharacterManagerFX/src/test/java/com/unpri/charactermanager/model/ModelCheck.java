
package com.unpri.charactermanager.model;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("=== MODEL CHECK ===");

        int passed = 0;
        int total = 16;

        // 1. Karakter valid
        Character hero = new Character(
            "Arjuna", CharacterType.WARRIOR, 5
        );

        if (hero.getName().equals("Arjuna")) {
            passed++;
            System.out.println("1. Karakter valid: PASS");
        } else {
            System.out.println("1. Karakter valid: FAIL");
        }

        // 2. Nama kosong
        try {
            new Character("", CharacterType.WARRIOR, 5);
            System.out.println("2. Nama kosong: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("2. Nama kosong: PASS");
        }

        // 3. Nama tepat 20 karakter
        try {
            new Character(
                "ABCDEFGHIJKLMNOPQRST", CharacterType.WARRIOR, 5
            );
            passed++;
            System.out.println("3. Nama 20 karakter: PASS");
        } catch (IllegalArgumentException e) {
            System.out.println("3. Nama 20 karakter: FAIL");
        }

        // 4. Nama melebihi 20 karakter
        try {
            new Character(
                "ABCDEFGHIJKLMNOPQRSTU", CharacterType.WARRIOR, 5
            );
            System.out.println("4. Nama 21 karakter: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("4. Nama 21 karakter: PASS");
        }

        // 5. Level di bawah batas
        try {
            new Character("TestLevel", CharacterType.WARRIOR, 0);
            System.out.println("5. Level 0: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("5. Level 0: PASS");
        }

        // 6. Level di atas batas
        try {
            new Character("TestLevel2", CharacterType.WARRIOR, 100);
            System.out.println("6. Level 100: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("6. Level 100: PASS");
        }

        // 7. Nama duplikat
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(hero);

        Character duplicate = new Character(
            "arjuna", CharacterType.WARRIOR, 3
        );

        if (!manager.addCharacter(duplicate)) {
            passed++;
            System.out.println("7. Nama duplikat: PASS");
        } else {
            System.out.println("7. Nama duplikat: FAIL");
        }

        // 8. Rata-rata saat kosong
        CharacterManager emptyManager = new CharacterManager();

        if (emptyManager.getAverageLevel() == 0.0) {
            passed++;
            System.out.println("8. Rata-rata kosong: PASS");
        } else {
            System.out.println("8. Rata-rata kosong: FAIL");
        }

        // 9. MAGE level di atas 60
        try {
            new Character("Merlin", CharacterType.MAGE, 61);
            System.out.println("9. Batas level MAGE: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("9. Batas level MAGE: PASS");
        }

        // 10. Mana negatif
        try {
            hero.setMana(-1);
            System.out.println("10. Mana negatif: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("10. Mana negatif: PASS");
        }

        // 11. Pencarian nama dengan huruf besar dan spasi
        if (manager.findByName("  ARJUNA  ") != null) {
            passed++;
            System.out.println("11. Pencarian nama dengan spasi: PASS");
        } else {
            System.out.println("11. Pencarian nama dengan spasi: FAIL");
        }

        // 12. Menghitung jumlah karakter
        Character gandalf = new Character(
            "Gandalf", CharacterType.MAGE, 10
        );
        manager.addCharacter(gandalf);

        if (manager.getTotal() == 2) {
            passed++;
            System.out.println("12. Total karakter: PASS");
        } else {
            System.out.println("12. Total karakter: FAIL");
        }

        // 13. Menghitung rata-rata level
        if (manager.getAverageLevel() == 7.5) {
            passed++;
            System.out.println("13. Rata-rata level: PASS");
        } else {
            System.out.println("13. Rata-rata level: FAIL");
        }

        // 14. Menghapus karakter
        if (manager.remove("Arjuna") && manager.getTotal() == 1) {
            passed++;
            System.out.println("14. Hapus karakter: PASS");
        } else {
            System.out.println("14. Hapus karakter: FAIL");
        }

        // 15. Menolak karakter null
        if (!manager.add(null)) {
            passed++;
            System.out.println("15. Menolak karakter null: PASS");
        } else {
            System.out.println("15. Menolak karakter null: FAIL");
        }

        // 16. Pencarian menggunakan nama null
        if (manager.findByName(null) == null) {
            passed++;
            System.out.println("16. Pencarian nama null: PASS");
        } else {
            System.out.println("16. Pencarian nama null: FAIL");
        }

        System.out.println("-------------------");
        System.out.println("HASIL: " + passed + "/" + total + " PASS");
        System.out.println("===================");
    }
}
