package pctex03;

import java.util.Scanner;

public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		System.out.println("digite uma corrente de numero:");
		String palavra = receba.nextLine(); 
		int uns = 0;
		for (char numerosum : palavra.toCharArray()) {
		
			if (numerosum == '1') {
		    uns++;	}
	
		
		}
		System.out.println("o numero de numeros um  é = "+ uns);
		receba.close();
		
		
		
}
	}


