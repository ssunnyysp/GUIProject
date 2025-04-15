package ca.ucalgary.groupprojectgui.core;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Represents a football team with a name and a list of quarterbacks.
 */
public class Team {
    private String teamName; // The name of the team
    private HashMap<String, QuarterBack> quarterbacks; // Stores quarterbacks by name
    private ArrayList<Team> allTeams; // A list of all teams

    /**
     * Constructor to create a team with a given name.
     * @param teamName The name of the team
     */
    public Team (String teamName) {
        this.teamName = teamName;
        this.quarterbacks = new HashMap<>();
    }

    /**
     * Returns the name of the team.
     * @return The team's name
     */
    public String getTeamName() {
        return teamName;
    }

    /**
     * Checks if two teams are equal based on their name.
     * @param o The object to compare with
     * @return True if the teams have the same name, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return teamName.equals(team.teamName);
    }

    /**
     * Generates a hash code for the team using its name.
     * @return The hash code of the team
     */
    @Override
    public int hashCode() {
        return teamName.hashCode();
    }

    /**
     * Returns a string representation of the team.
     * @return A string containing the team's name and its quarterbacks
     */
    @Override
    public String toString() {
        return "Team{" +
                "teamName='" + teamName + '\'' +
                ", quarterbacks=" + quarterbacks +
                ", allTeams=" + allTeams +
                '}';
    }
}
