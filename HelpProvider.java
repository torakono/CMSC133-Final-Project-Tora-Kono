
public interface HelpProvider {
	boolean canHelp(String need);
	void setAvailable(boolean available);
	boolean isAvailable();
}
