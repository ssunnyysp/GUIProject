package ca.ucalgary.groupprojectgui.core;

/**
 * This class stores and manages statistics for all quarterbacks.
 */
public class Statistics {
    // Quarterback's personal and career information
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
     * Enum to assign specific index numbers to each statistic.
     * This helps when working with CSV files and avoids "magic numbers."
     */
    public enum csv_columns {
        team_name(0), player_name(1), date_of_birth(2), college(3), jersey_number(4),
        games_played(5), seasons_played(6), teams_played_for(7), passing_yards(8),
        passing_touchdowns(9), completed_passes(10), interceptions_thrown(11),
        times_sacked(12), yards_per_attempt(13), longest_pass(14),
        latest_season_wins(15), career_wins(16), playoff_appearances(17),
        super_bowls_won(18), is_injured(19);

        private final int index;

        csv_columns(int index) {
            this.index = index;
        }

        public int index() {
            return index;
        }
    }

    /**
     * Default constructor that sets all stats to default values.
     * This ensures the object is initialized without errors.
     */
    public Statistics() {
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
     * Constructor that sets all statistics using provided values.
     */
    public Statistics(String dateOfBirth, String college, int jerseyNumber, int gamesPlayed, int seasonsPlayed,
                      int teamsPlayedFor, int passingYards, int passingTouchdowns, int completedPasses,
                      int interceptionsThrown, int timesSacked, double averageYardsPerAttempt, int longestCompletedPass,
                      int latestSeasonWins, int careerWins, int playoffAppearances, int superBowlsWon, String isInjured) {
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

    // Getter methods to retrieve statistics

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getSeasonsPlayed() {
        return seasonsPlayed;
    }

    public int getTeamsPlayedFor() {
        return teamsPlayedFor;
    }

    public int getPassingYards() {
        return passingYards;
    }

    public int getPassingTouchdowns() {
        return passingTouchdowns;
    }

    public int getCompletedPasses() {
        return completedPasses;
    }

    public int getInterceptionsThrown() {
        return interceptionsThrown;
    }

    public int getTimesSacked() {
        return timesSacked;
    }

    public double getAverageYardsPerAttempt() {
        return averageYardsPerAttempt;
    }

    public int getLongestCompletedPass() {
        return longestCompletedPass;
    }

    public int getLatestSeasonWins() {
        return latestSeasonWins;
    }

    public int getCareerWins() {
        return careerWins;
    }

    public int getPlayoffAppearances() {
        return playoffAppearances;
    }

    public int getSuperBowlsWon() {
        return superBowlsWon;
    }

    public String isInjured() {
        return isInjured;
    }

    public String getCollege() {
        return college;
    }

    /**
     * Converts the statistics object into a readable string format.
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
