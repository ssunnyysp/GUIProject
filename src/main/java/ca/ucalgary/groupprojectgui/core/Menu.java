package ca.ucalgary.groupprojectgui.core;
import ca.ucalgary.groupprojectgui.MainController;
import javafx.event.ActionEvent;

import java.io.File;
import java.util.*;

/**
 * This class handles all input from user, calling on other classes to make effective outputs
 * This class also handles the display of the menu to user
 */
public class Menu {
    public static Scanner SCANNER = null; //Initializes scanner to get user input
    private static Data data; //Initializes Data object that will manage all incoming data

    /**
     * Constructor for menu class
     * @param data Data object that manages user data
     */
    public Menu(Data data) {
        SCANNER = new Scanner(System.in);
        Menu.data = data;
    }


    private static final ArrayList<String> options = new ArrayList<>(); //Initializes a list to hold options
    static {
        //Appends the available options the user can choose from to the list
        options.add("Exit");
        options.add("Enter NFL Team Name");
        options.add("Add Player");
        options.add("Add Player Statistics");
        options.add("View Players Statistics");
        options.add("View Teams Quarterback Roster");
        options.add("View Injured Quarterbacks");
        options.add("View Top 5 Quarterbacks");
        options.add("View Quarterbacks who went to the same College");
        options.add("View Quarterbacks who have won a Superbowl");
        options.add("View Quarterbacks with the same Jersey Number");
        options.add("View Quarterback with Most Interceptions Thrown");
        options.add("View Quarterback with Most Times Sacked");
        options.add("Load");
        options.add("Save");
    }

    /**
     * This method creates a beginning message that is outputted when menu is first called
     */
    private static String beginningMessage = """
            NFL QuarterBack Tracker
            \tMenu Options
            """;

    /**
     * This is a static block that creates a formatted menu when called on
     */
    static {
        StringBuilder builder = new StringBuilder(); //Creates a StringBuilder
        builder.append(beginningMessage); //Appends beginning message to String builder
        for (int i = 0; i < options.size(); i++) { //Appends menu options
            builder.append(String.format("\t%d. %s\n", i, options.get(i)));
        }
        beginningMessage = builder.toString(); //Sets the beginning message variable to formatted menu
    }

    /**
     * This method runs menu, looping continuously and displaying menu options
     * Continuously loops until user enters 0
     */
    public void menuLoop() {
        while (true) {
            System.out.println(beginningMessage); //Outputs beginning message
            System.out.print("Enter Menu Choice: "); //Prompts user to enter a menu choice
            String choice = SCANNER.nextLine(); //Stores users input into a variable
            int option; //Initializes a option variable
            try {
                option = Integer.parseInt(choice); //Converts the user input into a integer
            } catch (NumberFormatException e) { //Catches any errors
                System.out.println("Invalid Choice\n");
                continue;
            }
            if (option == 0) { //Checks if user input is a 0 (exit)
                break;
            }
            if (option > 0 && option < options.size()) { //Handles cases were option chosen is valid
                System.out.printf("Option %d. selected %s%n", option, options.get(option));
                caseOptions(option); // Calls on option case file that handles menu functionality
            } else { // Handles all cases where option is invalid
                System.out.println("Invalid Option\n");
            }
            System.out.println("Press Enter to Continue");
            SCANNER.nextLine();
        }
    }

    /**
     * Handles all menu options inputted by user, calling on other methods to complete the task
     * @param option The option chosen by user
     */
    private void caseOptions(int option) {
        switch (option) {
            case 1 -> MenuEnterNewTeam();
            case 2 -> MenuEnterNewPlayer();
            case 3 -> MenuAddNewStatistics();
            case 4 -> MenuViewPlayerStatistics();
            case 5 -> MenuViewTeamsQuarterbackRoster();
            case 6 -> MenuViewInjuredQuarterbacks();
            case 7 -> MenuTop5Quarterbacks();
            case 8 -> MenuViewQuarterbacksWhoWentToSameCollege();
            case 9 -> MenuViewQuarterbacksWhoHaveWonASuperbowl();
            case 10 -> MenuViewSameJerseyNumber();
            case 11 -> MenuMostInterceptions();
            case 12 -> MenuMostSacked();
            case 13 -> Load();
            case 14 -> Save();
            default -> System.out.printf("Invalid %d option%n\n", option);
        }
    }

