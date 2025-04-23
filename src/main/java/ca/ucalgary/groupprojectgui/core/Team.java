package ca.ucalgary.groupprojectgui.core;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * This class represents a NFL team with a name and a list of quarterbacks
 */
public class Team {
    private String teamName; //Initializes the name of the team
    private HashMap<String, QuarterBack> quarterbacks; //Initializes a variable to store quarterbacks

    /**
     * This method is a constructor to create a team with a given name.
     * @param teamName The name of the team
     */
    public Team (String teamName) {
        this.teamName = teamName; //Initializes the team name
        this.quarterbacks = new HashMap<>(); //Initialized a list for quarterbacks
    }

    /**
     * Thus method returns the name of the team
     * @return The team's name
     */
    public String getTeamName() {
        return teamName;
    }

    /**
     * Compares Team objects to another object to check if there are equal
     * @param o The object to compare with
     * @return True if both objects are equal, otherwise false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; //Checks if the objects are the same reference
        if (o == null || getClass() != o.getClass()) return false; //Checks if the object is of the same class
        Team team = (Team) o;
        return teamName.equals(team.teamName); //Checks if team name is equal
    }

    /**
     * Generates a hash code for the Team object
     * @return The hash code based on the team name
     */
    @Override
    public int hashCode() {
        return teamName.hashCode();
    }

    /**
     * Returns a string representation of the Team object
     * @return A formatted string displaying the team's name and quarterbacks
     */
    @Override
    public String toString() {
        return "Team{" +
                "teamName='" + teamName + '\'' +
                ", quarterbacks=" + quarterbacks +
                '}';
    }
}
