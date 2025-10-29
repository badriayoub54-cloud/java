package TP1;
import java.util.Scanner;
public class Saisi {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int c,a,b,s=0;
		System.out.println("entrer votre nom");
		String nom=sc.nextLine();
		System.out.println("entrer a:");
		a=sc.nextInt();
		System.out.println("entrer b:");
		b=sc.nextInt();
		System.out.println("entrer c:");
		c=sc.nextInt();
        s=a+b+c;
        
        System.out.println("bonjour "+nom+ " la somme est "+s);
	}

}
