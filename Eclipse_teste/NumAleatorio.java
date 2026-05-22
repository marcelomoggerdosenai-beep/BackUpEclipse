package Eclipse_teste;

import java.util.Random;
import java.util.Scanner;

public class NumAleatorio {

	public static void main(String[]args) {
		
		
		 Scanner ler = new Scanner(System.in); {
			Random ale = new Random();{
			
			int numAle, numDig;
			System.out.println("Informe um numero de 1 a 10");
			
			numDig = ler.nextInt();
			
			numAle = ale.nextInt(10)+1;
			ler.close();
			if (numAle == numDig) {
				System.out.println("Parabens você acertou!!!!!");
			}
			else System.out.println("você errou caba safado o numero era: "+ numAle);
			}
		 };
	}
}
		 
	
		
	
	
	
	
	

