package ca.ucalgary.groupprojectgui;

import ca.ucalgary.groupprojectgui.core.Data;
import ca.ucalgary.groupprojectgui.core.FileLoader;
import ca.ucalgary.groupprojectgui.core.FileSaver;
import ca.ucalgary.groupprojectgui.core.Statistics;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/**
 * Authors: Dakshveer Singh TUT8, Sunny Singh TUT3, Jasnam Singh TUT3
 * Date: April 14, 2025
 */

public class MainController {
    private final FileChooser fileChooser = new FileChooser();
    private final Data data = new Data();


    @FXML
    private TextArea mainDisplayArea;

    @FXML
    private Label statusLabel;

    @FXML
    void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); //Creates a new alert and sets it to Information type
        alert.setTitle("About"); //Sets the title of the popup window
        alert.setHeaderText("Message"); //Sets the header of the popup window
        //Adds the main content to the popup window
        alert.setContentText("""
                Author: Dakshveer Singh (TUT 8), Sunny Singh (TUT 3), & Jasnam Singh (TUT 3)
                
                Date: April 14, 2025
                Class: CPSC 233
                
                This GUI is a NFL Quarterback tracker able to save and load files along with taking inputs from user.""");
        alert.showAndWait(); //Shows the alert and waits for user to close it
    }

    @FXML
    void handleAddPlayer(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog();
        teamDialog.setHeaderText("Enter Players Team Name: ");
        String teamName = teamDialog.showAndWait().get();

        if (!teamName.isEmpty()) {
            String team = teamName.trim();
            if (!data.checkTeamExists(team)) {
                mainDisplayArea.setText("Team does not exist. Please Enter Team Name First.");
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog();
            playerDialog.setHeaderText("Enter Player Name: ");
            String playerName = playerDialog.showAndWait().get();

            if (!playerName.isEmpty()) {
                String player = playerName.trim();
                boolean added = data.storePlayer(team, player);

                if (added) {
                    mainDisplayArea.setText("Player added: " + player + " to " + team + "\n");
                } else {
                    mainDisplayArea.setText("Player already exists in this team.\n");
                }
                statusLabel.setText("Player processed.");
            }
        } else {
            alertPopUpMessage("Error", "Player could not be added");
            statusLabel.setText("Player could not be added.");
        }

    }

    @FXML
    void handleAddStatistics(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog();
        teamDialog.setHeaderText("Enter Team Name:");
        String teamName = teamDialog.showAndWait().get();

        if (!teamName.isEmpty()) {
            String team = teamName.trim();

            if (!data.checkTeamExists(team)) {
                mainDisplayArea.setText("Team does not exist. Please enter Team Name First.");
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog();
            playerDialog.setHeaderText("Enter Player Name:");
            String playerName = playerDialog.showAndWait().get();

            if (!playerName.isEmpty()) {
                String player = playerName.trim();
                boolean added = data.storePlayer(team, player);

                if (added) {
                    mainDisplayArea.setText("Player does not exist in this team.");
                    return;
                }

                try {
                    String dateOfBirth = getInput("Enter Date of Birth:");
                    int jerseyNumber = Integer.parseInt(getInput("Player's Jersey Number (Latest Season):"));
                    String collegePlayedFor = getInput("College Played For:");
                    int gamesPlayed = Integer.parseInt(getInput("Enter Number of Games Played (Career):"));
                    int seasonsPlayed = Integer.parseInt(getInput("Enter Number of Season Played (Career):"));
                    int teamsPlayedFor = Integer.parseInt(getInput("Enter Number of Teams Played for (Career):"));
                    int passingYards = Integer.parseInt(getInput("Enter Passing Yards (Latest Season):"));
                    int passingTouchdowns = Integer.parseInt(getInput("Enter Passing Touchdowns (Latest Season):"));
                    int completedPasses = Integer.parseInt(getInput("Enter Number of Completed Passes (Latest Season):"));
                    int interceptionsThrown = Integer.parseInt(getInput("Enter Number of Interceptions Thrown (Latest Season):"));
                    int timesSacked = Integer.parseInt(getInput("Enter Number of Times Sacked (Latest Season):"));
                    double averageYardsPerAttempt = Double.parseDouble(getInput("Enter Average Yards per Attempt (Latest Season):"));
                    int longestCompletedPass = Integer.parseInt(getInput("Enter Longest Completed Pass (Latest Season):"));
                    int latestSeasonWins = Integer.parseInt(getInput("Enter Wins (Latest Season):"));
                    int careerWins = Integer.parseInt(getInput("Enter Wins (Career):"));
                    int playoffAppearances = Integer.parseInt(getInput("Enter Number of Playoff Appearances (Career):"));
                    int superBowlsWon = Integer.parseInt(getInput("Enter Number of SuperBowls won (Career):"));
                    String isInjured = getInput("Is the player injured? (Yes or No):");

                    Statistics stats = new Statistics(dateOfBirth, collegePlayedFor, jerseyNumber, gamesPlayed, seasonsPlayed,
                            teamsPlayedFor, passingYards, passingTouchdowns, completedPasses, interceptionsThrown, timesSacked,
                            averageYardsPerAttempt, longestCompletedPass, latestSeasonWins, careerWins,
                            playoffAppearances, superBowlsWon, isInjured);

                    boolean updated = data.addPlayerStatistics(team, player, stats);

                    if (updated) {
                        mainDisplayArea.setText("Statistics added for player " + player + " in team" + team);
                    } else {
                        mainDisplayArea.setText("Failed to add statistics.");
                    }

                } catch (NumberFormatException e) {
                    mainDisplayArea.setText("Invalid number format. Please enter valid numerical values.");
                    statusLabel.setText("Invalid numerical value.");
                    alertPopUpMessage("Error", "Invalid number format. Please enter valid numerical values.");
                }
            }
        }
        statusLabel.setText("Add statistics completed.");
    }

    private String getInput(String prompt) {
        while (true) {
            TextInputDialog inputDialog = new TextInputDialog();
            inputDialog.setHeaderText(prompt);
            String result = inputDialog.showAndWait().get();

            if (!result.isEmpty()) {
                String trimmed = result.trim();
                if (!trimmed.isEmpty()) {
                    return trimmed;
                } else {
                    alertPopUpMessage("Invalid Input", "Input cannot be empty. Please try again.");
                }
            } else {
                alertPopUpMessage("Cancelled", "Input invalid. Please try again.");
            }
        }
    }

    @FXML
    void handleAddTeam(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Enter Team Name: ");
        String teamName = dialog.showAndWait().get();

        if (!teamName.isEmpty()) {
            String name = teamName.trim();
            boolean added = data.storeTeamName(name);
            if (added) {
                mainDisplayArea.setText("Team added: " + name + "\n");
            } else {
                mainDisplayArea.setText("Team already exists.\n");
            }
            statusLabel.setText("Team processed.");
        } else {
            alertPopUpMessage("Error", "Team could not be added");
            statusLabel.setText("Team could not be added.");
        }
    }


    @FXML
    void handleClose(ActionEvent event) {
        System.exit(0);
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
        File file = fileChooser.showSaveDialog(new Stage());
        if (file != null) {
            boolean success = FileSaver.save(file.getAbsolutePath(), data);
            if (success) {
                mainDisplayArea.setText("Data saved successfully to: " + file.getName());
            } else {
                mainDisplayArea.setText("Failed to save data");
            }
            statusLabel.setText("Save attempted");
        } else {
            mainDisplayArea.setText("File saving cancelled");
            statusLabel.setText("No file selected");
        }
    }


    @FXML
    void handleSameCollege(ActionEvent event) {
        TextInputDialog collegeDialog = new TextInputDialog();
        //prompts user to enter name
        collegeDialog.setHeaderText("Enter College Name:");
        Optional<String> result = collegeDialog.showAndWait();

        if (result.isPresent() && !result.get().isEmpty()) {
            String college = result.get().trim();
            StringBuilder output = new StringBuilder();

            //search through all teams and players as entered in data
            HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();
            boolean found = false;

            for (String teamName : allTeams.keySet()) {
                HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);

                for (String playerName : teamPlayers.keySet()) {
                    Statistics stats = teamPlayers.get(playerName);
                    if (stats != null && stats.getCollege() != null &&
                            //ignores cases for easier identification and to account for user error
                            stats.getCollege().equalsIgnoreCase(college)) {
                        output.append(playerName).append(" (").append(teamName).append(")\n");
                        found = true;
                    }
                }
            }
            //outputs statements when same college is found
            if (found) {
                mainDisplayArea.setText("Quarterbacks from " + college + ":\n" + output.toString());
                statusLabel.setText("Found quarterbacks from " + college);
            }
            //output a print statement when no matching colleges are found
            else {
                mainDisplayArea.setText("No quarterbacks found from " + college);
                statusLabel.setText("No matching quarterbacks found");
            }
        }
        //error handling when no college name is entered in the field in the scenebuilder
        else {
            alertPopUpMessage("Error", "Please enter a college name");
            statusLabel.setText("College input cancelled");
        }
    }

    @FXML
    void handleSuperbowlQuarterback(ActionEvent event) {
        StringBuilder sb = new StringBuilder();
        //landing/default page for the superbowl winners
        sb.append("Super Bowl Winning Quarterbacks:\n");
        //adds a dotted line below the title by default(design choice)
        sb.append("--------------------------------\n");

        boolean foundWinners = false;

        //gets all teams and players from the data
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();

        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);

            for (String playerName : teamPlayers.keySet()) {
                Statistics stats = teamPlayers.get(playerName);

                //checks and displays player name and team if player has won at least one Super Bowl
                if (stats != null && stats.getSuperBowlsWon() > 0) {
                    sb.append(String.format("%s (%s) - %d Super Bowl(s) won\n",
                            playerName,
                            teamName,
                            stats.getSuperBowlsWon()));
                    foundWinners = true;
                }
            }
        }
        //scenerio where no winning QBs entered in data
        if (!foundWinners) {
            sb.append("No Super Bowl winning quarterbacks found in database.");
        }
        //output when no QB with wins is entered into data
        mainDisplayArea.setText(sb.toString());
        statusLabel.setText(foundWinners ? "Displayed Super Bowl winners" : "No winners found");
    }

    @FXML
    void handleTopFiveQuarterbacks(ActionEvent event) {
        //get all quarterbacks with their passing yards
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();
        List<QBPassingYards> allQBs = new ArrayList<>();

        //collect all quarterbacks and their passing yards
        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);
            for (String playerName : teamPlayers.keySet()) {
                Statistics stats = teamPlayers.get(playerName);
                if (stats != null) {
                    allQBs.add(new QBPassingYards(playerName, teamName, stats.getPassingYards()));
                }
            }
        }

        //sort by passing yards by descending order
        allQBs.sort((qb1, qb2) -> Integer.compare(qb2.passingYards, qb1.passingYards));

        //output
        StringBuilder sb = new StringBuilder();
        //landing/default page for the superbowl winners
        sb.append("Top 5 Quarterbacks by Passing Yards:\n");
        //adds a dotted line below the title by default(design choice)
        sb.append("---------------------------------\n");

        //display top 5 or all if less than 5 exist
        int count = Math.min(5, allQBs.size());
        //error handling if no QB stat is entered
        if (count == 0) {
            sb.append("No quarterback statistics available");
            statusLabel.setText("No QB stats found");
        } else {
            for (int i = 0; i < count; i++) {
                QBPassingYards qb = allQBs.get(i);
                sb.append(String.format("%d. %s (%s) - %,d yards\n",
                        i+1,
                        qb.playerName,
                        qb.teamName,
                        qb.passingYards));
            }
            statusLabel.setText("Displayed top 5 QBs by passing yards");
        }

        mainDisplayArea.setText(sb.toString());
    }

    //helper class to hold QB info for sorting
    private static class QBPassingYards {
        String playerName;
        String teamName;
        int passingYards;

        public QBPassingYards(String playerName, String teamName, int passingYards) {
            this.playerName = playerName;
            this.teamName = teamName;
            this.passingYards = passingYards;
        }
    }

    @FXML
    void handleViewInjured(ActionEvent event) {
        StringBuilder sb = new StringBuilder();
        //landing/default page for the superbowl winners
        sb.append("Currently Injured Quarterbacks:\n");
        //adds a dotted line below the title by default(design choice)
        sb.append("-----------------------------\n");

        boolean foundInjured = false;

        //get all teams and players from the data
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();

        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);
            for (String playerName : teamPlayers.keySet()) {
                Statistics stats = teamPlayers.get(playerName);

                //checks and displays if player is injured
                if (stats != null && stats.isInjured() != null &&
                        stats.isInjured().equalsIgnoreCase("yes")) {
                    sb.append(String.format("- %s (%s)\n", playerName, teamName));
                    foundInjured = true;
                }
            }
        }
        //output for no injured QB
        if (!foundInjured) {
            sb.append("No injured quarterbacks found in database.");
        }
        mainDisplayArea.setText(sb.toString());
        statusLabel.setText(foundInjured ? "Displayed injured QBs" : "No injured QBs found");
    }

    @FXML
    void handleViewPlayerStats(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog();
        teamDialog.setHeaderText("Enter Team Name:");
        String teamName = teamDialog.showAndWait().get();

        if (!teamName.isEmpty()) {
            String team = teamName.trim();

            if (!data.checkTeamExists(team)) {
                mainDisplayArea.setText("Team does not exist. Please enter Team Name First.");
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog();
            playerDialog.setHeaderText("Enter Player Name: ");
            String playerName = playerDialog.showAndWait().get();

            if (!playerName.isEmpty()) {
                String player = playerName.trim();
                boolean added = data.storePlayer(team, player);

                if (!added) {
                    Statistics stats = data.getPlayerStatistics(team, player);
                    if (stats == null) {
                        mainDisplayArea.setText("No statistics found for player: " + player + "");
                        statusLabel.setText("No statistics available.");
                    } else {
                        mainDisplayArea.setText("Statistics for " + player + "\n"
                                        + "Date of Birth: " + stats.getDateOfBirth() + "\n"
                                         + "College: " + stats.getCollege() + "\n"
                                        + "Jersey Number: " + stats.getJerseyNumber() + "\n"
                                        + "Games Played: " + stats.getGamesPlayed() + "\n"
                                        + "Seasons Played: " + stats.getSeasonsPlayed() + "\n"
                                        + "Teams Played For: " + stats.getTeamsPlayedFor() + "\n"
                                        + "Passing Yards: " + stats.getPassingYards() + "\n"
                                        + "Passing Touchdowns: " + stats.getPassingTouchdowns() + "\n"
                                        + "Completed Passes: " + stats.getCompletedPasses() + "\n"
                                        + "Interceptions Thrown: " + stats.getInterceptionsThrown() + "\n"
                                        + "Times Sacked: " + stats.getTimesSacked() + "\n"
                                        + "Average Yards Per Attempt: " + stats.getAverageYardsPerAttempt() + "\n"
                                        + "Longest Completed Pass: " + stats.getLongestCompletedPass() + "\n"
                                        + "Wins (Latest Season): " + stats.getLatestSeasonWins() + "\n"
                                        + "Career Wins: " + stats.getCareerWins() + "\n"
                                        + "Playoff Appearances: " + stats.getPlayoffAppearances() + "\n"
                                        + "Super Bowls Won: " + stats.getSuperBowlsWon() + "\n"
                                        + "Is Injured: " + stats.isInjured());
                        statusLabel.setText("Player statistics displayed.");
                    }
                } else {
                    mainDisplayArea.setText("Player does not exists in this team. Please enter Player Name First.");
                    return;
                }
                statusLabel.setText("Player processed.");
            }
        } else {
            alertPopUpMessage("Error", "Statistics could not be viewed. Please try again.");
            statusLabel.setText("Statistics could not be viewed.");
        }
    }


    @FXML
    void handleViewRoster(ActionEvent event) {

    }

    /**
     * Displays an error message though a popup window (Since alerts are used throughout the code)
     * @param header The header text (Unique to each alert)
     * @param message The content message (Unique to each alert)
     */
    private void alertPopUpMessage(String header, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR); //Creates a new alert and sets it to Error type
        alert.setTitle("An Error Has Occurred"); //Sets the title of the popup window
        alert.setHeaderText(header); //Sets the header of the popup window from parameter
        alert.setContentText(message); //Adds the main content to the popup window from parameter
        alert.showAndWait(); //Shows the alert and waits for user to close it
    }

}