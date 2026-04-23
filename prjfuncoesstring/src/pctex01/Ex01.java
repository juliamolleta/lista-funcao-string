package pctex01;

import java.util.Scanner;

public class Ex01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner receba = new Scanner(System.in);
		System.out.println("digite uma palavra");
		String palavra= receba.nextLine();
		System.out.println("o comprimento da string palavra é: " + palavra.length());
		
		System.out.println(palavra.toUpperCase());
		
	
		int vogais =0;
		palavra=palavra.toUpperCase();
		for (int i= 0; i <palavra.length(); i++) {
			char nome= palavra.charAt(i);
		
			if (nome== 'A'|| nome=='E'|| nome=='I'||nome== 'O'||nome=='U') {
				vogais ++;
				
			}
			
		}
		System.out.println("o numero de vogais é = "+ vogais);
		receba.close();
		
		}
	}


