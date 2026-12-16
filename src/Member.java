
public class Member {
	private String name;
	private int age;
	private int memberID;
	
	public Member (String name, int age, int memberID) {
		if(age<0) {
			throw new IllegalArgumentException("not a valid age");
		}
		else {
			this.age = age;
		}		
		this.name = name;
		this.memberID = memberID;
		
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public int getMemberID() {
		return memberID;
	}
	
	public String toString() {
		return "ID: " + memberID + ", Name: " + name  + ", Age: " + age;
	}
}
