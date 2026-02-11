package animal;

public class Animal {
	protected void hacerSonido() {
		System.out.println("El animal hace un sonido");
	}
}

class Perro extends Animal{
	public void hacerSonido() {
		System.out.println("El perro hace woff");
	}
}
class Gato extends Animal{
	protected void hacerSonido() {
		System.out.println("El Gato hace miau");
	}
}

class PruebaAnimal{
	
	static void inprimirSonido(Animal animal) {
		animal.hacerSonido();
	}
	
	public static void main(String[] args) {
	
		Animal animal1 = new Animal();
		inprimirSonido(animal1);
	
		Perro animal2 = new Perro();
	
		inprimirSonido(animal2);
	
	}
	
}