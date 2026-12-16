
public class PerformanceStaff extends Member implements HelpProvider {
	private String speciality;
	private boolean available = true;
	private static final String[] profession = {"nutrition", "conditioning", "psychology", "injury"};
	
	
	public PerformanceStaff(String name, int age, int memberID, String speciality) {
		super(name, age, memberID);
		setSpeciality(speciality);

	}
	
	
	public void setSpeciality( String speciality) {
		for(String p : profession) {
			if (p.equalsIgnoreCase(speciality)) {
			    this.speciality = p;
			    return;
			}
		}
			throw new IllegalArgumentException("Invalid speciality");
	}
	
	public boolean isAvailable() {
	    return available;
	}
	
	public void setAvailable(boolean availability) {
		this.available = availability;
	}
	
	public boolean canHelp(String need) {
		return available && speciality.equalsIgnoreCase(need);
	}
	
	public String toString() {
		return "[PERFORMANCE STAFF] " +  super.toString() + ", Specialty: " + speciality;
	}
}

