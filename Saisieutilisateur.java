package tp;
import java.util.Scanner;
public class Saisieutilisateur {
	public static boolean parite(int n) {
		return n%2==0;
	}
     public static int saisi() {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("Entrer n:");
    	 if(sc.hasNextInt()) {
    		 int n=sc.nextInt();
    		 return n;
    	 }else {System.out.println("n'est pas entier:");
    	 return 0;
    	 }
     }
	public static void main(String[] args) {
		int m=saisi();
        if(parite(m)) System.out.println(m+" est pair");
        else System.out.println(m+" est impair");
	}

}
