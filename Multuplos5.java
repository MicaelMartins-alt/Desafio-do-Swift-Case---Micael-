package TernarioSwitchCase;

import java.util.Scanner;

public class Multuplos5 {
	public static void main(String[] args) {
		double a;
		Scanner ler = new Scanner (System.in);
		
		System.out.println("Informe um valor: ");
		a = ler.nextDouble();
		
		String mensage = a % 5 == 0 ? "O valor é múltiplo de 5" : "O valor digitado não é multiplo de 5";
		System.out.println(mensage);
		ler.close();
	}
}