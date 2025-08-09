package OOPs;

public class Employee {
	int Empid;
	String Ename;
	String Ejob;
	int Esl;
	
	Employee(int Empid,String Ename,String Ejob,int Esl){
		this.Empid = Empid;
		this.Ename = Ename;
		this.Ejob = Ejob;
		this.Esl = Esl;
			}
	void Display() {
		System.out.println(Empid);
		System.out.println(Ename);
		System.out.println(Ejob);
		System.out.println(Esl);
	}
	void Show() {
		System.out.println("Next Employee Data");
	}
	public static void main(String[] args) {
		Employee Emp1 = new Employee(123, "Mothi", "SW Test Engineer", 50000);
		Emp1.Display();
		Emp1.Show();
		
	}
	

}
