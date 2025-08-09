package OOPs;

public class Encapsulationclass1 {
	// variable declare as private
	// these private variables can only be accessed by public method of class
	private int age;
	private String name;
	//getter method to access public method
	public int getAge() {
		return age;
		}
	
	public String getname() {
		return name;
	}
	
	//setter method to access private method
	public void setage(int inputage) {
		age = inputage;
		}
	
	public void setname(String inputname) {
		name = inputname;
	}
		
	

}
