// Subclass , representing janitors
public class Janitor extends Staff {
	private String shift;
	// Constructor (sets shift)
	public Janitor(String name, int id, double salary, String shift) {
		super(name, id, salary);
		this.shift = shift;
	}
	// Implementation of work() method, specific to janitors
	@Override
	public void work() {
		System.out.println(name + " is cleaning during the " + shift + " shift.");
	}

	@Override
	public String toString() {
		return super.toString() + ", Shift: " + shift;
	}
}