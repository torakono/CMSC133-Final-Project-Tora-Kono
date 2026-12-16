import java.util.ArrayList;

public class Player extends Member {
	private String position;
	private String condition;
	private boolean starter;
	private HelpProvider assignedHelper;
	
	public Player(String name, int age, int memberID, String position, String condition, boolean starter) {
		super(name, age, memberID);
		setCondition(condition);
		this.position = position;
		this.starter = starter;
	}
	
	public String getPosition() {
		return position;
	}
	
	public String getCondition() {
		return condition;
	}
	
	public boolean isStarter() {
		return starter;
	}
	
	public void setPosition(String position) {
		this.position = position;
	}
	
	public void setCondition(String condition) {
	    if ("excellent".equalsIgnoreCase(condition)
	            || "mediocre".equalsIgnoreCase(condition)
	            || "bad".equalsIgnoreCase(condition)
	            || "injured".equalsIgnoreCase(condition)) {
	        this.condition = condition.toLowerCase();
	    } else {
	        throw new IllegalArgumentException("Invalid condition");
	    }
	}
	
	public void setStarter(boolean starter) {
		this.starter = starter;
	}
	
	public boolean seekHelp(ArrayList<HelpProvider> helpers, String need) {
		if (assignedHelper != null) {
			return false; // Already has a helper.
		}
		
			return seekHelp(helpers, need, 0);
	}
		
	private boolean seekHelp(ArrayList<HelpProvider> helpers, String need, int index) {
		if (index >= helpers.size()) {
			return false;
		}
		
		HelpProvider helper = helpers.get(index);
		
		if (helper.canHelp(need)) {
			assignedHelper = helper;
			helper.setAvailable(false);
			return true;
		}
		
		return seekHelp(helpers, need, index + 1);
	}
	
	private void improveCondition() {
	    if (condition.equalsIgnoreCase("injured")) {
	        condition = "bad";
	    } else if (condition.equalsIgnoreCase("bad")) {
	        condition = "mediocre";
	    } else if (condition.equalsIgnoreCase("mediocre")) {
	        condition = "excellent";
	    }
	}
	
	public void cancelHelp() {
	    if (assignedHelper != null) {
	        assignedHelper.setAvailable(true);
	        assignedHelper = null;
	    }
	}
	
	public void finishHelp() {
	    if (assignedHelper != null) {
	    	improveCondition();
	        assignedHelper.setAvailable(true);
	        assignedHelper = null;
	    }
	}
	
	public String toString() {
		return "[PLAYER] " + super.toString() + ", Position: " + position + ", Condition: " + condition + ", Regular starter: " + starter;
	}
}
