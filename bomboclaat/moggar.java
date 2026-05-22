package bomboclaat;

import java.util.Scanner;

public class moggar {

	public static void main(String[] args) {
	double num1,num2,multiplicação;
	
	System.out.println("me fala um numero ai chefia");
	
	Scanner Ler=new Scanner(System.in);
	
	num1= Ler.nextDouble();
	
	System.out.println("Fala outro meu rei pra eu multiplicar ai");
	
	num2= Ler.nextDouble();
	
	multiplicação= num1 * num2;
			
	System.out.println("a multiplicação dos valores são "+multiplicação);
	
	
	}
}