    /**
     * Saves all data to a file (.csv)
     */
    public static void Save() {
        String filename;
        do {
            System.out.print("Enter a File Name (.csv): ");
            filename = SCANNER.nextLine().trim();
        } while (filename.isEmpty());  // Keep asking until valid filename entered

        FileSaver.save(filename, data);  // Call on save class
    }

    /**
     * Loads data from a csv file
     */
    public void Load() {
        String filename;
        File file;
        do {
            do {
                System.out.print("Enter a File Name: ");
                filename = SCANNER.nextLine().trim().toLowerCase();
            } while (filename.isEmpty());  // Check for empty filename

            file = new File(filename);
        } while (!file.exists() || !file.canRead());  // Check file exists and is readable

        Data loadedData = FileLoader.load(filename);  // Calls on file loader file
        if (loadedData != null) {
            data = loadedData;  // Update with loaded data if successful
            System.out.println("Successfully loaded Data");
        }
    }



    /**
     * returns all the players that have won the Superbowl and displays the output
     */
    public void MenuViewQuarterbacksWhoHaveWonASuperbowl() {
        //landing/default page for the superbowl winners
        System.out.println("Super Bowl Winning Quarterbacks:\n");

        List<QuarterBack> winners = new ArrayList<>();

        //gets all teams and players from the data
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams();

        //Iterates through teams
        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName);

