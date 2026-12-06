package com.unpri.charactermanager.view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<?> typeCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label avgLevelLabel;

    public void initialize() {

    }

    public void setManager(Object manager) {

    }

    public void handleSave() {

    }

    public void handleReset() {

    }

    public void refreshList() {

    }
}