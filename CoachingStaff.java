
public class CoachingStaff extends Member implements HelpProvider{
	private String specific;
	private static final String[] type = {"Head", "Tactics", "Set Piece", "Goalkeeping", "Data"};
	private int rating;
	private boolean available = true;
	
	public CoachingStaff(String name, int age, int memberID, String specific, int rating) {
		super(name, age, memberID);
		if(rating<0||rating>10) {
			throw new IllegalArgumentException("invalid rating");
		}
		else {
			this.rating=rating;
		}
		setSpecific(specific);

		
		
	}
	
	public int getRating() {
		return rating;
	}
	
	public String getSpecific() {
		return specific;
	}
	
	public void setSpecific(String specific) {
	    for (String p : type) {
	        if (p.equalsIgnoreCase(specific)) {
	            this.specific = p;
	            return;
	        }
	    }

	    throw new IllegalArgumentException("Invalid coaching specialty");
	}
	
	public void setRating( int rating) {
		if(rating < 0 || rating>10){
			throw new IllegalArgumentException("Invalid Rating");
		}
		this.rating = rating;
	}
	
	public boolean isAvailable() {
	    return available;
	}
	
	public void setAvailable(boolean availability) {
		this.available = availability;
	}
	
	public boolean canHelp(String need) {
		return available&& specific.equalsIgnoreCase(need);
	}
	
	
	
	public String toString() {
		return "[COACHING STAFF] " + super.toString() + ", Job title: " + specific + ", Rating: " + rating;
	}
}
