package ca.ucalgary.groupprojectgui.core;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * This class is used to store all statistical data and retrieve it as needed
 */
public class Data {
    private static final HashMap<String, HashMap<String, Statistics>> stats = new HashMap<>(); //Initializes a final HashMap that stores all statistical information
    private static final ArrayList<Team> teams = new ArrayList<>(); //Initializes a variable to store teams
    private static final ArrayList<QuarterBack> quarterBacks = new ArrayList<>(); //Initializes a variable to store quarterbacks

    /**
     * This method stores a given team name
     * @param teamName team name
     * @return True if the team was added successfully, otherwise false
     */
    public boolean storeTeamName(String teamName) {
        if (!checkTeamExists(teamName)) { //Checks it team does not exist yet
            Team team = new Team(teamName); //Creates new team with given name
            stats.put(teamName, new HashMap<>()); //Stores team name
            teams.add(team); //Stores team name
            return true; //Returns true
        }
        return false; //Returns false if team is already stored
    }

    /**
     * This method stores a given player
     * @param teamName team name
     * @param playerName player name
     * @return true if the player was added successfully, otherwise false
     */
    public boolean storePlayer(String teamName, String playerName) {
        if (!checkTeamExists(teamName)) { //Checks if team is stored
            return false; //Returns false
        }

        if (!checkPlayerExists(teamName, playerName)) { //Checks if player is stored
            QuarterBack qb = new QuarterBack(teamName, playerName); //Creates new quarterback object with given team and player name
            stats.get(teamName).put(playerName, new Statistics()); //Initialises empty stats for player
            quarterBacks.add(qb); //Add quarterback to list
            return true; //Returns true
        }
        return false; //Returns false if team is not stored or player is already stored
    }

    /**
     * This method checks if the team is stored yet or not
     * @param teamName team name to check
     * @return true if the team exists, otherwise false
     */
    public boolean checkTeamExists(String teamName) {
        for (Team team : teams) { //Iterate through all teams stored
            if (team.getTeamName().equals(teamName)) { //Checks if given team is equal to any of the stored ones
                return true; //Returns true
            }
        }
        return false; //Returns false if team does not exist
    }

    /**
     * This method checks if the player is stored yet or not
     * @param teamName team name to check
     * @param playerName player name to check
     * @return true if the player exists, false if the team or player does not exist
     */
    public boolean checkPlayerExists(String teamName, String playerName) {
        if (!checkTeamExists(teamName)) { //Checks if team is stored
            return false; //Returns false
        }
        HashMap<String, Statistics> teamPlayers = stats.get(teamName); //Checks players for team
        return teamPlayers.containsKey(playerName); //Checks if player is stored in given team
    }

    /**
     * This method updates or adds statistics to a given player
     * @param teamName team name
     * @param playerName player name
     * @param statistics statistics to add
     * @return true if the statistics were updated successfully, false if the team or player doesn't exist.
     */
    public boolean addPlayerStatistics(String teamName, String playerName, Statistics statistics) {
        if (!stats.containsKey(teamName)) { //Checks if team exists
            return false; //Returns false
        }

        HashMap<String, Statistics> teamPlayers = stats.get(teamName); //Gets players of given team
        if (!teamPlayers.containsKey(playerName)) { //Checks if player exists in given team
            return false; //Return false
        }

        teamPlayers.put(playerName, statistics); //Adds statistics to player specific to a team
        return true; //Returns true
    }

    /**
     * This method gets the statistics of a given player
     * @param teamName team name
     * @param playerName player name
     * @return The Statistics object if found, null otherwise
     */
    public Statistics getPlayerStatistics(String teamName, String playerName) {
        if (!stats.containsKey(teamName)) { //Checks if team exists
            return null; //returns null
        }
        return stats.get(teamName).get(playerName); //Returns the statistics of the given player specific to a team
    }

    /**
     * This method returns the players and statistics of a given team
     * @param teamName team name
     * @return HashMap of player-statistics pairs, or null if the team does not exist
     */
    public HashMap<String, Statistics> getTeamPlayer(String teamName) {
        return stats.get(teamName);
    }

    /**
     * This method gets all teams stored along with its players
     * @return list of teams and players
     */
    public HashMap<String, HashMap<String, Statistics>> getAllTeams() {
        return stats;
    }

    /**
     * This method gets all teams stored along with its players
     * @return list of teams and players
     */
    public HashMap<String, HashMap<String, Statistics>> getPlayers() {
        return stats;
    }
}