            //Iterates through players of given team
            for (String playerName : teamPlayers.keySet()) {
                Statistics stats = teamPlayers.get(playerName);

                //checks and displays player name and team if player has won at least one Super Bowl
                if (stats != null && stats.getSuperBowlsWon() > 0) {
                    QuarterBack qb = new QuarterBack(teamName, playerName);
                    qb.setStats(stats);
                    winners.add(qb);
                }
            }
        }
        //scenerio where no winning QBs entered in data
        if (winners.isEmpty()) {
            System.out.println("No Super Bowl winning quarterbacks found in database.");
            return;
        }

        winners.sort(QuarterbackComparator.bySuperBowls().reversed());

        for (QuarterBack qb : winners) {
            System.out.println("%s (%s) - %d Super Bowl(s) won\n");
            qb.getPlayerName();
            qb.getTeamName();
            qb.getStats().getSuperBowlsWon();
        }
    }

    /**
     * returns the players with the same jersey numbers
     */
    public void MenuViewSameJerseyNumber() {
        HashMap<Integer, List<QuarterBack>> jerseyMap = new HashMap<>();                    // creating a HashMap with the jerseys
        HashMap<String, HashMap<String, Statistics>> teams = data.getAllTeams();            // getting all the teams

        for (String team : teams.keySet()) {                                                // iterating through the teams
            HashMap<String, Statistics> players = data.getTeamPlayer(team);                 // creating a HashMap for players

            if (players != null) {
                for (String player : players.keySet()) {                                      // iterating through the players
                    Statistics stats = players.get(player);                                 // getting each player's stats

                    if (stats != null) {
                        QuarterBack newQB = new QuarterBack(team,player);                   // creating quarterback objects for each player
                        newQB.setStats(stats);                                              // storing their stats
                        int jersey = stats.getJerseyNumber();                               // accessing jersey numbers
                        jerseyMap.putIfAbsent(jersey, new ArrayList<>());                   // storing jersey numbers
                        jerseyMap.get(jersey).add(newQB);
                    }
                }
            }
        }

        List<Integer> sameJersey = new ArrayList<>();                                       // creating a list to store duplicates
        for (Map.Entry<Integer, List<QuarterBack>> entry : jerseyMap.entrySet()) {          // iterating through the jerseys
            if (entry.getValue().size() == 2) {                                             // checking if duplicates exist
                sameJersey.add(entry.getKey());                                             // adding it to the duplicates list
            }
        }

        if (sameJersey.isEmpty()) {                                                         // returning message for no duplicates
            System.out.println("No duplicate QuarterBacks found with same jersey number");
            return;
        }

        System.out.println("\n Players with the same jersey: ");
        for (int jersey : sameJersey) {                                                     // iterating through the duplicates
            List<QuarterBack> qbJersey = jerseyMap.get(jersey);
            qbJersey.sort(new QuarterbackComparator());
            System.out.println("\n Jersey number " + jersey + " : ");                       // header for duplicate outputs
            for (QuarterBack qb : qbJersey) {
                System.out.println(qb.getPlayerName());                                     // displaying duplicate jersey number players
            }
        }
    }

    /**
     * returns the quarterback with the most interceptions
     */
    public void MenuMostInterceptions() {
        HashMap<String,HashMap<String,Statistics>> allTeams = data.getAllTeams(); //Creates a variable to store all teams
        List<QuarterBack> allQBs = new ArrayList<>(); //Creates a variable to store all quarterbacks

        //Iterates thought all teams and players
        for (String team : allTeams.keySet()) { //Iterates through teams
            HashMap<String, Statistics> teamPlayers = allTeams.get(team);
            for (String playerName : teamPlayers.keySet()) { //Iterates through players
                Statistics stats = teamPlayers.get(playerName);
                if (stats != null) { //Checks if players statistics is not null
                    QuarterBack qb = new QuarterBack(team, playerName); //Creates new quarterback object with given team and name
                    qb.setStats(stats); //Adds stats
                    allQBs.add(qb); //Adds quarterback to list
                }
            }
        }

        //sorts by passing yards by descending order, using the comparator
        allQBs.sort(QuarterbackComparator.byInterceptions().reversed());

        //Outputs a display message
        System.out.println("Top Quarterback by Interceptions:");

        //display top quarterback based on quarterback list
        int count = Math.min(1, allQBs.size());

        //error handling if no QB stat is entered
        if (count == 0) {
            System.out.println("No Quarterbacks found");

        //displays the quarterback along with team name and interceptions thrown
        } else {
            for (int i = 0; i < count; i++) {
                QuarterBack qb = allQBs.get(i);
                //Displays information
                System.out.printf("%d. %s (%s) - %,d Interceptions\n",
                        i+1,
                        qb.getPlayerName(),
                        qb.getTeamName(),
                        qb.getStats().getInterceptionsThrown());
            }
        }
    }

    /**
     * returns Quarterbacks that have gone to the same college specified by user
     */
    public void MenuViewQuarterbacksWhoWentToSameCollege() {

        //Asks user for the college name to look for
        System.out.print("Enter College Name: ");
        String collegeName = SCANNER.nextLine();
        if (collegeName == null || collegeName.isBlank()) {
            System.out.println("Invalid College Name");
            return;
        }

        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams(); //Creates a variable storing all teams
        List<QuarterBack> allQBs = new ArrayList<>(); //Creates a variable to store all quarterbacks based on same college

        //Iterates through all teams
        for (String team : allTeams.keySet()) {
            HashMap<String, Statistics> players = allTeams.get(team); //Gets players
            for (String playerName : players.keySet()) { //Iterates through all players
                Statistics stats = players.get(playerName); //Gets player stats
                if (stats != null) { //Checks if stats is null/empty
                    if (stats.getCollege().equalsIgnoreCase(collegeName)) { //Checks if the players college equals college given
                        QuarterBack qb = new QuarterBack(team, playerName); //Creates new quarterback object
                        qb.setStats(stats); //Adds stats
                        allQBs.add(qb); //Adds quarterback to list
                    }
                }
            }
        }

        //Handles any case where no quarterback from the given college is found
        if (allQBs.isEmpty()) {
            System.out.println("No Quarterbacks found from college " + collegeName);
        } else {
            allQBs.sort(QuarterbackComparator.byCollege().reversed()); //Order quarterbacks alphabetically
            System.out.println("Quarterbacks from " + collegeName + ":"); //Outputs display message
            for (QuarterBack qb : allQBs) { //Iterates thought quarterbacks
                System.out.printf("- %s (%s)%n",qb.getPlayerName(),qb.getTeamName()); //Outputs quarterback, with name and NFL team
            }
        }
    }


    /**
     * returns the Top 5 Quarterbacks based on passing yards
     */
    public void MenuTop5Quarterbacks() {
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams(); //Creates a variable storing all teams
        List<QuarterBack> allQBs = new ArrayList<>(); //Creates a variable to store all quarterbacks with statistics

        //Iterates thought all teams
        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName); //Gets all players from given team
            for (String playerName : teamPlayers.keySet()) { //Iterates through all players
                Statistics stats = teamPlayers.get(playerName); //Gets players statistics
                if (stats != null) { //Checks if statistics is null/empty
                    QuarterBack qb = new QuarterBack(teamName, playerName); //Creates new quarterback object with given team and name
                    qb.setStats(stats); //Adds stats
                    allQBs.add(qb); //Adds quarterback to list
                }
            }
        }

        //Sorts all quarterbacks in the list by passing yards in descending order, using the comparator
        allQBs.sort(QuarterbackComparator.byPassingYards().reversed());

        //Displays a message
        System.out.println("Top 5 Quarterbacks by Passing Yards:\n");

        //Displays top 5 quarterback or all if less than 5 exist
        int count = Math.min(5, allQBs.size());
        if (count == 0) { //error handling if no QB stat is entered
            System.out.println("No Quarterbacks found");
        } else {
            for (int i = 0; i < count; i++) { //Iterates though through the top 5 quarterbacks
                QuarterBack qb = allQBs.get(i);
                System.out.printf("%d. %s (%s) - %,d yards\n", //Displays quarterback information, including name, team, and passing yards
                        i+1,
                        qb.getPlayerName(),
                        qb.getTeamName(),
                        qb.getStats().getPassingYards());
            }
        }
    }


    /**
     * returns all injured quarterbacks from database
     */
    public void MenuViewInjuredQuarterbacks() {
        HashMap<String, HashMap<String, Statistics>> allTeams = data.getAllTeams(); //Creates a variable storing all teams
        List<QuarterBack> allQBs = new ArrayList<>(); //Creates a variable to store all quarterbacks with statistics

        //Iterates thought all teams
        for (String teamName : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(teamName); //Gets all players from given team
            for (String playerName : teamPlayers.keySet()) { //Iterates through all players
                Statistics stats = teamPlayers.get(playerName); //Gets players statistics
                if (stats != null && stats.isInjured() != null && stats.isInjured().equalsIgnoreCase("yes") ) { //Checks if statistics is null/empty and if player is injured
                    QuarterBack qb = new QuarterBack(teamName, playerName); //Creates new quarterback object with given team and name
                    qb.setStats(stats); //Adds stats
                    allQBs.add(qb); //Adds quarterback to list
                }
            }
        }

        //Displays a message
        System.out.println("Injured Quarterbacks:\n");

        if (allQBs.isEmpty()) { //Handles any case where no quarterbacks are found
            System.out.println("No quarterbacks found."); //Outputs a message
            return;
        }
        for (QuarterBack qb : allQBs) { //Iterates through all injured quarterbacks
            System.out.printf("%s (%s)%n", //Displays quarterback information, including name and team
                    qb.getPlayerName(),
                    qb.getTeamName()
            );
        }
    }

    /**
     * returns a specific teams quarterback roster
     */
    public void MenuViewTeamsQuarterbackRoster() {
        String teamName = getTeamName(); //Gets the teams name from the user
        if (!data.checkTeamExists(teamName)) { //checks if the team name is in dataset
            System.out.println("Team " + teamName + " does not exist. Please add it first."); //Outputs a message if team doesnt exist
            return;
        }
        //checks if players are assigned to the team in dataset
        HashMap<String, Statistics> teamPlayers = data.getPlayers().get(teamName);
        if (teamPlayers.isEmpty()) { //Handles any case where team has no quarterbacks
            System.out.println("No Quarterbacks found for team " + teamName);
            return;
        }

        //Outputs display message
        System.out.println("Quarterbacks for team " + teamName + ":");
        for (String player : teamPlayers.keySet()) { //Iterates though players of the team
            System.out.println(player); //Outputs the players name
        }
    }

    /**
     * This method allows user to view statistics, specific to a team and player
     */
    public void MenuViewPlayerStatistics() {
        String teamName = getTeamName(); //Gets team name from user
        if (!data.checkTeamExists(teamName)) { //Checks if team name exists already, outputting an error message if not
            System.out.println("Team " + teamName + " does not exist. Please add it first.");
            return;
        }
        String playerName = getPlayerName(); //Gets player name from user
        if (!data.checkPlayerExists(teamName, playerName)) { //Checks if player name exists, if not, outputting an error message if not
            System.out.println("Player " + playerName + " does not exist in team " + teamName + ". Please add it first.");
            return;
        }

        Statistics statistics = data.getPlayerStatistics(teamName, playerName); //Creates a statistics object and gets the players statistics
        if (statistics.getDateOfBirth() == null) { //Handles all cases where statistics is empty
            System.out.println("Player " + playerName + " in team " + teamName + " has no statistics. Please add it first.");
            return;
        }
        //The following code outputs the statistics
        System.out.println("Player " + playerName + " statistics:");
        System.out.println("Date of Birth: " + statistics.getDateOfBirth());
        System.out.println("College Played For: " + statistics.getCollege());
        System.out.println("Jersey Number (Latest Season): " + statistics.getJerseyNumber());
        System.out.println("Number of Games Played (Career): " + statistics.getGamesPlayed());
        System.out.println("Number of Season Played (Career): " + statistics.getSeasonsPlayed());
        System.out.println("Number of Teams Played for (Career): " + statistics.getTeamsPlayedFor());
        System.out.println("Passing Yards (Latest Season): " + statistics.getPassingYards());
        System.out.println("Passing Touchdowns (Latest Season): " + statistics.getPassingTouchdowns());
        System.out.println("Completed Passes (Latest Season): " + statistics.getCompletedPasses());
        System.out.println("Interceptions Thrown (Latest Season): " + statistics.getInterceptionsThrown());
        System.out.println("Number of Times Sacked (Latest Season): " + statistics.getTimesSacked());
        System.out.println("Average Yards per Attempt (Latest Season): " + statistics.getAverageYardsPerAttempt());
        System.out.println("Longest Completed Pass (Latest Season): " + statistics.getLongestCompletedPass());
        System.out.println("Wins (Latest Season): " + statistics.getLatestSeasonWins());
        System.out.println("Wins (Career): " + statistics.getCareerWins());
        System.out.println("Playoff Appearances (Career): " + statistics.getPlayoffAppearances());
        System.out.println("SuperBowls Won (Career): " + statistics.getSuperBowlsWon());
        System.out.println("Is Injured: " + statistics.isInjured());
    }

    /**
     * This method adds new statistics specific to a given team and player
     */
    public void MenuAddNewStatistics() {
        String teamName = getTeamName(); //Gets team name from player
        if (!data.checkTeamExists(teamName)) { //Checks if team name exists, if not, outputting an error message
            System.out.println("Team " + teamName + " does not exist. Please add it first.");
            return;
        }
        String playerName = getPlayerName(); //Gets player name from player
        if (!data.checkPlayerExists(teamName, playerName)) { //Checks if player name exists, if not, outputting an error message
            System.out.println("Player " + playerName + " does not exist in team " + teamName + ". Please add it first.");
            return;
        }
        Statistics statistics = getPlayerStatistics(); //Gets statistics from user
        if (data.addPlayerStatistics(teamName, playerName, statistics)) { //Checks if player does not have statistics already
            System.out.println("Player " + playerName + " of team " + teamName + " statistics added.");
        } else { //Handles all cases where player already has statistics
            System.out.println("Failed to add player " + playerName + " statistics to team.");
        }
    }

    /**
     * returns the player with the most sacks
     */
    public void MenuMostSacked(){
        HashMap<String,HashMap<String,Statistics>> allTeams = data.getAllTeams(); //Creates a variable to store all teams
        List<QuarterBack> allQBs = new ArrayList<>(); //Creates a variable to most sacked quarterbacks

        //Iterates through all teams
        for (String team : allTeams.keySet()) {
            HashMap<String, Statistics> teamPlayers = allTeams.get(team); //Gets players for team
            for (String playerName : teamPlayers.keySet()) { //Iterates through all players
                Statistics stats = teamPlayers.get(playerName); //Gets players statistics
                if (stats != null) { //Checks if statistics is null/empty
                    QuarterBack qb = new QuarterBack(team, playerName); //Creates new quarterback object with given name and team
                    qb.setStats(stats); //Adds statistics
                    allQBs.add(qb); //Adds quarterbackt to list
                }
            }
        }

        //Sort by sacks in descending order
        allQBs.sort(QuarterbackComparator.bySacks().reversed());

        //Outputs a display message
        System.out.println("Top Quarterback by Sacks:\n");

        //Display top quarterback with most sacks
        int count = Math.min(1, allQBs.size());
        //Error handling if no QB stat is entered
        if (count == 0) {
            System.out.println("No Quarterbacks found"); //Outputs error message
        } else {
            for (int i = 0; i < count; i++) {
                QuarterBack qb = allQBs.get(i);
                //Outputs player with most sacks along with their team name and number of sacks
                System.out.printf("%d. %s (%s) - %,d Sacks\n",
                        i+1,
                        qb.getPlayerName(),
                        qb.getTeamName(),
                        qb.getStats().getTimesSacked()
                );
            }
        }
    }

    /**
     * Method that asks user for statistical input
     * @return Statistical object that contains statistical data, or null if error
     */
    private Statistics getPlayerStatistics() {
        try {
            //Asks statistical questions and store the input into variables
            System.out.println("Enter Date of Birth: ");
            String dateOfBirth = SCANNER.nextLine().trim();
            System.out.println("Player's Jersey Number (Latest Season): ");
            int jerseyNumber = Integer.parseInt(SCANNER.nextLine());
            System.out.println("College Played For: ");
            String collegePlayedFor = SCANNER.nextLine().trim();
            System.out.println("Enter Number of Games Played (Career): ");
            int gamesPlayed = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Season Played (Career): ");
            int seasonsPlayed = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Teams Played for (Career): ");
            int teamsPlayedFor = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Passing Yards (Latest Season): ");
            int passingYards = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Passing Touchdowns (Latest Season): ");
            int passingTouchdowns = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Completed Passes (Latest Season):");
            int completedPasses = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Interceptions Thrown (Latest Season): ");
            int interceptionsThrown = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Times Sacked (Latest Season): ");
            int timesSacked = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Average Yards per Attempt (Latest Season): ");
            double averageYardsPerAttempt = Double.parseDouble(SCANNER.nextLine());
            System.out.println("Enter Longest Completed Pass (Latest Season): ");
            int longestCompletedPass = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Wins (Latest Season): ");
            int latestSeasonWins = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Wins (Career): ");
            int careerWins = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of Playoff Appearances (Career): ");
            int playoffAppearances = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Enter Number of SuperBowls won (Career): ");
            int superBowlsWon = Integer.parseInt(SCANNER.nextLine());
            System.out.println("Is the player injured? (True or False): ");
            String isInjured = SCANNER.nextLine().trim();
            return new Statistics( //Creates a Statistical object
                    dateOfBirth, collegePlayedFor, jerseyNumber, gamesPlayed, seasonsPlayed, teamsPlayedFor,
                    passingYards, passingTouchdowns, completedPasses, interceptionsThrown,
                    timesSacked, averageYardsPerAttempt, longestCompletedPass, latestSeasonWins,
                    careerWins, playoffAppearances, superBowlsWon, isInjured
            );
        } catch (Exception e) { //Handles any case where the input is invalid and a error is thrown
            System.out.println("Invalid input");
            return null;
        }
    }

    /**
     * Handles case where user chooses to add player name
     */
    public void MenuEnterNewPlayer() {
        String teamName = getTeamName(); //Gets team name from user
        if (teamName.equals("0")) { //Checks if input is 0 (exit)
            return;
        }
        if (!data.checkTeamExists(teamName)) { //Checks if team exists in data, promoting user to add team first if not
            System.out.println("Team " + teamName + " does not exist. Please add the team first.");
            return;
        }
        String playerName = getPlayerName(); //Gets player name from user
        if (!data.storePlayer(teamName, playerName)) { //Checks if player name for given team exists in data
            System.out.println("Player " + playerName + " already exists in team " + teamName + ". Try again or enter 0 to exit.");
        } else { //Handles cases where player name does not exist in data
            data.storePlayer(teamName, playerName);
            System.out.println("Player " + playerName + " added to team " + teamName + ".");
        }
    }

    /**
     * Handles case where user chooses to add a team
     */
    public void MenuEnterNewTeam() {
        String teamName = getTeamName(); //Gets team name from user
        if (teamName.equals("0")) { //Checks if input is a 0 (exit)
            return;
        }
        if (data.storeTeamName(teamName)) {  //Checks if team exists and adds team name to data is not
            System.out.println("Team " + teamName + " has been stored.");
        } else { //Handles cases were name team already exists in data
            System.out.println("Team " + teamName + " already exists. Try again or enter 0 to exit.");
        }
    }

    /**
     * Gets a team name input from user
     * @return A team name
     */
    public String getTeamName() {
        System.out.print("Enter Team Name: "); //Asks user for team name
        String teamName;
        do { //Continues to ask user for input as long as input is empty
            teamName = SCANNER.nextLine().trim();
        } while (teamName.isEmpty());
        return teamName;
    }


    /**
     * Gets a player name input from the user
     * @return A players name
     */
    public String getPlayerName() {
        System.out.print("Enter Players name: "); //Asks user for name
        String playerName;
        do { //Continues to ask user for input as long as input is empty
            playerName = SCANNER.nextLine().trim();
        } while (playerName.isEmpty());
        return playerName;
    }
}
