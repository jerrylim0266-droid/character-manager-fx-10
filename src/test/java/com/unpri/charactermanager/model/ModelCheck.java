
package com.unpri.charactermanager.model;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("=== MODEL CHECK ===");

        // 1. Menguji karakter valid
        Character hero = new Character(
            "Arjuna",
            CharacterType.WARRIOR,
            5
        );

        System.out.println("1. Karakter valid: " + hero.getName());

        // 2. Menguji nama kosong
        try {
            new Character("", CharacterType.WARRIOR, 5);
            System.out.println("2. Nama kosong: GAGAL");
        } catch (IllegalArgumentException e) {
            System.out.println("2. Nama kosong: PASS");
        }

        // 3. Menguji level 0
        try {
            new Character("TestLevel", CharacterType.WARRIOR, 0);
            System.out.println("3. Level 0: GAGAL");
        } catch (IllegalArgumentException e) {
            System.out.println("3. Level 0: PASS");
        }

        // 4. Menguji level 100
        try {
            new Character("TestLevel2", CharacterType.WARRIOR, 100);
            System.out.println("4. Level 100: GAGAL");
        } catch (IllegalArgumentException e) {
            System.out.println("4. Level 100: PASS");
        }

        // 5. Menguji nama duplikat
        CharacterManager manager = new CharacterManager();

        manager.addCharacter(hero);

        Character duplicate = new Character(
            "arjuna",
            CharacterType.WARRIOR,
            3
        );

        boolean result = manager.addCharacter(duplicate);

        System.out.println("5. Nama duplikat: "
            + (result ? "GAGAL" : "PASS"));

        // 6. Menguji rata-rata level saat kosong
        CharacterManager emptyManager = new CharacterManager();

        System.out.println("6. Rata-rata saat kosong: "
            + (emptyManager.getAverageLevel() == 0.0
            ? "PASS" : "GAGAL"));

        System.out.println("===================");
        System.out.println("MODEL CHECK SELESAI");
    }
}
