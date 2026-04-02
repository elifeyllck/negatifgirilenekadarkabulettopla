package TemelKavramlaVeDegiskenler;

import java.util.Scanner;

public class negatifgirilenekadarkabulettopla {

	public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int sayi,toplam=0;
   
    while (true) {
    System.out.println("sayı giriniz");
    sayi=scan.nextInt();
    if(sayi>0) {
    toplam+=sayi;		
    }else if(sayi<0) {
    System.out.println("Negatif bir sayı girdiniz.");
    System.out.println("Toplam="+toplam);
    break;
    	}
    }
    
	}

}
