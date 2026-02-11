package traductor;

public interface Traductor {

	void traducir();
	
	// metodos con  implementacion default
	
	default void iniciarTraductor() {
		System.out.println("iniciando traductor");
	}
	
	
}

class ingles implements Traductor{
	@Override
	public void traducir() {
		System.out.print("Traduzco a ingles");
	}
}

class PruebaTraductor{
	public static void main(String[] args) {
		Traductor ingles = new ingles();
		ingles.iniciarTraductor();
		ingles.traducir();
	}
	
}
