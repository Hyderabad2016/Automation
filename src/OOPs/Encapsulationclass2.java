package OOPs;

public class Encapsulationclass2 {

	public static void main(String[] args) {
		Encapsulationclass1 obj = new Encapsulationclass1();
		
		// setting values of variables
		obj.setage(25);
		obj.setname("Mothi");
		
		System.out.println("My Name is"+ obj.getname());
		System.out.println("My Age is"+ obj.getAge());

	}

}
