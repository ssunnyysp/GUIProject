package ca.ucalgary.groupprojectgui.core;

import java.util.Comparator;

/**
 * A comparator class for sorting QuarterBack objects based on different criteria.
 */
public class QuarterbackComparator implements Comparator<QuarterBack> {

    /**
     * Compares two quarterbacks by their names in alphabetical order.
     * @param o1 The first quarterback.
     * @param o2 The second quarterback.
     * @return A negative number if o1 comes before o2, zero if they are equal,
     *         and a positive number if o1 comes after o2.
     */
    @Override
    public int compare(QuarterBack o1, QuarterBack o2) {
        return o1.getPlayerName().compareTo(o2.getPlayerName());
    }

    /**
     * Returns a comparator that sorts quarterbacks by career wins.
     * @return Comparator for sorting by career wins.
     */
    public static Comparator<QuarterBack> byCareerWins() {
        return Comparator.comparingInt(qb -> qb.getStats().getCareerWins());
    }

    public static Comparator<QuarterBack> bySacks() {
        return Comparator.comparingInt(qb -> qb.getStats().getTimesSacked());
    }


    /**
     * Returns a comparator that sorts quarterbacks by passing yards.
     * @return Comparator for sorting by passing yards.
     */
    public static Comparator<QuarterBack> byPassingYards() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare(
                        qb1.getStats().getPassingYards(),
                        qb2.getStats().getPassingYards()
                );
            }
        };
    }

    /**
     * Returns a comparator that sorts quarterbacks by passing touchdowns.
     * @return Comparator for sorting by passing touchdowns.
     */
    public static Comparator<QuarterBack> byTouchdowns() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare(
                        qb1.getStats().getPassingTouchdowns(),
                        qb2.getStats().getPassingTouchdowns()
                );
            }
        };
    }

    /**
     * Returns a comparator that sorts quarterbacks by interceptions thrown.
     * @return Comparator for sorting by interceptions thrown.
     */
    public static Comparator<QuarterBack> byInterceptions() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare(
                        qb1.getStats().getInterceptionsThrown(),
                        qb2.getStats().getInterceptionsThrown()
                );
            }
        };
    }

    /**
     * Returns a comparator that sorts quarterbacks by Super Bowls won.
     * @return Comparator for sorting by Super Bowls won.
     */
    public static Comparator<QuarterBack> bySuperBowls() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return Integer.compare(
                        qb1.getStats().getSuperBowlsWon(),
                        qb2.getStats().getSuperBowlsWon()
                );
            }
        };
    }

    /**
     * Returns a comparator that sorts quarterbacks by their college names.
     * @return Comparator for sorting by college names.
     */
    public static Comparator<QuarterBack> byCollege() {
        return new Comparator<QuarterBack>() {
            @Override
            public int compare(QuarterBack qb1, QuarterBack qb2) {
                return qb1.getStats().getCollege().compareTo(qb2.getStats().getCollege());
            }
        };
    }
}
