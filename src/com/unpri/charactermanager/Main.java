package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.view.MainWindow;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterManager manager = new CharacterManager();

            // Ubah menjadi 3 untuk screenshot sebelum
            // Ubah menjadi 5 untuk screenshot sesudah
            int jumlahKarakter = 5;

            manager.addCharacter(
                new Character("Arjun", CharacterType.WARRIOR, 3, 20)
            );

            manager.addCharacter(
                new Character("Merlin", CharacterType.MAGE, 5, 100)
            );

            manager.addCharacter(
                new Character("Athena", CharacterType.ARCHER, 4, 50)
            );

            if (jumlahKarakter >= 4) {
                manager.addCharacter(
                    new Character("Gandalf", CharacterType.MAGE, 7, 150)
                );
            }

            if (jumlahKarakter >= 5) {
                manager.addCharacter(
                    new Character("Bima", CharacterType.WARRIOR, 8, 40)
                );
            }

            new MainWindow(manager);
        });
    }
}