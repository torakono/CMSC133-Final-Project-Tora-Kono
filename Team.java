import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileNotFoundException;


public class Team {
	private ArrayList<Member> members;
	
	public Team() {
		members = new ArrayList<>();
	}
	
	public int getMemberCount() {
	    return members.size();
	}
	
	public Member findMember(int memberID) {
	    for (Member member : members) {
	        if (member.getMemberID() == memberID) {
	            return member;
	        }
	    }
	    return null;
	}

	public void addMember(Member member) {
	    if (member == null) {
	        throw new IllegalArgumentException("Member cannot be null");
	    }

	    if (findMember(member.getMemberID()) != null) {
	        throw new IllegalArgumentException("Member ID already exists");
	    }

	    members.add(member);
	}

	public boolean removeMember(int memberID) {
	    for (int i = 0; i < members.size(); i++) {
	        Member member = members.get(i);

	        if (member.getMemberID() == memberID) {
	            if (member instanceof HelpProvider) {
	                HelpProvider helper = (HelpProvider) member;

	                if (!helper.isAvailable()) {
	                    return false;
	                }
	            }

	            // Release this player's helper before removing the player.
	            if (member instanceof Player) {
	                Player player = (Player) member;
	                player.cancelHelp();
	            }

	            members.remove(i);
	            return true;
	        }
	    }

	    return false;
	}
	
	
	public ArrayList<HelpProvider> getHelpProviders() {
	    ArrayList<HelpProvider> helpers = new ArrayList<>();

	    for (Member member : members) {
	        if (member instanceof HelpProvider) {
	            helpers.add((HelpProvider) member);
	        }
	    }

	    return helpers;
	}
	
		
	public String toString() {
	    String result = "Team roster:\n";

	    for (Member member : members) {
	        result += member.toString() + "\n";
	    }

	    return result;
	}

	public void saveToFile(String filename)
	        throws FileNotFoundException {

	    try (PrintWriter writer = new PrintWriter(filename)) {
	        writer.print(this.toString());
	    }
	}
	
	
}
