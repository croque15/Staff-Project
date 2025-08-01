// Subclass , representing administators
public class Administrator extends Staff {
	private String department;
	// Constructor (sets department)
	public Administrator(String name, int id, double salary, String department) {
		super(name, id, salary);
		this.department = department;
	}
	// Implementation of the work() method specific to administrators
	@Override
	public void work() {
		System.out.println(name + " is managing the " + department + " department.");
	}

	@Override
	public String toString() {
		return super.toString() + ", Department: " + department;
	}
}
