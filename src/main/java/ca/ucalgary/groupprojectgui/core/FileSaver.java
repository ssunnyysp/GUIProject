package ca.ucalgary.groupprojectgui.core;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * This class handles saving data to a .csv file
 */
public class FileSaver {

    /**
     * Saves the provided statistical data to a .csv file
     * @param fileName The name of the file where the data will be saved, including .csv at the end
     * @param data The Data object containing all teams, players, and statistics
     * @return True if the file was successfully saved, otherwise false
     */
    public static boolean save(String fileName, Data data) {
        try (FileWriter writer = new FileWriter(fileName)) { //Open the file for writing

            //Writes a header to the file of all the statistical information
            writer.write("Team,Player,DateOfBirth,College,JerseyNumber,GamesPlayed,SeasonsPlayed,TeamsPlayedFor,PassingYards,PassingTouchdowns,CompletedPasses,InterceptionsThrown,TimesSacked,YardsPerAttempt,LongestPass,LatestSeasonWins,CareerWins,PlayoffAppearances,SuperBowlsWon,Injured\n");

            //Stores all teams into a variable
            HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();

            //Iterate through each team
            for (String teamName : allTeams.keySet()) {
                HashMap<String, Statistics> teamPlayers = allTeams.get(teamName); //Gets the players for the given team

                //Iterate through each player in the team
                for (String playerName : teamPlayers.keySet()) {
                    Statistics stats = teamPlayers.get(playerName); //Gets the stats for the given player

                    //Write the player's data into a singular row seperated by commas
                    writer.write(String.format("%s,%s,%s,%s,%d,%d,%d,%d,%d,%d,%d,%d,%d,%.2f,%d,%d,%d,%d,%d,%s\n",
                            //Writes all the players statistical information to the file
                            teamName,
                            playerName,
                            stats.getDateOfBirth(),
                            stats.getCollege(),
                            stats.getJerseyNumber(),
                            stats.getGamesPlayed(),
                            stats.getSeasonsPlayed(),
                            stats.getTeamsPlayedFor(),
                            stats.getPassingYards(),
                            stats.getPassingTouchdowns(),
                            stats.getCompletedPasses(),
                            stats.getInterceptionsThrown(),
                            stats.getTimesSacked(),
                            stats.getAverageYardsPerAttempt(),
                            stats.getLongestCompletedPass(),
                            stats.getLatestSeasonWins(),
                            stats.getCareerWins(),
                            stats.getPlayoffAppearances(),
                            stats.getSuperBowlsWon(),
                            stats.isInjured()));
                }
            }

            //Outputs a conformation message if save was successful
            System.out.println("Data successfully saved to " + fileName);
            return true; //Returns true
        } catch (IOException e) { //Handles any error that may occur
            System.out.println("An error occurred while saving the data to CSV: " + e.getMessage()); //Outputs error message
            return false; //Returns false
        }
    }
}


