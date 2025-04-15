package ca.ucalgary.groupprojectgui;

import ca.ucalgary.groupprojectgui.core.Data;
import ca.ucalgary.groupprojectgui.core.FileLoader;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

/**
 * Authors: Dakshveer Singh TUT8, Sunny Singh TUT3, Jasnam Singh TUT3
 * Date: April 14, 2025
 */

public class MainController {
    private final FileChooser fileChooser = new FileChooser();

    @FXML
    private TextArea mainDisplayArea;

    @FXML
    private Label statusLabel;

    @FXML
    void handleAbout(ActionEvent event) {

    }

    @FXML
    void handleAddPlayer(ActionEvent event) {

    }

    @FXML
    void handleAddStatistics(ActionEvent event) {

    }

    @FXML
    void handleAddTeam(ActionEvent event) {

    }

    @FXML
    void handleClose(ActionEvent event) {

    }

    @FXML
    void handleFAQ(ActionEvent event) {

    }

    @FXML
    void handleLoadData(ActionEvent event) {
        fileChooser.setTitle("Load File");
        File file = fileChooser.showOpenDialog(new Stage());
        if (file != null ) {
            Data loaded = FileLoader.load(file.getAbsolutePath());
            if (loaded != null) {
                mainDisplayArea.setText("Data loaded from: " + file.getName());
                statusLabel.setText("Data loaded successfully");
            } else {
                mainDisplayArea.setText("Failed to load data");
                statusLabel.setText("Load failed");
            }
        }

    }

    @FXML
    void handleQuarterbackInterceptions(ActionEvent event) {

    }

    @FXML
    void handleSameJerseyQuarterbacks(ActionEvent event) {

    }


    @FXML
    void handleSaveData(ActionEvent event) {

    }

    @FXML
    void handleSomeCollege(ActionEvent event) {

    }

    @FXML
    void handleSuperbowlQuarterback(ActionEvent event) {

    }

    @FXML
    void handleTopFiveQuarterbacks(ActionEvent event) {

    }

    @FXML
    void handleViewInjured(ActionEvent event) {

    }

    @FXML
    void handleViewPlayerStats(ActionEvent event) {

    }

    @FXML
    void handleViewRoster(ActionEvent event) {

    }

}