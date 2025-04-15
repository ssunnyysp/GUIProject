package ca.ucalgary.groupprojectgui.core;
import java.util.ArrayList;
import java.util.HashMap;


public class Data {
    private static final HashMap<String, HashMap<String, Statistics>> stats = new HashMap<>();
    private static final ArrayList<Team> teams = new ArrayList<>();
    private static final ArrayList<QuarterBack> quarterBacks = new ArrayList<>();

    /**
     *
     * @param teamName The name of the team to be stored.
     * @return True if the team was added successfully, false if the team already exists.
     */
    public boolean storeTeamName(String teamName) {
        if (!checkTeamExists(teamName)) {
            Team team = new Team(teamName);
            stats.put(teamName, new HashMap<>());
            teams.add(team);
            return true;
        }
        return false;
    }

    /**
     *
     * @param teamName The name of the team the player belongs to.
     * @param playerName The name of the player to be stored.
     * @return true if the player was added successfully, false otherwise.
     */
    public boolean storePlayer(String teamName, String playerName) {
        if (!checkTeamExists(teamName)) {
            return false;
        }

        if (!checkPlayerExists(teamName, playerName)) {
            QuarterBack qb = new QuarterBack(teamName, playerName);
            stats.get(teamName).put(playerName, new Statistics()); // Initialises empty stats for player
            quarterBacks.add(qb);
            return true;
        }
        return false;
    }

    /**
     *
     * @param teamName The name of the team to check.
     * @return true if the team exists, false otherwise.
     */
    //checks if team already exists in the system
    public boolean checkTeamExists(String teamName) {
        for (Team team : teams) {
            if (team.getTeamName().equals(teamName)) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     * @param teamName The name of the team to check.
     * @param playerName The name of the player to check.
     * @return true if the player exists, false if the team or player doesn't exist.
     */
    // Checks if a player already exists under a team name that has already been entered
    public boolean checkPlayerExists(String teamName, String playerName) {
        if (!checkTeamExists(teamName)) {
            return false;
        }

        HashMap<String, Statistics> teamPlayers = stats.get(teamName);
        return teamPlayers.containsKey(playerName);
    }

    /**
     *
     * @param teamName The name of the team.
     * @param playerName The name of the player.
     * @param statistics The statistics object to store.
     * @return true if the statistics were updated successfully, false if the team or player doesn't exist.
     */
    // Adds or updates stats for a player under a team name that has already been entered
    public boolean addPlayerStatistics(String teamName, String playerName, Statistics statistics) {
        if (!stats.containsKey(teamName)) {
            return false;
        }

        HashMap<String, Statistics> teamPlayers = stats.get(teamName);
        if (!teamPlayers.containsKey(playerName)) {
            return false;
        }

        teamPlayers.put(playerName, statistics);
        return true;
    }

    /**
     *
     * @param teamName The name of the team.
     * @param playerName The name of the player.
     * @return The Statistics object if found, null otherwise.
     */
    // Gets stats for a specified player in a team
    public Statistics getPlayerStatistics(String teamName, String playerName) {
        if (!stats.containsKey(teamName)) {
            return null;
        }
        return stats.get(teamName).get(playerName);
    }

    /**
     *
     * @param teamName The name of the team.
     * @return HashMap of player-statistics pairs, or null if the team doesn't exist.
     */
    public HashMap<String, Statistics> getTeamPlayer(String teamName) {
        return stats.get(teamName);
    }

    /**
     *
     * @return
     */
    public HashMap<String, HashMap<String, Statistics>> getAllTeams() {
        return stats;
    }

    /**
     *
     * @return
     */
    public HashMap<String, HashMap<String, Statistics>> getPlayers() {
        return stats;
    }
}
