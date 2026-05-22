package Eclipse_teste;

import java.util.Scanner;

public class SlaBro {
	public class Login {

		public static void main(String[] args) {

			Scanner entrada = new Scanner(System.in);

			String usuarioCorreto = "tuffinho";
			String senhaCorreta = "3456";

			String usuario;
			String senha;

			int tentou = 3;

			while (tentou > 0) {

				System.out.println("Digite o usuário:");
				usuario = entrada.next();

				System.out.println("Digite a senha:");
				senha = entrada.next();

				if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {
					System.out.println("Logou meu neguinho");
					break;
				} 
				else {
					tentou--;
					System.out.println("Ta errado meu chefe tenta denovo ai");
					System.out.println("tu tem isso aqui de tentativas: " + tentou);
				}
			}

			if (tentou == 0) {
				System.out.println("Ta achando q é tuff");
			}

			entrada.close();
		}
	}
}

