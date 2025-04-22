package ca.ucalgary.groupprojectgui.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static ca.ucalgary.groupprojectgui.core.Statistics.csvColumns.*;


public class FileLoader {

    public static Data load(String fileName) {
        Data data = new Data();
        File file = new File(fileName);

        // Check if the file exists and can be read
        if (!file.exists() || !file.canRead()) {
            System.out.println("File does not exist or cannot be read: " + fileName);
            return null;
        }

        try (Scanner scanner = new Scanner(file)) {
            // Skip the header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            // Read each line of the file
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");

                // Extract data from the CSV line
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

                // Create a Statistics object
                Statistics stats = new Statistics(
                        dateOfBirth, college, jerseyNumber, gamesPlayed, seasonsPlayed, teamsPlayedFor,
                        passingYards, passingTouchdowns, completedPasses, interceptionsThrown,
                        timesSacked, yardsPerAttempt, longestPass, latestSeasonWins,
                        careerWins, playoffAppearances, superBowlsWon, isInjured
                );

                // Add the team and player to the Data object
                data.storeTeamName(teamName);
                data.storePlayer(teamName, playerName);
                data.addPlayerStatistics(teamName, playerName, stats);
            }

            System.out.println("Data successfully loaded from " + fileName);
            return data;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("An error occurred while loading the file: " + e);
            return null;
        }
    }
}
