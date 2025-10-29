package tp;
import java.util.Scanner;
public class bissextile {
    public static boolean bissextile(int n) {
    	return (n%4==0&&n%100!=0)||(n%400==0);
    }
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("entrer une annee");
		int annee=sc.nextInt();
		if(bissextile(annee)) System.out.println(annee+" est bissextile");
		else System.out.println(annee+" est non bissextile");

	}

}
