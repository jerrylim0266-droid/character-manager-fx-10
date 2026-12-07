package com.unpri.charactermanager.view;

import java.util.Locale;
import java.util.Objects;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private VBox characterCardsContainer;

    @FXML
    private Label statusLabel;

    @FXML
    private Label averageLevelLabel;

    private CharacterManager manager;

    // Inisialisasi komponen
    public void initialize() {

        typeComboBox.getItems().setAll(CharacterType.values());

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1, 99, 1
                )
        );
    }

    // Menghubungkan Controller dengan Model
    public void setManager(CharacterManager manager) {

        this.manager = Objects.requireNonNull(
                manager, "manager"
        );

        refreshList();
    }

    // Menyimpan karakter
    public void handleSave() {

        CharacterManager currentManager = requireManager();

        CharacterType type = typeComboBox.getValue();

        if (type == null) {
            statusLabel.setText(
                    "Pilih tipe karakter terlebih dahulu."
            );
            return;
        }

        try {

            Character character = new Character(
                    nameField.getText(),
                    type,
                    levelSpinner.getValue()
            );

            if (!currentManager.add(character)) {

                statusLabel.setText(
                        "Nama karakter sudah digunakan."
                );

                return;
            }

            refreshList();
            clearForm();

            statusLabel.setText(
                    "Karakter berhasil disimpan."
            );

        } catch (IllegalArgumentException exception) {

            statusLabel.setText(
                    exception.getMessage()
            );
        }
    }

    // Mereset formulir
    public void handleReset() {

        clearForm();

        statusLabel.setText(
                "Formulir telah direset."
        );
    }

    // Memperbarui daftar karakter
    public void refreshList() {

        CharacterManager currentManager = requireManager();

        characterCardsContainer.getChildren().clear();

        // Menggunakan method sesuai kontrak dosen
        for (Character character :
                currentManager.getAllCharacter()) {

            Label nameLabel = new Label(
                    character.getName()
            );

            nameLabel.setStyle(
                    "-fx-font-size: 16px; -fx-font-weight: bold;"
            );

            Label detailsLabel = new Label(
                    character.getType()
                    + " | Level "
                    + character.getLevel()
            );

            VBox card = new VBox(
                    6,
                    nameLabel,
                    detailsLabel
            );

            card.setPadding(new Insets(12));

            card.setStyle(
                    "-fx-background-color: white; "
                    + "-fx-border-color: #DCE1E5; "
                    + "-fx-border-radius: 6; "
                    + "-fx-background-radius: 6;"
            );

            characterCardsContainer.getChildren().add(card);
        }

        // Jika belum ada karakter
        if (currentManager.getTotal() == 0) {

            characterCardsContainer.getChildren().add(
                    new Label("Belum ada karakter.")
            );
        }

        // Memperbarui rata-rata level
        averageLevelLabel.setText(
                String.format(
                        Locale.ROOT,
                        "%.2f",
                        currentManager.getAverageLevel()
                )
        );

        // Memperbarui status jumlah karakter
        statusLabel.setText(
                "Jumlah karakter: "
                + currentManager.getTotal()
        );
    }

    // Membersihkan formulir
    private void clearForm() {

        nameField.clear();

        typeComboBox.getSelectionModel().clearSelection();

        levelSpinner.getValueFactory().setValue(1);
    }

    // Memastikan Model sudah terhubung
    private CharacterManager requireManager() {

        if (manager == null) {

            throw new IllegalStateException(
                    "CharacterManager belum dipasang."
            );
        }

        return manager;
    }
}