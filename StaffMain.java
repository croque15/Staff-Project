// Main class to test the Staff inheritance hierarchy
public class StaffMain {
	public static void main(String[] args) {
		// creating instances of different types
		Staff teacher = new Teacher("Alice", 101, 50000, "Mathematics");
		Staff admin = new Administrator("Barbara", 102, 90000, "Dean of Students");
		Staff janitor = new Janitor("Hubert", 103, 30000, "Night");
		// Displaying the staff info
		System.out.println(teacher);
		teacher.work();

		System.out.println(admin);
		admin.work();

		System.out.println(janitor);
		janitor.work();
	}
}