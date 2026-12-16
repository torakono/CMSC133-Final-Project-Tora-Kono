public class Main {
    public static void main(String[] args) {
        Team team = new Team();

        Player player = new Player(
                "Tora", 18, 1, "Midfielder", "injured", true);

        Player secondPlayer = new Player(
                "Leo", 20, 2, "Forward", "mediocre", false);

        CoachingStaff coach = new CoachingStaff(
                "Alex", 40, 3, "Tactics", 8);

        PerformanceStaff trainer = new PerformanceStaff(
                "Jamie", 30, 4, "injury");

        // Add members and display the roster.
        team.addMember(player);
        team.addMember(secondPlayer);
        team.addMember(coach);
        team.addMember(trainer);

        System.out.println(team);
        System.out.println("Member count: " + team.getMemberCount());
        System.out.println("Find ID 1: " + team.findMember(1));
        System.out.println("Find missing ID: " + team.findMember(99));

        // Update player information.
        secondPlayer.setPosition("Defender");
        secondPlayer.setStarter(true);
        secondPlayer.setCondition("bad");

        System.out.println("\nUpdated player:");
        System.out.println(secondPlayer);
        System.out.println("Name: " + secondPlayer.getName());
        System.out.println("Age: " + secondPlayer.getAge());
        System.out.println("ID: " + secondPlayer.getMemberID());
        System.out.println("Position: " + secondPlayer.getPosition());
        System.out.println("Condition: " + secondPlayer.getCondition());
        System.out.println("Starter: " + secondPlayer.isStarter());

        // Update staff information.
        coach.setSpecific("Goalkeeping");
        coach.setRating(9);
        trainer.setSpeciality("conditioning");

        System.out.println("\nCoach title: " + coach.getSpecific());
        System.out.println("Coach rating: " + coach.getRating());
        System.out.println(trainer);

        // Assign a helper.
        System.out.println("\nCondition before help: "
                + player.getCondition());

        if (player.seekHelp(
                team.getHelpProviders(), "conditioning")) {
            System.out.println("Helper assigned.");
        } else {
            System.out.println("No helper assigned.");
        }

        System.out.println("Trainer available: "
                + trainer.isAvailable()); // false

        // Busy staff cannot be removed.
        if (team.removeMember(4)) {
            System.out.println("Trainer removed.");
        } else {
            System.out.println("Removal blocked: trainer is busy.");
        }

        // Another player cannot use the busy trainer.
        System.out.println("Second player gets busy trainer: "
                + secondPlayer.seekHelp(
                        team.getHelpProviders(), "conditioning"));
        // Expected: false

        // A player cannot have two helpers.
        System.out.println("Player gets another helper: "
                + player.seekHelp(
                        team.getHelpProviders(), "Goalkeeping"));
        // Expected: false

        // Finishing help improves condition and releases the helper.
        player.finishHelp();

        System.out.println("Condition after help: "
                + player.getCondition()); // bad
        System.out.println("Trainer available again: "
                + trainer.isAvailable()); // true

        // Further completed sessions improve condition one step each.
        for (int i = 0; i < 3; i++) {
            if (player.seekHelp(
                    team.getHelpProviders(), "conditioning")) {
                player.finishHelp();
                System.out.println("Condition after session: "
                        + player.getCondition());
            }
        }
        // Expected: mediocre, excellent, excellent

        // Cancellation releases the coach without improving condition.
        secondPlayer.seekHelp(
                team.getHelpProviders(), "Goalkeeping");
        secondPlayer.cancelHelp();

        System.out.println("\nCondition after cancellation: "
                + secondPlayer.getCondition()); // bad
        System.out.println("Coach available after cancellation: "
                + coach.isAvailable()); // true

        // Removing a player releases their helper.
        secondPlayer.seekHelp(
                team.getHelpProviders(), "Goalkeeping");

        System.out.println("Remove second player: "
                + team.removeMember(2)); // true
        System.out.println("Coach available after player removal: "
                + coach.isAvailable()); // true
        System.out.println("Removed player's condition: "
                + secondPlayer.getCondition()); // bad

        // Available staff can be removed.
        System.out.println("Remove available trainer: "
                + team.removeMember(4)); // true
        System.out.println("Remove missing member: "
                + team.removeMember(99)); // false

        System.out.println("Find unavailable specialty: "
                + player.seekHelp(
                        team.getHelpProviders(), "nutrition"));
        // Expected: false

        // Invalid inputs should be rejected.
        try {
            team.addMember(player);
        } catch (IllegalArgumentException e) {
            System.out.println("\nDuplicate ID: " + e.getMessage());
        }

        try {
            coach.setRating(11);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid rating: " + e.getMessage());
        }

        try {
            trainer.setSpeciality("cooking");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid specialty: " + e.getMessage());
        }

        try {
            player.setCondition("unknown");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid condition: " + e.getMessage());
        }

        try {
            new Member("Invalid", -1, 99);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid age: " + e.getMessage());
        }

        // Display and export the remaining roster.
        System.out.println("\nFinal member count: "
                + team.getMemberCount()); // 2
        System.out.println(team);

        try {
            team.saveToFile("roster.txt");
            System.out.println("Roster saved to roster.txt.");
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Could not save roster: "
                    + e.getMessage());
        }
    }
}
