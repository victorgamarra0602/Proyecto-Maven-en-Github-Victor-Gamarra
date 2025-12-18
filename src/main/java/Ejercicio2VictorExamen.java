import java.util.Scanner;

public class Ejercicio2VictorExamen {

	public static void main(String[] args) {
		Scanner readFromConsole = new Scanner(System.in);

		CharSequence a= "A";
		CharSequence e= "E";
		CharSequence i= "I";
		CharSequence o= "U";
		CharSequence u= "U";
		boolean bien = false;

		
		String frase;
		System.out.println("Ejercicios Frase");
		
		do {
		System.out.print("Dime una frase:");
		frase = readFromConsole.nextLine();

		if (frase.toUpperCase().contains(a) || frase.toUpperCase().contains(e) || frase.toUpperCase().contains(i) || frase.toUpperCase().contains(o) || frase.toUpperCase().contains(u)) 
		{
			bien = true;
			
		}
		
		
		if (frase.length() < 10 ) {
			System.out.println("Error: la frase debe tener al menos 10 caracteres");
		
		}
		if (frase.endsWith(" ") || frase.startsWith(" ") ) {
			System.out.println("Error: la frase no puede empezar ni terminar con  espacio");
		}
		
		if (bien == false) {
			System.out.println("Error: la frase debe tener al menos una vocal");
		}
		
			
		} while (frase.length() < 10 || frase.endsWith(" ") || frase.startsWith(" ")  );
		
		System.out.println("Frase valida. Analizando...");
		
		System.out.println("Número de vocales:");
		
		
		
		String espacios;
		espacios = "";
		int cantidadvoc;
		
		System.out.println("Número de espacios:" + espacios);

		
		
		} 
	}

	
