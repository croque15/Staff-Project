// Abstract class to define common properties and to make sure work() method is in all subclasses
public abstract class Staff {
	protected String name;
	protected int id;
	protected double salary;
	// constructor
	public Staff(String name, int id, double salary) {
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	// abstract method (has to be implemented by other subclasses) 
	public abstract void work();

	// toString method
	@Override
	public String toString() {
		return "Name: " + name + ", ID: " + id + ", Salary: $" + salary;
	}
 }