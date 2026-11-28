
package com.unpri.charactermanager.model;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("=== MODEL CHECK ===");

        int passed = 0;
        int total = 12;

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

        // 3. Level di bawah batas
        try {
            new Character("TestLevel", CharacterType.WARRIOR, 0);
            System.out.println("3. Level 0: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("3. Level 0: PASS");
        }

        // 4. Level di atas batas
        try {
            new Character("TestLevel2", CharacterType.WARRIOR, 100);
            System.out.println("4. Level 100: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("4. Level 100: PASS");
        }

        // 5. Nama duplikat
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(hero);

        Character duplicate = new Character(
            "arjuna", CharacterType.WARRIOR, 3
        );

        if (!manager.addCharacter(duplicate)) {
            passed++;
            System.out.println("5. Nama duplikat: PASS");
        } else {
            System.out.println("5. Nama duplikat: FAIL");
        }

        // 6. Rata-rata saat kosong
        CharacterManager emptyManager = new CharacterManager();

        if (emptyManager.getAverageLevel() == 0.0) {
            passed++;
            System.out.println("6. Rata-rata kosong: PASS");
        } else {
            System.out.println("6. Rata-rata kosong: FAIL");
        }

        // 7. MAGE level di atas 60
        try {
            new Character("Merlin", CharacterType.MAGE, 61);
            System.out.println("7. Batas level MAGE: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("7. Batas level MAGE: PASS");
        }

        // 8. Mana negatif
        try {
            hero.setMana(-1);
            System.out.println("8. Mana negatif: FAIL");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("8. Mana negatif: PASS");
        }

        // 9. Pencarian nama tanpa membedakan huruf
        if (manager.findByName("ARJUNA") != null) {
            passed++;
            System.out.println("9. Pencarian karakter: PASS");
        } else {
            System.out.println("9. Pencarian karakter: FAIL");
        }

        // 10. Menghitung jumlah karakter
        Character gandalf = new Character(
            "Gandalf", CharacterType.MAGE, 10
        );
        manager.addCharacter(gandalf);

        if (manager.getTotal() == 2) {
            passed++;
            System.out.println("10. Total karakter: PASS");
        } else {
            System.out.println("10. Total karakter: FAIL");
        }

        // 11. Menghitung rata-rata level
        if (manager.getAverageLevel() == 7.5) {
            passed++;
            System.out.println("11. Rata-rata level: PASS");
        } else {
            System.out.println("11. Rata-rata level: FAIL");
        }

        // 12. Menghapus karakter
        if (manager.remove("Arjuna") && manager.getTotal() == 1) {
            passed++;
            System.out.println("12. Hapus karakter: PASS");
        } else {
            System.out.println("12. Hapus karakter: FAIL");
        }

        System.out.println("-------------------");
        System.out.println("HASIL: " + passed + "/" + total + " PASS");
        System.out.println("===================");
    }
}
