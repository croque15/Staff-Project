// Subclass , defines teachers
public class Teacher extends Staff {
	private String subject;

	// Constructor (uses super() to initalize inherited things, also sets subject)
	public Teacher(String name, int id, double salary, String subject) {
		super(name, id, salary);
		this.subject = subject;
	}
	// Implementation of the abstract method work()
	@Override
	public void work() {
		System.out.println(name + " is teaching " + subject + ".");
	}
	
	@Override
	public String toString() {
		return super.toString() + ", Subject: " + subject;
	}
}
