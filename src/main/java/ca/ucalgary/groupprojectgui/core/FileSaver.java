package ca.ucalgary.groupprojectgui.core;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * This class handles saving player and team data into a CSV file.
 */
public class FileSaver {

    /**
     * Saves the provided data to a CSV file.
     * @param fileName The name of the file where the data will be saved.
     * @param data     The Data object containing all teams and player statistics.
     * @return         True if the file was successfully saved, false otherwise.
     */
    public static boolean save(String fileName, Data data) {
        try (FileWriter writer = new FileWriter(fileName)) { // Open file for writing

            //Adding header
            writer.write("Team,Player,DateOfBirth,College,JerseyNumber,GamesPlayed,SeasonsPlayed,TeamsPlayedFor,PassingYards,PassingTouchdowns,CompletedPasses,InterceptionsThrown,TimesSacked,YardsPerAttempt,LongestPass,LatestSeasonWins,CareerWins,PlayoffAppearances,SuperBowlsWon,Injured\n");

            // Get all teams and their players' statistics
            HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();

            // Iterate through each team
            for (String teamName : allTeams.keySet()) {
                HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);

                // Iterate through each player in the team
                for (String playerName : teamPlayers.keySet()) {
                    Statistics stats = teamPlayers.get(playerName);

                    // Write the player's data as a CSV row
                    writer.write(String.format("%s,%s,%s,%s,%d,%d,%d,%d,%d,%d,%d,%d,%d,%.2f,%d,%d,%d,%d,%d,%s\n",
                            teamName,                // Team name
                            playerName,              // Player name
                            stats.getDateOfBirth(),  // Player's date of birth
                            stats.getCollege(),      // College attended
                            stats.getJerseyNumber(), // Jersey number
                            stats.getGamesPlayed(),  // Number of games played
                            stats.getSeasonsPlayed(),// Number of seasons played
                            stats.getTeamsPlayedFor(),// Teams played for
                            stats.getPassingYards(), // Total passing yards
                            stats.getPassingTouchdowns(), // Total passing touchdowns
                            stats.getCompletedPasses(), // Completed passes
                            stats.getInterceptionsThrown(), // Interceptions thrown
                            stats.getTimesSacked(),  // Number of times sacked
                            stats.getAverageYardsPerAttempt(), // Average yards per attempt
                            stats.getLongestCompletedPass(), // Longest pass completed
                            stats.getLatestSeasonWins(), // Wins in latest season
                            stats.getCareerWins(),   // Total career wins
                            stats.getPlayoffAppearances(), // Number of playoff appearances
                            stats.getSuperBowlsWon(), // Number of Super Bowls won
                            stats.isInjured()));     // Injury status (Yes/No)
                }
            }

            // Print confirmation message
            System.out.println("Data successfully saved to " + fileName);
            return true; // Indicate success
        } catch (IOException e) { // Handle file writing errors
            System.out.println("An error occurred while saving the data to CSV: " + e.getMessage());
            return false; // Indicate failure
        }
    }
}


