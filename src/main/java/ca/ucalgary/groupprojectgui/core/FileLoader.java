package ca.ucalgary.groupprojectgui.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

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
                String teamName = values[0];
                String playerName = values[1];
                String dateOfBirth = values[2];
                String college = values[3];
                int jerseyNumber = Integer.parseInt(values[4]);
                int gamesPlayed = Integer.parseInt(values[5]);
                int seasonsPlayed = Integer.parseInt(values[6]);
                int teamsPlayedFor = Integer.parseInt(values[7]);
                int passingYards = Integer.parseInt(values[8]);
                int passingTouchdowns = Integer.parseInt(values[9]);
                int completedPasses = Integer.parseInt(values[10]);
                int interceptionsThrown = Integer.parseInt(values[11]);
                int timesSacked = Integer.parseInt(values[12]);
                double yardsPerAttempt = Double.parseDouble(values[13]);
                int longestPass = Integer.parseInt(values[14]);
                int latestSeasonWins = Integer.parseInt(values[15]);
                int careerWins = Integer.parseInt(values[16]);
                int playoffAppearances = Integer.parseInt(values[17]);
                int superBowlsWon = Integer.parseInt(values[18]);
                String isInjured = values[19];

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
