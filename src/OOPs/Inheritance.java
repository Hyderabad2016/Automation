package OOPs;
class Animal{

	void Eat() {
		System.out.println("Animal is Eating");
		}
	}
	class Dog extends Animal{
	
		void Bark() {
			System.out.println("Dog is barking");
			}
	}
		
	public class Inheritance {
	public static void main(String[] args) {
		Dog obj = new Dog();
			obj.Eat();
			obj.Bark();
		}

}
	



