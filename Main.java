package tp3;

import java.util.Scanner;

public class Main {
public static boolean check(int n) {
	return n%2==0;
}
public static int saisi() {
	Scanner sc=new Scanner(System.in);
	System.out.println("entrer un nombre:");
	if(sc.hasNextInt()){
		int n=sc.nextInt();
		return n;
	}else { System.out.println("n'est pas entier:");
	return 0;
	}
}
public static void main(String[] args) {
	int m=saisi();
	if(check(m)) System.out.println(m+" est pair");
	else System.out.println(m+" est impair");
}
}
