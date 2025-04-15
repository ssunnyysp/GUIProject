package ca.ucalgary.groupprojectgui.core;

/**
 * This abstract class represents a generic player, storing their name and statistics.
 */
public abstract class Player {
    private String playerName; // Stores the player's name
    private Statistics stats;  // Stores the player's statistical data

    /**
     * Constructor to initialize a player with a given name
     * @param playerName The name of the player.
     */
    public Player(String playerName) {
        this.playerName = playerName;
        this.stats = new Statistics();
    }

    /**
     * Returns the player's name.
     * @return The player's name.
     */
    public String returnPlayerName() {
        return playerName;
    }

    /**
     * Returns the player's statistics
     * @return The Statistics object associated with the player.
     */
    public Statistics getStats() {
        return stats;
    }

    /**s
     * Sets the player's statistics.
     * @param stats The new Statistics object to be assigned to the player.
     */
    public void setStats(Statistics stats) {
        this.stats = stats;
    }

    /**
     * Returns a string representation of the Player object.
     * @return A formatted string displaying the player's name and statistics.
     */
    @Override
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", stats=" + stats +
                '}';
    }
}
