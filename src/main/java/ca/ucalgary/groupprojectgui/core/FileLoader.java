package ca.ucalgary.groupprojectgui.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static ca.ucalgary.groupprojectgui.core.Statistics.csvColumns.*;

/**
 * This class handles loading in data from a .csv file
 */
public class FileLoader {

    /**
     * This method read each line of the file, where each index seperated by commas is a different stat
     * @param fileName the file being read from
     * @return Data object is successful, otherwise null
     */
    public static Data load(String fileName) {
        Data data = new Data(); //Initializes Data object
        File file = new File(fileName); //Loads in file being read from

        //Checks if the file exists and can be read from
        if (!file.exists() || !file.canRead()) {
            System.out.println("File does not exist or cannot be read: " + fileName); //Outputs error message
            return null; //Returns null
        }

        //Attempts to read from the file
        try (Scanner scanner = new Scanner(file)) {
            //Skip the header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            //Reads each line of file until complete
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine(); //Store the line into a string
                String[] values = line.split(","); //Creates a String list that seperates at each comma

                //Extracts the data from the line
                String teamName = values[TEAM_NAME.ordinal()];
                String playerName = values[PLAYER_NAME.ordinal()];
                String dateOfBirth = values[DATE_OF_BIRTH.ordinal()];
                String college = values[COLLEGE.ordinal()];
                int jerseyNumber = Integer.parseInt(values[JERSEY_NUMBER.ordinal()]);
                int gamesPlayed = Integer.parseInt(values[GAMES_PLAYED.ordinal()]);
                int seasonsPlayed = Integer.parseInt(values[SEASONS_PLAYED.ordinal()]);
                int teamsPlayedFor = Integer.parseInt(values[TEAMS_PLAYED.ordinal()]);
                int passingYards = Integer.parseInt(values[PASSING_YARDS.ordinal()]);
                int passingTouchdowns = Integer.parseInt(values[PASSING_TOUCHDOWNS.ordinal()]);
                int completedPasses = Integer.parseInt(values[COMPLETED_PASSES.ordinal()]);
                int interceptionsThrown = Integer.parseInt(values[INTERCEPTIONS_THROWN.ordinal()]);
                int timesSacked = Integer.parseInt(values[TIMES_SACKED.ordinal()]);
                float yardsPerAttempt = Float.parseFloat(values[AVERAGE_YARDS.ordinal()]);
                int longestPass = Integer.parseInt(values[LONGEST_COMPLETED_PASS.ordinal()]);
                int latestSeasonWins = Integer.parseInt(values[LATEST_SEASON_WINS.ordinal()]);
                int careerWins = Integer.parseInt(values[CAREER_WINS.ordinal()]);
                int playoffAppearances = Integer.parseInt(values[PLAYOFF_APPEARANCES.ordinal()]);
                int superBowlsWon = Integer.parseInt(values[SUPER_BOWLS_WON.ordinal()]);
                String isInjured = values[INJURED.ordinal()];

                //Creates a new Statistics object with the received data
                Statistics stats = new Statistics(
                        dateOfBirth, college, jerseyNumber, gamesPlayed, seasonsPlayed, teamsPlayedFor,
                        passingYards, passingTouchdowns, completedPasses, interceptionsThrown,
                        timesSacked, yardsPerAttempt, longestPass, latestSeasonWins,
                        careerWins, playoffAppearances, superBowlsWon, isInjured
                );

                //Adds the team, player, and stats to the Data object
                data.storeTeamName(teamName);
                data.storePlayer(teamName, playerName);
                data.addPlayerStatistics(teamName, playerName, stats);
            }

            System.out.println("Data successfully loaded from " + fileName); //Outputs message if successful
            return data; //Returns data
        } catch (FileNotFoundException e) { //Handles any errors
            System.out.println("File not found: " + e.getMessage()); //Outputs error message
            return null; //Returns null
        } catch (Exception e) { //Handles any errors
            System.out.println("An error occurred while loading the file: " + e); //Outputs error message
            return null; //Returns null
        }
    }
}
