package pctex02;

import java.util.Scanner;

public class ex02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner receba = new Scanner(System.in);
		 
		 System.out.println("digite uma palavra: ");
		 String palavra= receba.nextLine();
         String palavra2= new StringBuilder(palavra).reverse().toString();
          
         if (palavra.equalsIgnoreCase(palavra2)) {
        	 System.out.println("é um palindromo");
        	 
         }else {
        	 System.out.println("nao é um palindromo");
         }
	}

}
