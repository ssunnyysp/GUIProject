package ca.ucalgary.groupprojectgui.core;

/**
 * This class represents a QuarterBack, which is a specialized type of Player (Inheritance/Extends)
 */
public class QuarterBack extends Player {
    private String teamName; // Stores the name of the team the quarterback belongs to

    /**
     * Constructor to initialize a QuarterBack with a team name and player name.
     * @param teamName   The name of the team the quarterback plays for.
     * @param playerName The name of the quarterback.
     */
    public QuarterBack(String teamName, String playerName) {
        super(playerName); // Calls the constructor of the Player class
        this.teamName = teamName;
    }

    /**
     * Returns the player's name by calling the inherited method from Player.
     * @return The quarterback's name.
     */
    public String getPlayerName() {
        return returnPlayerName();
    }

    public String getTeamName() {
        return teamName;
    }


    /**
     * Returns a string representation of the QuarterBack object.
     * @return A formatted string displaying the quarterback's team name.
     */
    @Override
    public String toString() {
        return "QuarterBack{" +
                "teamName='" + teamName + '\'' +
                '}';
    }

    /**
     * Compares this QuarterBack object to another object for equality.
     * Two quarterbacks are considered equal if they belong to the same team and have the same name.
     * @param o The object to compare with.
     * @return true if both objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Check if the objects are the same reference
        if (o == null || getClass() != o.getClass()) return false; // Ensure the object is of the same class
        QuarterBack that = (QuarterBack) o;
        return teamName.equals(that.teamName) &&
                getPlayerName().equals(that.getPlayerName());
    }

    /**
     * Generates a hash code for the QuarterBack object.
     * @return The hash code computed based on the team name and player name.
     */
    @Override
    public int hashCode() {
        return 31 * teamName.hashCode() + getPlayerName().hashCode();
    }

    /**
     * Retrieves the statistics associated with the quarterback.
     * This method overrides getStats from the Player class but simply calls the superclass method.
     * @return The statistics of the quarterback.
     */
    @Override
    public Statistics getStats() {
        return super.getStats();
    }
}