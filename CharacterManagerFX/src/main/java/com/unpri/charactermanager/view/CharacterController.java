package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;
import javafx.geometry.Insets;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.Locale;
import java.util.Objects;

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

    public void initialize() {
        typeComboBox.getItems().setAll(CharacterType.values());
        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99, 1));
    }

    public void setManager(CharacterManager manager) {
        this.manager = Objects.requireNonNull(manager, "manager");
        refreshList();
    }

    public void handleSave() {
        CharacterManager currentManager = requireManager();
        CharacterType type = typeComboBox.getValue();
        if (type == null) {
            statusLabel.setText("Pilih tipe karakter terlebih dahulu.");
            return;
        }

        try {
            Character character = new Character(
                    nameField.getText(),
                    type,
                    levelSpinner.getValue());
            if (!currentManager.add(character)) {
                statusLabel.setText("Nama karakter sudah digunakan.");
                return;
            }

            refreshList();
            clearForm();
            statusLabel.setText("Karakter berhasil disimpan.");
        } catch (IllegalArgumentException exception) {
            statusLabel.setText(exception.getMessage());
        }
    }

    public void handleReset() {
        clearForm();
        statusLabel.setText("Formulir telah direset.");
    }

    public void refreshList() {
        CharacterManager currentManager = requireManager();
        characterCardsContainer.getChildren().clear();

        for (Character character : currentManager.getAll()) {
            Label nameLabel = new Label(character.getName());
            nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            Label detailsLabel = new Label(
                    character.getType() + " | Level " + character.getLevel());

            VBox card = new VBox(6, nameLabel, detailsLabel);
            card.setPadding(new Insets(12));
            card.setStyle(
                    "-fx-background-color: white; -fx-border-color: #DCE1E5; "
                            + "-fx-border-radius: 6; -fx-background-radius: 6;");
            characterCardsContainer.getChildren().add(card);
        }

        if (currentManager.getTotal() == 0) {
            characterCardsContainer.getChildren().add(
                    new Label("Belum ada karakter."));
        }

        averageLevelLabel.setText(
                String.format(Locale.ROOT, "%.2f", currentManager.getAverageLevel()));
        statusLabel.setText("Jumlah karakter: " + currentManager.getTotal());
    }

    private void clearForm() {
        nameField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        levelSpinner.getValueFactory().setValue(1);
    }

    private CharacterManager requireManager() {
        if (manager == null) {
            throw new IllegalStateException("CharacterManager belum dipasang.");
        }
        return manager;
    }
}