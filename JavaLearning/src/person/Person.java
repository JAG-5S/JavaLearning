package person;

public class Person {
	
	String name;
	String surname;
	
	void showPerson() {
		System.out.println("Name: " + name);
		System.out.println("Apellidos: " + surname);
		
	}
	
	
	public static void main(String[] args) {
		System.out.println("***Creation of object class and object person***");
		Person object1 = new Person();
		object1.name = "Donalt";
		object1.surname = "Reagan";
		object1.showPerson();
		//Object2 
		Person object2 = new Person();
		object2.name = "Takemura";
		object2.surname = "Harasaky";
		object2.showPerson();
		
	
	}

}
