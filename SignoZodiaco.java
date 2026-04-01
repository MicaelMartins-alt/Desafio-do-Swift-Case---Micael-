package TernarioSwitchCase;

import java.util.Scanner;

public class SignoZodiaco {
	    public static void main(String[] args) {
	        Scanner ler = new Scanner(System.in);

	        System.out.print("Digite o dia: ");
	        int dia = ler.nextInt();

	        System.out.print("Digite o mês (1-12): ");
	        int mes = ler.nextInt();

	        String signo = "";

	        switch (mes) {
	            case 1:
	                signo = (dia <= 19) ? "Capricórnio" : "Aquário";
	                break;
	            case 2:
	                signo = (dia <= 18) ? "Aquário" : "Peixes";
	                break;
	            case 3:
	                signo = (dia <= 20) ? "Peixes" : "Áries";
	                break;
	            case 4:
	                signo = (dia <= 19) ? "Áries" : "Touro";
	                break;
	            case 5:
	                signo = (dia <= 20) ? "Touro" : "Gêmeos";
	                break;
	            case 6:
	                signo = (dia <= 20) ? "Gêmeos" : "Câncer";
	                break;
	            case 7:
	                signo = (dia <= 22) ? "Câncer" : "Leão";
	                break;
	            case 8:
	                signo = (dia <= 22) ? "Leão" : "Virgem";
	                break;
	            case 9:
	                signo = (dia <= 22) ? "Virgem" : "Libra";
	                break;
	            case 10:
	                signo = (dia <= 22) ? "Libra" : "Escorpião";
	                break;
	            case 11:
	                signo = (dia <= 21) ? "Escorpião" : "Sagitário";
	                break;
	            case 12:
	                signo = (dia <= 21) ? "Sagitário" : "Capricórnio";
	                break;
	            default:
	                signo = "Mês inválido!";
	        }

	        System.out.println("Seu signo é: " + signo);

	        ler.close();
	    }
	}