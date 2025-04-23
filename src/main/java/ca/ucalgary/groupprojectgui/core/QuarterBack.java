package ca.ucalgary.groupprojectgui.core;

/**
 * This is a Quarterback class, a specialized type of Player (Inheritance/Extends)
 */
public class QuarterBack extends Player {
    private String teamName; // Stores the team name

    /**
     * This is a constructor that initializes a Quarterback with the players name and team
     * @param teamName   The Quarterbacks team
     * @param playerName The Quarterbacks name
     */
    public QuarterBack(String teamName, String playerName) {
        super(playerName); //Calls on the Player class (Parent) to initialize player name
        this.teamName = teamName; //Initializes team name
    }

    /**
     * This method returns the Quarterbacks name
     * @return The quarterback's name
     */
    public String getPlayerName() {
        return super.getPlayerName(); //Calls the inherited method from Player
    }

    /**
     * THis method returns the Quarterbacks team
     * @return The quarterback's team
     */
    public String getTeamName() {
        return teamName; //Returns team name
    }

    /**
     * Returns a string representation of the Quarterback object
     * @return A formatted string displaying the quarterback's name and team
     */
    @Override
    public String toString() {
        return "QuarterBack{" +
                "teamName='" + teamName + '\'' +
                '}';
    }

    /**
     * Compares Quarterback objects to another object to check if there are equal
     * @param o The object to compare with
     * @return true if both objects are equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //Checks if the objects are the same reference
        if (o == null || getClass() != o.getClass()) return false; //Checks if the object is of the same class
        QuarterBack that = (QuarterBack) o;
        return teamName.equals(that.teamName) && //Checks if player name and team name are equal
                getPlayerName().equals(that.getPlayerName());
    }

    /**
     * Generates a hash code for the Quarterback object
     * @return The hash code based on the team name and player name
     */
    @Override
    public int hashCode() {
        return 31 * teamName.hashCode() + getPlayerName().hashCode();
    }

    /**
     * This method overrides getStats from the Player class by simply calling the superclass method
     * @return The statistics of the quarterback
     */
    @Override
    public Statistics getStats() {
        return super.getStats();
    }
}