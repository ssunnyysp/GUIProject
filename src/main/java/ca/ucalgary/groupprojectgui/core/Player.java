package ca.ucalgary.groupprojectgui.core;

/**
 * This abstract class represents a generic player, storing their name and statistics
 */
public abstract class Player {
    private String playerName; //Stores the player's name
    private Statistics stats;  //Stores the player's statistics

    /**
     * This is a constructor that initializes a player with a given name
     * @param playerName The player's name
     */
    public Player(String playerName) {
        this.playerName = playerName; //Initializes name
        this.stats = new Statistics(); //Initializes the player statistics
    }

    /**
     * This method returns the player's name.
     * @return The player's name.
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * This method returns the player's statistics
     * @return The statistics of the player
     */
    public Statistics getStats() {
        return stats;
    }

    /**s
     * Sets the player's statistics
     * @param stats The statistical data to be assigned to the player
     */
    public void setStats(Statistics stats) {
        this.stats = stats;
    }

    /**
     * Returns a string representation of the Player object
     * @return A formatted string displaying the player's name and statistics
     */
    @Override
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", stats=" + stats +
                '}';
    }
}
