/*
* File: MainController.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.io.IOException;
import java.util.Comparator;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.StackPane;

public class MainController {

    private static final PseudoClass ERROR = PseudoClass.getPseudoClass("error");

    @FXML
    private TextField sideField;

    @FXML
    private TextField heightField;

    @FXML
    private ChoiceBox<LengthUnit> unitChoice;

    @FXML
    private Label messageLabel;

    @FXML
    private Label volumeLabel;

    @FXML
    private Label formulaLabel;

    @FXML
    private StackPane viewPane;

    @FXML
    private ToggleButton spinButton;

    @FXML
    private Button saveButton;

    @FXML
    private Button deleteButton;

    @FXML
    private TableView<Calculation> historyTable;

    @FXML
    private TableColumn<Calculation, Calculation> sideColumn;

    @FXML
    private TableColumn<Calculation, Calculation> heightColumn;

    @FXML
    private TableColumn<Calculation, Calculation> volumeColumn;

    private final HistoryFile historyFile = new HistoryFile(HistoryFile.defaultPath());
    private PyramidView pyramidView;

    private Calculation current;

    @FXML
    void initialize() {
        pyramidView = new PyramidView(300, 280);
        viewPane.getChildren().add(0, pyramidView.getNode());

        unitChoice.getItems().setAll(LengthUnit.values());
        unitChoice.setValue(LengthUnit.CM);

        setUpHistoryTable();
        loadHistory();

        sideField.textProperty().addListener((observable, oldText, newText) -> update());
        heightField.textProperty().addListener((observable, oldText, newText) -> update());
        unitChoice.valueProperty().addListener((observable, oldUnit, newUnit) -> update());
        update();
    }

    @FXML
    void onClickSpinButton(ActionEvent event) {
        pyramidView.setSpinning(spinButton.isSelected());
    }

    @FXML
    void onClickSaveButton(ActionEvent event) {
        if (current == null) {
            return;
        }
        historyTable.getItems().add(0, current);
        saveHistory();
    }

    @FXML
    void onClickDeleteButton(ActionEvent event) {
        Calculation selected = historyTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            historyTable.getItems().remove(selected);
            saveHistory();
        }
    }

    @FXML
    void onClickResetButton(ActionEvent event) {
        sideField.clear();
        heightField.clear();
        sideField.requestFocus();
    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        showAlert(AlertType.INFORMATION, "Névjegy", AppInfo.NAME + " " + AppInfo.VERSION,
                "Négyzet alapú gúla térfogata\n"
                + "Szerző: " + AppInfo.AUTHOR + "\n"
                + "Csoport: " + AppInfo.GROUP + "\n"
                + "Licenc: " + AppInfo.LICENSE + "\n\n"
                + "Előzmények: " + historyFile.getPath());
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    // --- számolás -------------------------------------------------------------------------

    private void update() {
        OptionalDouble side = NumberInput.parsePositive(sideField.getText());
        OptionalDouble height = NumberInput.parsePositive(heightField.getText());
        boolean sideInvalid = markInvalid(sideField, side);
        boolean heightInvalid = markInvalid(heightField, height);

        if (sideInvalid || heightInvalid) {
            showNoResult("Pozitív számot kell megadni.:(");
        } else if (side.isEmpty() || height.isEmpty()) {
            showNoResult("");
        } else {
            showResult(new Calculation(new Pyramid(side.getAsDouble(), height.getAsDouble()),
                    unitChoice.getValue()));
        }
    }

    private boolean markInvalid(TextField field, OptionalDouble value) {
        boolean invalid = value.isEmpty() && !field.getText().isBlank();
        field.pseudoClassStateChanged(ERROR, invalid);
        return invalid;
    }

    private void showResult(Calculation calculation) {
        double volume = calculation.volume();
        if (Double.isInfinite(volume)) {
            showNoResult("A megadott számok túl nagyok:(");
            return;
        }
        String volumeText = Formats.volume(volume) + " " + calculation.unit().cubicSymbol();
        messageLabel.setText("");
        volumeLabel.setText(volumeText);
        formulaLabel.setText("V = 1/3 · " + Formats.number(calculation.pyramid().side()) + "² · "
                + Formats.number(calculation.pyramid().height()) + " = " + volumeText);
        pyramidView.show(calculation.pyramid());
        current = calculation;
        saveButton.setDisable(false);
    }

    private void showNoResult(String message) {
        messageLabel.setText(message);
        volumeLabel.setText("–");
        formulaLabel.setText("");
        pyramidView.clear();
        current = null;
        saveButton.setDisable(true);
    }

    // --- Előzmények -----------------------------------------------------------------------

    private void setUpHistoryTable() {
        setUpColumn(sideColumn,
                c -> c.unit().toMeters(c.pyramid().side()),
                c -> Formats.number(c.pyramid().side()) + " " + c.unit().symbol());
        setUpColumn(heightColumn,
                c -> c.unit().toMeters(c.pyramid().height()),
                c -> Formats.number(c.pyramid().height()) + " " + c.unit().symbol());
        setUpColumn(volumeColumn,
                c -> c.unit().toCubicMeters(c.volume()),
                c -> Formats.volume(c.volume()) + " " + c.unit().cubicSymbol());
        deleteButton.disableProperty().bind(historyTable.getSelectionModel().selectedItemProperty().isNull());
    }

    private void setUpColumn(TableColumn<Calculation, Calculation> column,
            ToDoubleFunction<Calculation> sortKey, Function<Calculation, String> text) {
        column.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue()));
        column.setComparator(Comparator.comparingDouble(sortKey));
        column.getStyleClass().add("number-column");
        column.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Calculation item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : text.apply(item));
            }
        });
    }

    private void loadHistory() {
        try {
            historyTable.getItems().setAll(historyFile.load());
        } catch (IOException e) {
            Platform.runLater(() -> showAlert(AlertType.WARNING, "Hiba",
                    "az előzmények betöltése nem sikerült", historyFile.getPath() + "\n" + e.getMessage()));
        }
    }

    private void saveHistory() {
        try {
            historyFile.save(historyTable.getItems());
        } catch (IOException e) {
            showAlert(AlertType.WARNING, "Hiba", "az előzmények mentése nem sikerült",
                    historyFile.getPath() + "\n" + e.getMessage());
        }
    }

    private void showAlert(AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.setResizable(true);
        alert.initOwner(sideField.getScene().getWindow());
        alert.show();
    }

}
