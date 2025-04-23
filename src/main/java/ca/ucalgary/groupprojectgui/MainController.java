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
 * This MainController is responsible for controlling the NFL tracker GUI application
 * Handles all inputs from GUI, including loading and saving files, along with adding teams, players and statistics
 *
 * Authors: Dakshveer Singh TUT8, Sunny Singh TUT3, Jasnam Singh TUT3
 * Date: April 14, 2025
 */

public class MainController {

    private final FileChooser fileChooser = new FileChooser(); //Initializes FileChooser for later file loading and saving
    private final Data data = new Data(); //Initializes a data object that stores teams, players, and statistics


    @FXML
    private TextArea mainDisplayArea; //Main area where information is displayed

    @FXML
    private Label statusLabel; //Status label that updates as user interaction with GUI

    /**
     * Handles action for About under Help
     * Displays information about the following program
     * @param event Triggered when About is clicked under Help
     */
    @FXML
    void handleAbout(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); //Creates a new alert and sets it to Information type
        alert.setTitle("About"); //Sets the title of the popup window
        alert.setHeaderText("Message"); //Sets the header of the popup window
        //Adds the main content to the popup window
        alert.setContentText("""
                Author: 
                Dakshveer Singh (TUT 8): dakshveer.singh1@ucalgary.ca,
                Sunny Singh (TUT 3): sunny.singh1@ucalgary.ca,
                & Jasnam Singh (TUT 3): jasnam.singh@ucalgary.ca
               
                Date: April 14, 2025
                Class: CPSC 233
               
                This GUI is a NFL Quarterback tracker able to save and load files along with taking inputs from user.""");
        alert.showAndWait(); //Shows the alert and waits for user to close it
    }

    /**
     * Handles action to add player to a existing team
     * Prompts user for team and player name, adding player to team if valid
     * @param event Triggered when Add Player is clicked
     */
    @FXML
    void handleAddPlayer(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog(); //Pop-ups a menu for user to input team name
        teamDialog.setHeaderText("Enter Players Team Name: "); //Sets title
        String teamName = teamDialog.showAndWait().get(); //Gets input for user

        if (!teamName.isEmpty()) { //Checks if input is not empty
            String team = teamName.trim();
            if (!data.checkTeamExists(team)) { //Checks if team name exists already, prompting user to add team first if not
                mainDisplayArea.setText("Team does not exist. Please Enter Team Name First.");
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog(); //Pop-ups a menu for user to input player name
            playerDialog.setHeaderText("Enter Player Name: "); //Sets title
            String playerName = playerDialog.showAndWait().get(); //Gets input for user

            if (!playerName.isEmpty()) { //Checks if input is not empty
                String player = playerName.trim();
                boolean added = data.storePlayer(team, player); //Attempts to store player and team to Data class

                if (added) { //If attempt was successful, outputs a message that player was added
                    mainDisplayArea.setText("Player added: " + player + " to " + team + "\n");
                } else { //If attempt is unsuccessful, outputs a message that player failed to be added
                    mainDisplayArea.setText("Player already exists in this team.\n");
                }
                statusLabel.setText("Player processed."); //Updates status
            }
        } else { //Accounts for any error in inputs
            alertPopUpMessage("Error", "Player could not be added");
            statusLabel.setText("Player could not be added."); //Updates status
        }

    }

    /**
     * Handles action to add statistics specific to a team and player
     * Prompts user for team and player name along with inputs for statistics
     * @param event Triggered when Add Statistics is clicked
     */
    @FXML
    void handleAddStatistics(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog(); //Pop-ups a menu for user to input team name
        teamDialog.setHeaderText("Enter Team Name:"); //Sets title
        String teamName = teamDialog.showAndWait().get(); //Gets input from user

        if (!teamName.isEmpty()) { //Checks if input is not empty
            String team = teamName.trim();
            if (!data.checkTeamExists(team)) { //Checks if team name exists already, prompting user to add team first if not
                mainDisplayArea.setText("Team does not exist. Please enter Team Name First.");
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog(); //Pop-ups a menu for user to input player name
            playerDialog.setHeaderText("Enter Player Name:"); //Sets title
            String playerName = playerDialog.showAndWait().get(); //Gets input for user

            if (!playerName.isEmpty()) { //Checks if input is not empty
                String player = playerName.trim();
                boolean added = data.checkPlayerExists(team, player); //Checks if player exists

                if (!added) { //If player does not exist, outputs a message to add player first
                    mainDisplayArea.setText("Player does not exist in this team. Please enter Player Name First.");
                    return;
                }

                //Prompts user to input the statistics of a player
                try {

                    //The following code as stores the users input into variable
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

                    //Creates a new statistics object with the players statistics
                    Statistics stats = new Statistics(dateOfBirth, collegePlayedFor, jerseyNumber, gamesPlayed, seasonsPlayed,
                            teamsPlayedFor, passingYards, passingTouchdowns, completedPasses, interceptionsThrown, timesSacked,
                            averageYardsPerAttempt, longestCompletedPass, latestSeasonWins, careerWins,
                            playoffAppearances, superBowlsWon, isInjured);

                    //Adds players statistics
                    boolean updated = data.addPlayerStatistics(team, player, stats);

                    if (updated) { //Checks if statistics were added successfully
                        mainDisplayArea.setText("Statistics added for player " + player + " in team" + team);
                    } else { //Handles any errors
                        mainDisplayArea.setText("Failed to add statistics.");
                    }

                } catch (NumberFormatException e) { //Handles any errors
                    mainDisplayArea.setText("Invalid number format. Please enter valid numerical values."); //Updates main display
                    statusLabel.setText("Invalid numerical value."); //Updates status
                    alertPopUpMessage("Error", "Invalid number format. Please enter valid numerical values."); //Pop-ups a error window
                }
            }
        }
        statusLabel.setText("Add statistics completed."); //Updates status
    }

    /**
     * Helper method used to add player statistics
     * Displays a pop-up window, prompting user to input the corresponding statistics
     * @param prompt A prompt that updates the pop-up windows header
     * @return Users input
     */
    private String getInput(String prompt) {
        while (true) { //Continues as long as true
            TextInputDialog inputDialog = new TextInputDialog(); //Pop-ups a menu for user to input statistic
            inputDialog.setHeaderText(prompt); //Updates pop-up windows to statistic being prompted
            String result = inputDialog.showAndWait().get(); //Stores users input in a variable

            if (!result.isEmpty()) { //Checks if input is not empty
                String trimmed = result.trim(); //Trims input
                if (!trimmed.isEmpty()) { //Checks if input is not empty
                    return trimmed; //Returns the user input
                } else { //Handles any errors
                    alertPopUpMessage("Invalid Input", "Input cannot be empty. Please try again.");
                }
            } else { //Handles any errors
                alertPopUpMessage("Cancelled", "Input invalid. Please try again.");
            }
        }
    }

    /**
     * Handles action to add a new team
     * Prompts user for team name
     * @param event Triggered when Add Team is clicked
     */
    @FXML
    void handleAddTeam(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog(); //Pop-ups a menu for user to input team name
        dialog.setHeaderText("Enter Team Name: "); //Sets title
        String teamName = dialog.showAndWait().get(); //Gets input from user

        if (!teamName.isEmpty()) { //Checks if input is not empty
            String name = teamName.trim(); //Trims input
            boolean added = data.storeTeamName(name); //Attempts to add team
            if (added) { //If team is successfully added, updates main display
                mainDisplayArea.setText("Team added: " + name + "\n");
            } else { //Accounts for if team already exists
                mainDisplayArea.setText("Team already exists.\n");
            }
            statusLabel.setText("Team processed."); //Updates status
        } else { //Handles any errors
            alertPopUpMessage("Error", "Team could not be added"); //Pop-up error message
            statusLabel.setText("Team could not be added."); //Updates status
        }
    }


    @FXML
    void handleClose(ActionEvent event) {
        System.exit(0);
    }


    /**
     * Handles action to load in file
     * Prompts user to select a .csv file
     * @param event Triggered when Load is clicked
     */
    @FXML
    void handleLoadData(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); //Create new alert type of information
        alert.setTitle("Load Data"); //Sets title
        alert.setHeaderText("Only .csv files will be loaded."); //Sets headers
        alert.showAndWait(); //Shows and waits for user input
        fileChooser.setTitle("Load File"); //Sets file chooser title
        File file = fileChooser.showOpenDialog(new Stage()); //Open file chooser in a new state and stores file into a variable
        if (file != null ) { //Checks if file was selected
            Data loaded = FileLoader.load(file.getAbsolutePath()); //Attempts to load file from path
            if (loaded != null) { //Checks is not empty
                mainDisplayArea.setText("Data loaded from: " + file.getName()); //Updates main display if load was successful
                statusLabel.setText("Data loaded successfully"); //Updates status
            } else { //Handles any errors
                mainDisplayArea.setText("Failed to load data"); //Updates main display if load was unsuccessful
                statusLabel.setText("Load failed"); //Updates status
            }
        }
    }

    /**
     * handles action to find quarterback with the most interceptions
     * @param event triggered when the "Most Quarterback Interceptions" is clicked
     */
    @FXML
    void handleQuarterbackInterceptions(ActionEvent event) {
        StringBuilder sb = new StringBuilder();                                             // initialzing string builder for output
        sb.append("Quarterbacks with the most Interceptions: \n");                          // displaying initial message
        sb.append("---------------------------------------------\n");
        String maxQB = null;                                                                // initializing variables
        String teamName = null;
        int maxIntcpts = -1;
        HashMap<String,HashMap<String,Statistics>> teams = data.getAllTeams();              // storing all the teams

        for (String team : teams.keySet()) {                                                // iterating through the teams
            HashMap<String,Statistics> players = teams.get(team);                           // storing all the players
            for (String player : players.keySet()) {                                        // iterating through the players
                Statistics stats = players.get(player);                                     // storing their statistics
                if (stats != null){
                    int intcpts = stats.getInterceptionsThrown();                           // getting the interceptions statstic
                    if (intcpts > maxIntcpts) {                                             // replacing max intercept value
                        maxIntcpts = intcpts;
                        maxQB = player;
                        teamName = team;
                    }
                }
            }
        }

        if (maxQB != null) {                                                                // displaying output
            sb.append("\n"+ maxQB + " from " + teamName +": " + maxIntcpts + "\n");
            mainDisplayArea.setText(sb.toString());
            statusLabel.setText("Displayed QB with most interceptions.");                   // updating status
        }
        else {                                                                              // display message for no data
            mainDisplayArea.setText("No interceptions found.");
            statusLabel.setText("No data found.");                                          // updating status
        }
    }

    /**
     * handles action to display players with same jersey
     * @param event triggered when "Same Jersey Quarterback" is clicked
     */
    @FXML
    void handleSameJerseyQuarterbacks(ActionEvent event) {
        StringBuilder sb = new StringBuilder();                                                 // initializing string builder for output
        sb.append("Quarterbacks with same Jersey: \n");                                         // displaying initial message
        sb.append("-----------------------------------\n");

        HashMap<Integer, List<String>> jerseyMap = new HashMap<>();                             // creating a map to store all the jerseys
        HashMap<String, HashMap<String,Statistics>> teams = data.getAllTeams();                 // storing all the teams

        for (String team : teams.keySet()) {                                                    // iterating through the teams
            HashMap<String,Statistics> players = teams.get(team);                               // storing all the players

            for (String player : players.keySet()) {                                            // iterating through the players
                Statistics stats = players.get(player);                                         // stored player's statistics

                if (stats != null) {                                                            // adding jerseys into the map
                    int jerseyNumber = stats.getJerseyNumber();
                    String playerName = player + " from " + team;
                    jerseyMap.putIfAbsent(jerseyNumber, new ArrayList<>());
                    jerseyMap.get(jerseyNumber).add(playerName);
                }
            }
        }

        boolean sameJersey = false;                                                             // initializing variable for when same jersey is found
        for (int jersey : jerseyMap.keySet()) {                                                 // iterating through the maps
            List<String> jerseyPlayers = jerseyMap.get(jersey);                                 // storing players into map
            if (jerseyPlayers.size() >= 2) {                                                    // checking if duplicated exist
                sameJersey = true;                                                              // updating duplicate variable
                sb.append("Jersey number ").append(jersey).append(":\n");                       // storing duplicate values into output
                for (String jerseyPlayer : jerseyPlayers) {                                     // iterating through duplicate values
                    sb.append(jerseyPlayer).append("\n");                                       // storing player name for output
                }
                sb.append("\n");
            }
        }

        if (sameJersey) {                                                                       // displaying output
            mainDisplayArea.setText(sb.toString());
            statusLabel.setText("Successfully displayed same Jerseys.");
        }
        else {                                                                                  // display message for no duplicates
            mainDisplayArea.setText("There are no players with the same Jersey.");
            statusLabel.setText("No duplicate jerseys found.");
        }
    }

    /**
     * Handles action to save data to a file
     * Prompts user to name file (.csv) and choose its location
     * @param event Triggered when Save is clicked
     */
    @FXML
    void handleSaveData(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); //Create new alert type of information
        alert.setTitle("Save Data"); //Sets title
        alert.setHeaderText("Only .csv files will be saved."); //Sets header
        alert.showAndWait(); //Shows and waits for user input
        fileChooser.setTitle("Save File"); //Sets file chooser title
        File file = fileChooser.showSaveDialog(new Stage()); //Open file chooser in a new state to name and save data
        if (file != null) { //Checks if file was selected to created
            boolean success = FileSaver.save(file.getAbsolutePath(), data); //Attempts to save file from path
            if (success) { //Accounts for if save was successful
                mainDisplayArea.setText("Data saved successfully to: " + file.getName()); //Updates main display if successful
            } else { //Handles any errors
                mainDisplayArea.setText("Failed to save data"); //Updates main display if unsuccessful
            }
            statusLabel.setText("Save attempted"); //Updates status
        } else { //Handles any errors
            mainDisplayArea.setText("File saving cancelled"); //Updates main display if unsuccessful
            statusLabel.setText("No file selected"); //Updates status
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
                            stats.getCollege().trim().equalsIgnoreCase(college)) {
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
        if (foundWinners) {
            statusLabel.setText("Displayed Super Bowl winners");
        } else {
            statusLabel.setText("No winners found");
        }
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
        if (foundInjured) {
            statusLabel.setText("Displayed injured QBs");
        } else {
            statusLabel.setText("No injured QBs found");
        }
    }


    /**
     * Handles action to view player statistics
     * Prompts user for team and player name
     * @param event Triggered when View Statistics is clicked
     */
    @FXML
    void handleViewPlayerStats(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog(); //Pop-ups a menu for user to input team name
        teamDialog.setHeaderText("Enter Team Name:"); //Sets title
        String teamName = teamDialog.showAndWait().get(); //Gets input from user

        if (!teamName.isEmpty()) { //Checks if input is not empty
            String team = teamName.trim(); //Trims input

            if (!data.checkTeamExists(team)) { //Checks if team does not exist
                mainDisplayArea.setText("Team does not exist. Please enter Team Name First.\n"); //Updates main display if team does not exist
                return;
            }

            TextInputDialog playerDialog = new TextInputDialog(); //Pop-ups a menu for user to input player name
            playerDialog.setHeaderText("Enter Player Name: "); //Sets title
            String playerName = playerDialog.showAndWait().get(); //Gets input from user

            if (!playerName.isEmpty()) { //Checks if input is not empty
                String player = playerName.trim(); //Trims input
                boolean added = data.checkPlayerExists(team, player); //Checks if player exists already

                if (added) { //Runs if player exists
                    Statistics stats = data.getPlayerStatistics(team, player); //Gets statistics for inputted team and player
                    if (stats.getDateOfBirth() == null) { //Checks if stats are empty
                        mainDisplayArea.setText("No statistics found for player: " + player + ""); //Updates main display
                        statusLabel.setText("No statistics available."); //Updates status
                    } else { //Runs if stats are not empty

                        //The following outputs the players statistics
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
                        statusLabel.setText("Player statistics displayed."); //Updates status
                    }
                } else { //Handles any errors
                    mainDisplayArea.setText("Player does not exists in this team. Please enter Player Name First."); //Updates main display
                    return;
                }
                statusLabel.setText("Player processed."); //Updates status
            }
        } else { //Handles any errrors
            alertPopUpMessage("Error", "Statistics could not be viewed. Please try again."); //Error pop-up
            statusLabel.setText("Statistics could not be viewed."); //Updates status
        }
    }

    /**
     * handles action to view team roster
     * prompts user to enter team name
     * @param event triggered when "View Quarterback Roster" is clicked
     */
    @FXML
    void handleViewRoster(ActionEvent event) {
        TextInputDialog teamDialog = new TextInputDialog();                             // creates new text input window
        teamDialog.setHeaderText("Enter Team Name:");                                   // prompts to enter team name in the new window
        Optional<String> result = teamDialog.showAndWait();

        if (result.isPresent() && !result.get().trim().isEmpty()) {
            String teamName = result.get().trim();                                      // storing the team name from the input

            if (!data.checkTeamExists(teamName)) {                                      // display message for invalid input
                mainDisplayArea.setText("Team does not exist. Please add the team first.\n");
                statusLabel.setText("No team found \n");
                return;
            }

            HashMap<String,Statistics> players = data.getPlayers().get(teamName);       // storing players from the team
            if (players == null || players.isEmpty()) {                                 // display message for no players in the team
                mainDisplayArea.setText("No players found for team\n");
                statusLabel.setText("Empty roster\n");
                return;
            }

            StringBuilder sb = new StringBuilder();                                     // creating a string builder for output
            sb.append("Roster for " + teamName + ":\n");                                // displaying header message

            for (String player : players.keySet()) {                                    // iterating through the players
                sb.append(player).append("\n");                                         // adding players in output
            }

            mainDisplayArea.setText(sb.toString());                                     // displaying output message
            statusLabel.setText("Roster displayed.");                                   // setting status
        }
        else {                                                                          // error message
            alertPopUpMessage("Error","Please enter team name");
            statusLabel.setText("Roster input cancelled.");
        }
    }

    /**
     * handles action to view most sacked quarterback
     * @param event triggered when "Most Sacked Quarterback" is clicked
     */
    @FXML
    void handleMostSackedQB(ActionEvent event) {
        StringBuilder sb = new StringBuilder();                                                 // initializing string builder for output
        sb.append("Quarterbacks who have been sacked the most: \n");                            // displaying initial message
        sb.append("----------------------------------------------\n");
        String mostSackedQB = null;                                                             // initializing variables
        String teamName = null;
        int maxSacks = -1;
        HashMap<String,HashMap<String,Statistics>> teams = data.getAllTeams();                  // storing all the teams

        for (String team : teams.keySet()) {                                                    // iterating through the teams
            HashMap<String,Statistics> players = teams.get(team);                               // storing all the players
            for (String player : players.keySet()) {                                            // iterating through the players
                Statistics stats = players.get(player);                                         // storing player statistics
                if (stats != null){
                    int sacks = stats.getTimesSacked();                                         // storing the sacks statistic
                    if (sacks > maxSacks) {                                                     // replacing for the max number of sacks
                        maxSacks = sacks;
                        teamName = team;
                        mostSackedQB = player;
                    }
                }
            }
        }

        if (mostSackedQB != null) {                                                             // displaying most sacked quarterbacks message
            sb.append("Most Sacked QB: " + mostSackedQB + " from " + teamName + " : " + maxSacks + "\n");
            mainDisplayArea.setText(sb.toString());
            statusLabel.setText("Most Sacked QB displayed.");                                   // updating status
        }
        else {                                                                                  // displaying message for no data
            mainDisplayArea.setText("No data available for sacks.");                            // setting status
            statusLabel.setText("No data available.");
        }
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