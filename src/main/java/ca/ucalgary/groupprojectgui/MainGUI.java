package ca.ucalgary.groupprojectgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


/**
 * This class is the main class the runs and launches the GUI
 * Responsible for loading GUI based on .fxml file
 * DemoProject: NFL Quarterback Tracker
 * Authors: Sunny Singh (TUT 3)
 *            Dakshveer Singh (TUT 8)
 *         `  Jasnam Singh (TUT 3)
 */
public class MainGUI extends Application {

    /**
     * Start method that is called on when application is run
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     * @throws IOException
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainGUI.class.getResource("main.fxml")); //Loads .fxml file for the GUI layout
        Scene scene = new Scene(fxmlLoader.load(), 1000, 1000); //Creates a scene of set dimensions
        stage.setTitle("NFL QuarterBack Tracker"); //Sets the title of the GUI
        stage.setScene(scene); //Sets the scene for the stage
        stage.show(); //Displays the GUi
    }

    /**
     * Entry point for GUI to run
     * @param args
     */
    public static void main(String[] args) {
        launch(); //Launches JavaFX application
    }
}