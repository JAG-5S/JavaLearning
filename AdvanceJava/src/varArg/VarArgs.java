package varArg;

public class VarArgs {

	public static void main(String[] args) {
		// printNumbers(1, 2, 3, 4, 5);
		variousParameters("Joag", 1, 2, 3);
	
	
	}
	
	static void variousParameters(String name, int... numbers ) {
		System.out.println("Name: " + name);
		printNumbers(numbers);
		
	}

	
	
	static void printNumbers(int... numbers) {
		for(int i=0;i< numbers.length;i++)
			System.out.print(numbers[i] + " ");
	}
}
