import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ReleaseTest {

	@Test
    public void emptyTeam() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "bad", true);

        assertEquals(0, team.getMemberCount());
        assertNull(team.findMember(99));
        assertFalse(team.removeMember(99));
        assertFalse(player.seekHelp(
                team.getHelpProviders(), "injury"));
    }

    @Test
    public void rejectDuplicateId() {
        Team team = new Team();
        team.addMember(new Member("Sam", 25, 1));

        try {
            team.addMember(new Member("Alex", 30, 1));
            fail("Expected duplicate ID to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertEquals(1, team.getMemberCount());
            assertEquals("Sam", team.findMember(1).getName());
        }
    }

    @Test
    public void rejectNullMember() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Team().addMember(null);
        });
    }

    @Test
    public void rejectNegativeAge() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Member("Invalid", -1, 99);
        });
    }

    @Test
    public void rejectInvalidConditionInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Player(
                    "Tora", 18, 1, "Midfielder", "unknown", true);
        });
    }

    @Test
    public void rejectInvalidConditionUpdate() {
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "bad", true);

        try {
            player.setCondition("unknown");
            fail("Expected invalid condition to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertEquals("bad", player.getCondition());
        }
    }

    @Test
    public void rejectInvalidRatingUpdate() {
        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);

        try {
            coach.setRating(11);
            fail("Expected invalid rating to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertEquals(8, coach.getRating());
        }

        try {
            coach.setRating(-1);
            fail("Expected negative rating to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertEquals(8, coach.getRating());
        }
    }

    @Test
    public void rejectInvalidCoachingSpecialty() {
        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);

        try {
            coach.setSpecific("Cooking");
            fail("Expected invalid specialty to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertEquals("Tactics", coach.getSpecific());
        }
    }

    @Test
    public void rejectInvalidPerformanceSpecialty() {
        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");

        try {
            trainer.setSpeciality("cooking");
            fail("Expected invalid specialty to be rejected.");
        } catch (IllegalArgumentException expected) {
            assertTrue(trainer.canHelp("injury"));
        }
    }

    @Test
    public void preventDoubleBookingAndBusyStaffRemoval() {
        Team team = new Team();
        Player first = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);
        Player second = new Player(
                "Leo", 20, 2, "Forward", "bad", false);
        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");

        team.addMember(first);
        team.addMember(second);
        team.addMember(trainer);

        assertTrue(first.seekHelp(
                team.getHelpProviders(), "injury"));
        assertFalse(second.seekHelp(
                team.getHelpProviders(), "injury"));
        assertFalse(team.removeMember(4));
        assertSame(trainer, team.findMember(4));
        assertFalse(trainer.isAvailable());
    }

    @Test
    public void preventMultipleHelpersForOnePlayer() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "bad", true);
        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");
        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);

        team.addMember(player);
        team.addMember(trainer);
        team.addMember(coach);

        assertTrue(player.seekHelp(
                team.getHelpProviders(), "injury"));
        assertFalse(player.seekHelp(
                team.getHelpProviders(), "Tactics"));
        assertTrue(coach.isAvailable());
    }

    @Test
    public void recursiveSearchSkipsNonmatchingAndBusyStaff() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "bad", true);
        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);
        PerformanceStaff busyTrainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");
        PerformanceStaff availableTrainer = new PerformanceStaff(
                "Morgan", 28, 5, "injury");

        busyTrainer.setAvailable(false);

        team.addMember(player);
        team.addMember(coach);
        team.addMember(busyTrainer);
        team.addMember(availableTrainer);

        assertTrue(player.seekHelp(
                team.getHelpProviders(), "injury"));
        assertTrue(coach.isAvailable());
        assertFalse(availableTrainer.isAvailable());

        player.cancelHelp();

        assertTrue(availableTrainer.isAvailable());
        assertFalse(busyTrainer.isAvailable());
    }

    @Test
    public void missingSpecialtyLeavesConditionUnchanged() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);

        team.addMember(new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8));

        assertFalse(player.seekHelp(
                team.getHelpProviders(), "nutrition"));

        player.finishHelp();

        assertEquals("injured", player.getCondition());
    }

    @Test
    public void conditionProgressionStopsAtExcellent() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);
        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");

        team.addMember(player);
        team.addMember(trainer);

        String[] expectedConditions = {
            "bad", "mediocre", "excellent", "excellent"
        };

        for (String expected : expectedConditions) {
            assertTrue(player.seekHelp(
                    team.getHelpProviders(), "injury"));

            player.finishHelp();

            assertEquals(expected, player.getCondition());
            assertTrue(trainer.isAvailable());
        }

        // Finishing again without an assignment has no effect.
        player.finishHelp();
        assertEquals("excellent", player.getCondition());
    }

    @Test
    public void cancellationDoesNotImproveCondition() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);
        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");

        team.addMember(player);
        team.addMember(trainer);

        assertTrue(player.seekHelp(
                team.getHelpProviders(), "injury"));

        player.cancelHelp();
        player.finishHelp();

        assertEquals("injured", player.getCondition());
        assertTrue(trainer.isAvailable());
    }

    @Test
    public void removingPlayerReleasesHelperWithoutImprovement() {
        Team team = new Team();
        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);
        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);

        team.addMember(player);
        team.addMember(coach);

        assertTrue(player.seekHelp(
                team.getHelpProviders(), "Tactics"));
        assertTrue(team.removeMember(1));

        assertNull(team.findMember(1));
        assertTrue(coach.isAvailable());
        assertEquals("injured", player.getCondition());

        assertTrue(team.removeMember(3));
    }
}
