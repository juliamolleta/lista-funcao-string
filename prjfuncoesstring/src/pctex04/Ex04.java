package pctex04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		
		System.out.println("digite uma palavra");		
		String palavra1= receba.nextLine();
		String palavra2= new StringBuilder(palavra1).reverse().toString();
		System.out.println(palavra2);
		
	receba.close();	
	}

}
