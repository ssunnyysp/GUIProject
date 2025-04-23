package ca.ucalgary.groupprojectgui.core;

import java.util.Comparator;

/**
 * This is a comparator class used for comparing Quarterback objects based on different criteria
 */
public class QuarterbackComparator implements Comparator<QuarterBack> {

    /**
     * Default comparator that orders alphabetically
     * @param o1 First quarterback
     * @param o2 Second quarterback
     * @return A negative number if o1 comes before o2, zero if they are equal, and a positive number if o1 comes after o2
     */
    @Override
    public int compare(QuarterBack o1, QuarterBack o2) {
        return o1.getPlayerName().compareTo(o2.getPlayerName());
    }


    /**
     * This method compares by number of times sacked in ascending order
     * @return Comparator for sorting by times sacked
     */
    public static Comparator<QuarterBack> bySacks() {
        return Comparator.comparingInt(qb -> qb.getStats().getTimesSacked());
    }


    /**
     * This method compares by passing yard in ascending order
     * @return Comparator for sorting by passing yards
     */
    public static Comparator<QuarterBack> byPassingYards() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare( //Compares two quarterbacks by passing yards
                        qb1.getStats().getPassingYards(),
                        qb2.getStats().getPassingYards()
                );
            }
        };
    }


    /**
     * This method compares by interceptions thrown
     * @return Comparator for sorting by interceptions thrown
     */
    public static Comparator<QuarterBack> byInterceptions() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare( //Compares two quarterbacks by interceptions
                        qb1.getStats().getInterceptionsThrown(),
                        qb2.getStats().getInterceptionsThrown()
                );
            }
        };
    }

    /**
     * This method compares by Super Bowls won
     * @return Comparator for sorting by Super Bowls won
     */
    public static Comparator<QuarterBack> bySuperBowls() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare( //Compares by superbowl wins
                        qb1.getStats().getSuperBowlsWon(),
                        qb2.getStats().getSuperBowlsWon()
                );
            }
        };
    }

    /**
     * This method compares by their college names
     * @return Comparator for sorting by college names
     */
    public static Comparator<QuarterBack> byCollege() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) { //Compares two quarterbacks by college
                return qb1.getStats().getCollege().compareTo(qb2.getStats().getCollege());
            }
        };
    }
}
