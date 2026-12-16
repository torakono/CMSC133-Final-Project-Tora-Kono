import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;


class PublicTests {

	 @Test
	    public void addAndFindMember() {
	        Team team = new Team();
	        Player player = new Player(
	                "Tora", 18, 1, "Midfielder", "injured", true);

	        team.addMember(player);

	        assertEquals(1, team.getMemberCount());
	        assertSame(player, team.findMember(1));
	    }

	    @Test
	    public void updatePlayerInformation() {
	        Player player = new Player(
	                "Leo", 20, 2, "Forward", "mediocre", false);

	        player.setPosition("Defender");
	        player.setCondition("bad");
	        player.setStarter(true);

	        assertEquals("Defender", player.getPosition());
	        assertEquals("bad", player.getCondition());
	        assertTrue(player.isStarter());
	        assertEquals("Leo", player.getName());
	        assertEquals(20, player.getAge());
	        assertEquals(2, player.getMemberID());
	    }

	    @Test
	    public void updateCoachInformation() {
	        CoachingStaff coach = new CoachingStaff(
	                "Alex", 40, 3, "Tactics", 8);

	        coach.setSpecific("Goalkeeping");
	        coach.setRating(9);

	        assertEquals("Goalkeeping", coach.getSpecific());
	        assertEquals(9, coach.getRating());
	    }

	    @Test
	    public void assignAndCompleteHelp() {
	        Team team = new Team();
	        Player player = new Player(
	                "Tora", 18, 1, "Midfielder", "injured", true);
	        PerformanceStaff trainer = new PerformanceStaff(
	                "Jamie", 30, 4, "injury");

	        team.addMember(player);
	        team.addMember(trainer);

	        assertTrue(player.seekHelp(
	                team.getHelpProviders(), "injury"));
	        assertFalse(trainer.isAvailable());
	        assertEquals("injured", player.getCondition());

	        player.finishHelp();

	        assertEquals("bad", player.getCondition());
	        assertTrue(trainer.isAvailable());
	    }

	    @Test
	    public void assignCoachingHelp() {
	        Team team = new Team();
	        Player player = new Player(
	                "Tora", 18, 1, "Midfielder", "bad", true);
	        CoachingStaff coach = new CoachingStaff(
	                "Alex", 40, 3, "Tactics", 8);

	        team.addMember(player);
	        team.addMember(coach);

	        assertTrue(player.seekHelp(
	                team.getHelpProviders(), "TACTICS"));
	        assertFalse(coach.isAvailable());

	        player.finishHelp();

	        assertEquals("mediocre", player.getCondition());
	        assertTrue(coach.isAvailable());
	    }

	    @Test
	    public void removeAvailableMember() {
	        Team team = new Team();
	        CoachingStaff coach = new CoachingStaff(
	                "Alex", 40, 3, "Tactics", 8);

	        team.addMember(coach);

	        assertTrue(team.removeMember(3));
	        assertNull(team.findMember(3));
	        assertEquals(0, team.getMemberCount());
	    }

	    @Test
	    public void exportRoster() throws Exception {
	        Team team = new Team();
	        team.addMember(new Player(
	                "Tora", 18, 1, "Midfielder", "excellent", true));
	        team.addMember(new CoachingStaff(
	                "Alex", 40, 3, "Goalkeeping", 9));

	        Path file = Files.createTempFile("roster-test-", ".txt");

	        try {
	            team.saveToFile(file.toString());

	            String contents = new String(
	                    Files.readAllBytes(file),
	                    StandardCharsets.UTF_8);

	            assertEquals(team.toString(), contents);
	            assertTrue(contents.contains("[PLAYER]"));
	            assertTrue(contents.contains("[COACHING STAFF]"));
	        } finally {
	            Files.deleteIfExists(file);
	        }
	    }

}
