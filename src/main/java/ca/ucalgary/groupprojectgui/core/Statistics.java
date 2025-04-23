package ca.ucalgary.groupprojectgui.core;

/**
 * This class stores and manages the statistical data for all teams and quarterbacks
 */
public class Statistics {
    //Initializes the statistical data for the Quarterback's personal and career information
    private final String dateOfBirth;
    private final String college;
    private int jerseyNumber;
    private int gamesPlayed;
    private int seasonsPlayed;
    private int teamsPlayedFor;
    private int passingYards;
    private int passingTouchdowns;
    private int completedPasses;
    private int interceptionsThrown;
    private int timesSacked;
    private double averageYardsPerAttempt;
    private int longestCompletedPass;
    private int latestSeasonWins;
    private int careerWins;
    private int playoffAppearances;
    private int superBowlsWon;
    private String isInjured;

    /**
     * This is an Enum used for defining the indexes within the .csv files (Reduced magic numbers)
     */
    public enum csvColumns {
        //The position of the string represents its index (ie- TEAM_NAME index 0)
        TEAM_NAME,
        PLAYER_NAME,
        DATE_OF_BIRTH,
        COLLEGE,
        JERSEY_NUMBER,
        GAMES_PLAYED,
        SEASONS_PLAYED,
        TEAMS_PLAYED,
        PASSING_YARDS,
        PASSING_TOUCHDOWNS,
        COMPLETED_PASSES,
        INTERCEPTIONS_THROWN,
        TIMES_SACKED,
        AVERAGE_YARDS,
        LONGEST_COMPLETED_PASS,
        LATEST_SEASON_WINS,
        CAREER_WINS,
        PLAYOFF_APPEARANCES,
        SUPER_BOWLS_WON,
        INJURED;
    }

    /**
     * This method is the constructor that sets all stats to default values
     */
    public Statistics() {
        //Initializes the statistical data to default values
        this.dateOfBirth = null;
        this.college = null;
        this.jerseyNumber = 0;
        this.gamesPlayed = 0;
        this.seasonsPlayed = 0;
        this.teamsPlayedFor = 0;
        this.passingYards = 0;
        this.passingTouchdowns = 0;
        this.completedPasses = 0;
        this.interceptionsThrown = 0;
        this.timesSacked = 0;
        this.averageYardsPerAttempt = 0.0;
        this.longestCompletedPass = 0;
        this.latestSeasonWins = 0;
        this.careerWins = 0;
        this.playoffAppearances = 0;
        this.superBowlsWon = 0;
        this.isInjured = null;
    }

    /**
     * This method is a constructor that sets all statistics using given parameters
     */
    public Statistics(String dateOfBirth, String college, int jerseyNumber, int gamesPlayed, int seasonsPlayed,
                      int teamsPlayedFor, int passingYards, int passingTouchdowns, int completedPasses,
                      int interceptionsThrown, int timesSacked, double averageYardsPerAttempt, int longestCompletedPass,
                      int latestSeasonWins, int careerWins, int playoffAppearances, int superBowlsWon, String isInjured) {
        //Initializes statistical data
        this.dateOfBirth = dateOfBirth;
        this.college = college;
        this.jerseyNumber = jerseyNumber;
        this.gamesPlayed = gamesPlayed;
        this.seasonsPlayed = seasonsPlayed;
        this.teamsPlayedFor = teamsPlayedFor;
        this.passingYards = passingYards;
        this.passingTouchdowns = passingTouchdowns;
        this.completedPasses = completedPasses;
        this.interceptionsThrown = interceptionsThrown;
        this.timesSacked = timesSacked;
        this.averageYardsPerAttempt = averageYardsPerAttempt;
        this.longestCompletedPass = longestCompletedPass;
        this.latestSeasonWins = latestSeasonWins;
        this.careerWins = careerWins;
        this.playoffAppearances = playoffAppearances;
        this.superBowlsWon = superBowlsWon;
        this.isInjured = isInjured;
    }


    /**
     * Getter method for data of birth
     * @return data of birth
     */
    public String getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Getter method for jersey number
     * @return jersey number
     */
    public int getJerseyNumber() {
        return jerseyNumber;
    }

    /**
     * Getter method for games played
     * @return games played
     */
    public int getGamesPlayed() {
        return gamesPlayed;
    }

    /**
     * Getter method for seasons played
     * @return seasons played
     */
    public int getSeasonsPlayed() {
        return seasonsPlayed;
    }

    /**
     * Getter method for number of teams player for
     * @return number of teams played for
     */
    public int getTeamsPlayedFor() {
        return teamsPlayedFor;
    }

    /**
     * Getter method for passing yards
     * @return passing yards
     */
    public int getPassingYards() {
        return passingYards;
    }

    /**
     * Getter method for passing touchdowns
     * @return passing touchdowns
     */
    public int getPassingTouchdowns() {
        return passingTouchdowns;
    }

    /**
     * Getter method for number of completed passes
     * @return number of completed passes
     */
    public int getCompletedPasses() {
        return completedPasses;
    }

    /**
     * Getter method for interceptions thrown
     * @return interceptions thrown
     */
    public int getInterceptionsThrown() {
        return interceptionsThrown;
    }

    /**
     * Getter method for times sacked
     * @return times sacked
     */
    public int getTimesSacked() {
        return timesSacked;
    }

    /**
     * Getter method for average yards per attempt
     * @return average yards per attempt
     */
    public double getAverageYardsPerAttempt() {
        return averageYardsPerAttempt;
    }

    /**
     * Getter method for longest completed pass
     * @return longest completed pass
     */
    public int getLongestCompletedPass() {
        return longestCompletedPass;
    }

    /**
     * Getter method for latest season wins
     * @return latest season wins
     */
    public int getLatestSeasonWins() {
        return latestSeasonWins;
    }

    /**
     * Getter method for career wins
     * @return career wins
     */
    public int getCareerWins() {
        return careerWins;
    }

    /**
     * Getter method for playoff appearances
     * @return play off appearances
     */
    public int getPlayoffAppearances() {
        return playoffAppearances;
    }

    /**
     * Getter method for SuperBowls won
     * @return superbowls won
     */
    public int getSuperBowlsWon() {
        return superBowlsWon;
    }

    /**
     * Getter method for injury status
     * @return injured status (Yes or No)
     */
    public String isInjured() {
        return isInjured;
    }

    /**
     * Getter method for college
     * @return college attended
     */
    public String getCollege() {
        return college;
    }

    /**
     * Returns a string representation of the Statistics object
     * @return A formatted string displaying statistics
     */
    @Override
    public String toString() {
        return "Statistics{" +
                "dateOfBirth=" + dateOfBirth +
                ", college='" + college + '\'' +
                ", jerseyNumber=" + jerseyNumber +
                ", gamesPlayed=" + gamesPlayed +
                ", seasonsPlayed=" + seasonsPlayed +
                ", teamsPlayedFor=" + teamsPlayedFor +
                ", passingYards=" + passingYards +
                ", passingTouchdowns=" + passingTouchdowns +
                ", completedPasses=" + completedPasses +
                ", interceptionsThrown=" + interceptionsThrown +
                ", timesSacked=" + timesSacked +
                ", averageYardsPerAttempt=" + averageYardsPerAttempt +
                ", longestCompletedPass=" + longestCompletedPass +
                ", latestSeasonWins=" + latestSeasonWins +
                ", careerWins=" + careerWins +
                ", playoffAppearances=" + playoffAppearances +
                ", superBowlsWon=" + superBowlsWon +
                ", isInjured='" + isInjured + '\'' +
                '}';
    }
}
