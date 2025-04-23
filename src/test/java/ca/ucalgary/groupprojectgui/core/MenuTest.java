package ca.ucalgary.groupprojectgui.core;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    @Nested
    class ProjectCoreTest {
        /**
         * this function creates the stats for the player for the tests
         * @param college the college the player started in
         * @param yards
         * @param sb
         * @param sacks
         * @param ints
         * @param injured if the player is injured or not
         * @param jersey player's jersey number
         * @return
         */
        private Statistics stats(String college, int yards, int sb, int sacks, int ints, String injured, int jersey) {
            return new Statistics("1990-01-01", college, jersey, 10, 2, 1, yards, 20, 100, ints, sacks, 6.5, 40, 5, 30, 3, sb, injured);
        }

        /**
         * helper function to add data for tests
         * @param data data to add to the player
         * @param team team of the player
         * @param name name of the player
         * @param stats player's statistics
         */
        private void addQB(Data data, String team, String name, Statistics stats) {
            data.storeTeamName(team);
            data.storePlayer(team, name);
            data.addPlayerStatistics(team, name, stats);
        }

        // TESTING Menu.MenuViewTeamsQuarterbackRoster() FUNCTIONALITY

        /**
         * testing if the team exists
         */
        @Test
        public void testRosterTeamExists() {
            Data d = new Data();                                        // creating new data
            addQB(d, "Bears", "Justin", stats("OSU", 3000, 0, 30, 12, "No", 1));
                                                                        // adding data to the player
            assertTrue(d.checkTeamExists("Bears"));           // checking if team exists
        }

        /**
         * testing if the player exists
         */
        @Test
        public void testRosterPlayerExists() {
            Data d = new Data();                                        // creating new data
            addQB(d, "Eagles", "Jalen", stats("Bama", 4000, 1, 10, 5, "No", 1));
                                                                        // adding data to the player
            assertTrue(d.checkPlayerExists("Eagles", "Jalen")); // checking if player exists
        }

        /**
         * checks if the team is missing
         */
        @Test
        public void testRosterMissingTeam() {
            Data d = new Data();                                        // creating new data
            assertFalse(d.checkTeamExists("Jets"));           // checking if the team exists
        }

        // TESTING Menu.MenuViewInjuredQuarterbacks() FUNCTIONALITY

        /**
         * testing if there is one injured player
         */
        @Test
        public void testOneInjuredQB() {
            Data d = new Data();                                            // creating new data
            addQB(d, "49ers", "Brock", stats("Iowa", 2500, 0, 10, 3, "Yes", 13));
            long injured = d.getPlayers().get("49ers").values().stream().filter(s -> "Yes".equals(s.isInjured())).count();
                                                                            // creating injured player
            assertEquals(1, injured);                               // checking if there is an injured player
        }

        /**
         * testing if there is on injured players
         */
        @Test
        public void testNoInjuredQBs() {
            Data d = new Data();                                            // creating new data
            addQB(d, "KC", "Mahomes", stats("TT", 5000, 2, 12, 3, "No", 15));
            long injured = d.getPlayers().get("KC").values().stream().filter(s -> "Yes".equals(s.isInjured())).count();
                                                                            // creating healthy player
            assertEquals(0, injured);                              // checking for injured players
        }

        /**
         * testing multiple injured players
         */
        @Test
        public void testMultipleInjuredQBs() {
            Data d = new Data();
            addQB(d, "DAL", "Dak", stats("MSU", 3200, 0, 10, 9, "Yes", 4));
            addQB(d, "DAL", "Rush", stats("CMU", 1800, 0, 5, 3, "Yes", 10));
            long injured = d.getPlayers().get("DAL").values().stream().filter(s -> "Yes".equals(s.isInjured())).count();
                                                                            // adding multiple injured players
            assertEquals(2, injured);                              // checking for injured players
        }

        // TESTING Menu.MenuTop5Quarterbacks() FUNCTIONALITY

        /**
         * testing top qbs according to yards
         */
        @Test
        public void testTopQBByYards() {
            Data d = new Data();
            addQB(d, "BUF", "QB1", stats("X", 1000, 0, 0, 0, "No", 1));
            addQB(d, "BUF", "QB2", stats("X", 2000, 0, 0, 0, "No", 2));
                                                                                        // adding qbs
            QuarterBack top = new QuarterBack("BUF", "QB2");        // creating the winning qb
            top.setStats(d.getPlayerStatistics("BUF", "QB2"));      // adding stats

            assertEquals(2000, top.getStats().getPassingYards());               // checking for top yards
        }

        /**
         * testing top 5's count limit
         */
        @Test
        public void testTop5CountLimit() {
            Data d = new Data();
            for (int i = 1; i <= 7; i++) {                                              // iterating 5 times
                addQB(d, "BUF_TEST", "QB" + i, stats("X", 1000 * i, 0, 0, 0, "No", i));
            }

            assertEquals(7, d.getPlayers().get("BUF_TEST").size());             // checking the size of data
        }

        /**
         * testing sorted data
         */
        @Test
        public void testTop5Sorted() {
            Data d = new Data();
            addQB(d, "BUF", "A", stats("X", 1000, 0, 0, 0, "No", 1));
            addQB(d, "BUF", "B", stats("X", 3000, 0, 0, 0, "No", 2));
            addQB(d, "BUF", "C", stats("X", 2000, 0, 0, 0, "No", 3));
            List<QuarterBack> qbs = List.of("A", "B", "C").stream().map(n -> {                  // creating list of qbs
                QuarterBack qb = new QuarterBack("BUF", n);                                 // creating qb
                qb.setStats(d.getPlayerStatistics("BUF", n));                               // adding stats to qb
                return qb;
            }).toList();
            qbs = new ArrayList<>(qbs);
            qbs.sort(QuarterbackComparator.byPassingYards().reversed());                              // sorting list

            assertEquals("B", qbs.get(0).getPlayerName());                                  // checking top 5
        }

        // TESTING Menu.MenuViewQuarterbacksWhoWentToSameCollege() FUNCTIONALITY

        /**
         * testing same college function
         */
        @Test
        public void testSameCollege() {
            Data d = new Data();
            addQB(d, "A", "P1", stats("OSU", 0, 0, 0, 0, "No", 1));
            addQB(d, "B", "P2", stats("OSU", 0, 0, 0, 0, "No", 2));

            assertEquals("OSU", d.getPlayerStatistics("A", "P1").getCollege());
        }

        /**
         * testing the function with filter
         */
        @Test
        public void testSameCollegeFilter() {
            Data d = new Data();
            addQB(d, "X", "P1", stats("MIT", 0, 0, 0, 0, "No", 1));
            addQB(d, "Y", "P2", stats("Stanford", 0, 0, 0, 0, "No", 2));
            long mitCount = d.getPlayers().values().stream().flatMap(m -> m.values().stream()).filter(s -> s.getCollege().equals("MIT")).count();
                                                                                        // creating a mitigation count
            assertEquals(1, mitCount);
        }

        // TESTING Menu.MenuViewQuarterbacksWhoHaveWonASuperbowl() FUNCTIONALITY
        @Test
        public void testSuperBowlWinnersCount() {
            Data d = new Data();
            addQB(d, "Team", "Tom", stats("U", 3000, 7, 5, 2, "No", 12));
            addQB(d, "Team", "Jimmy", stats("U", 2900, 0, 5, 3, "No", 10));
            long winners = d.getPlayers().get("Team").values().stream().filter(s -> s.getSuperBowlsWon() > 0).count();
                                                                                        // creating a winner's value
            assertEquals(1, winners);
        }

        /**
         * testing if there is no winner
         */
        @Test
        public void testSuperBowlNoWinner() {
            Data d = new Data();
            addQB(d, "NY", "Danny", stats("Duke", 2800, 0, 6, 5, "No", 8));

            assertEquals(0, d.getPlayers().get("NY").values().stream().filter(s -> s.getSuperBowlsWon() > 0).count());
        }

        /**
         * testing with multiple winners
         */
        @Test
        public void testMultipleSuperBowlWinners() {
            Data d = new Data();
            addQB(d, "T1", "QB1", stats("Z", 3000, 3, 2, 1, "No", 5));
            addQB(d, "T1", "QB2", stats("Z", 3200, 2, 3, 2, "No", 6));
            long winners = d.getPlayers().get("T1").values().stream().filter(s -> s.getSuperBowlsWon() > 0).count();

            assertEquals(2, winners);
        }

        // TESTING Menu.MenuViewSameJerseyNumber() FUNCTIONALITY

        /**
         * testing if there are multiple jerseys with the same number
         */
        @Test
        public void testJerseyDuplicate() {
            Data d = new Data();
            addQB(d, "T1", "QB1", stats("A", 0, 0, 0, 0, "No", 12));
            addQB(d, "T2", "QB2", stats("B", 0, 0, 0, 0, "No", 12));

            assertEquals(12, d.getPlayerStatistics("T2", "QB2").getJerseyNumber());
        }

        /**
         * testing if there are no duplicates
         */
        @Test
        public void testJerseyUnique() {
            Data d = new Data();
            addQB(d, "T", "QB", stats("X", 0, 0, 0, 0, "No", 99));

            assertEquals(99, d.getPlayerStatistics("T", "QB").getJerseyNumber());
        }

        // TESTING Menu.MenuMostInterceptions() FUNCTIONALITY
        /**
         * testing for qb with the most interceptions
         */
        @Test
        public void testInterceptionsMax() {
            Data d = new Data();
            addQB(d, "T", "QB1", stats("X", 0, 0, 0, 15, "No", 1));
            addQB(d, "T", "QB2", stats("X", 0, 0, 0, 18, "No", 2));
            List<QuarterBack> qbs = List.of("QB1", "QB2").stream().map(n -> {               // creating a list of qbs
                QuarterBack qb = new QuarterBack("T", n);
                qb.setStats(d.getPlayerStatistics("T", n));
                return qb;
            }).toList();
            qbs = new ArrayList<>(qbs);
            qbs.sort(QuarterbackComparator.byInterceptions().reversed());                         // sorting the list

            assertEquals("QB2", qbs.get(0).getPlayerName());
        }

        /**
         * testing if there are two players with ties data
         */
        @Test
        public void testInterceptionsTied() {
            Data d = new Data();
            addQB(d, "T", "QB1", stats("X", 0, 0, 0, 10, "No", 1));
            addQB(d, "T", "QB2", stats("X", 0, 0, 0, 10, "No", 2));

            assertEquals(10, d.getPlayerStatistics("T", "QB1").getInterceptionsThrown());
        }

        // TESTING Menu.MenuMostSacked() FUNCTIONALITY

        /**
         * testing the function
         */
        @Test
        public void testMostSacked() {
            Data d = new Data();
            addQB(d, "T", "QB1", stats("X", 0, 0, 30, 0, "No", 1));
            addQB(d, "T", "QB2", stats("X", 0, 0, 50, 0, "No", 2));
            List<QuarterBack> qbs = List.of("QB1", "QB2").stream().map(n -> {
                QuarterBack qb = new QuarterBack("T", n);
                qb.setStats(d.getPlayerStatistics("T", n));
                return qb;
            }).toList();
            qbs = new ArrayList<>(qbs);
            qbs.sort(QuarterbackComparator.bySacks().reversed());

            assertEquals("QB2", qbs.get(0).getPlayerName());
        }

        /**
         * testing for tied players
         */
        @Test
        public void testSackTie() {
            Data d = new Data();
            addQB(d, "T", "A", stats("X", 0, 0, 10, 0, "No", 1));
            addQB(d, "T", "B", stats("X", 0, 0, 10, 0, "No", 2));

            assertEquals(10, d.getPlayerStatistics("T", "A").getTimesSacked());
        }

        // TESTING QuarterbackComparartor() FUNCTIONS

        /**
         * testing the comparison with yards
         */
        @Test
        public void testCompareByYards() {
            QuarterBack a = new QuarterBack("T", "A");
            QuarterBack b = new QuarterBack("T", "B");                              // creating qbs
            a.setStats(stats("X", 3000, 0, 0, 0, "No", 1));
            b.setStats(stats("X", 4000, 0, 0, 0, "No", 2));     // adding stats

            assertTrue(QuarterbackComparator.byPassingYards().compare(a, b) < 0);
        }

        /**
         * testing the comparison with interceptions
         */
        @Test
        public void testCompareByInterceptions() {
            QuarterBack a = new QuarterBack("T", "A");
            QuarterBack b = new QuarterBack("T", "B");
            a.setStats(stats("X", 0, 0, 0, 5, "No", 1));
            b.setStats(stats("X", 0, 0, 0, 9, "No", 2));

            assertTrue(QuarterbackComparator.byInterceptions().compare(a, b) < 0);
        }

        /**
         * testing the comparison alphabetically
         */
        @Test
        public void testCompareAlphabetical() {
            QuarterBack a = new QuarterBack("T", "Aaron");
            QuarterBack b = new QuarterBack("T", "Tom");

            assertTrue(new QuarterbackComparator().compare(a, b) < 0);
        }

        /**
         * testing the equality of two qbs with their hashcodes
         */
        @Test
        public void testQuarterBackEquality() {
            QuarterBack a = new QuarterBack("X", "Y");
            QuarterBack b = new QuarterBack("X", "Y");

            assertEquals(a, b);
            assertEquals(a.hashCode(), b.hashCode());
        }

        /**
         * testing the getter values
         */
        @Test
        public void testStatisticsGetters() {
            Statistics s = stats("Cal", 1234, 1, 5, 3, "Yes", 10);

            assertEquals("Cal", s.getCollege());
            assertEquals(1234, s.getPassingYards());
            assertEquals("Yes", s.isInjured());
        }

        /**
         * testing the adding stats
         */
        @Test
        public void testDataAddTeamPlayerStats() {
            Data d = new Data();

            assertTrue(d.storeTeamName("T"));
            assertTrue(d.storePlayer("T", "QB"));
            assertTrue(d.addPlayerStatistics("T", "QB", stats("A", 1, 0, 0, 0, "No", 1)));
        }
    }

}