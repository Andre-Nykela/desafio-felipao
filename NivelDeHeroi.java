import java.util.Scanner;

public class NivelDeHeroi {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double xp = 0.0;
		System.out.print("Qual o seu nome Heroi? ");
		String nome = sc.nextLine();
		System.out.print("Qual o seu XP? ");
		xp = sc.nextDouble();
		String[] nivel = new String[] { "Ferro", "Bronze", "Prata", "Ouro", "Platina", "Ascendente", "Imortal",
				"Radiante" };

		for (int i = 1; i > 0; i++) {
			System.out.println();
			if (xp <= 1000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[0]);
			} else if (xp >= 1001 && xp <= 2000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[1]);
			} else if (xp >= 2001 && xp <= 5000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[2]);
			} else if (xp >= 5001 && xp <= 7000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[3]);
			} else if (xp >= 7001 && xp <= 8000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[4]);
			} else if (xp >= 8001 && xp <= 9000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[5]);
			} else if (xp >= 9001 && xp <= 10000) {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[6]);
			} else {
				System.out.println("O Heroi de nome " + nome + " esta no nivel " + xp + " de " + nivel[7]);
			}

			System.out.println();
			System.out.println(nome + ", Gostaria de saber outro Nivel ?");
			System.out.print("Digite Y ou N: ");
			System.out.println();
			char yes = sc.next().toLowerCase().charAt(0);
			if (yes == 'y') {
				System.out.print("Escreva outro XP: ");
				xp = sc.nextDouble();
			} else {
				i = -i;
			}
		}
		if (xp <= 1000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[0]);
		} else if (xp >= 1001 && xp <= 2000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[1]);
		} else if (xp >= 2001 && xp <= 5000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[2]);
		} else if (xp >= 5001 && xp <= 7000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[3]);
		} else if (xp >= 7001 && xp <= 8000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[4]);
		} else if (xp >= 8001 && xp <= 9000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[5]);
		} else if (xp >= 9001 && xp <= 10000) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[6]);
		} else if (xp >= 10001) {
			System.out.println();
			System.out.println("Ok, seu nivel atual é de: " + xp + " de " + nivel[7]);
		}
		sc.close();
	}
}
