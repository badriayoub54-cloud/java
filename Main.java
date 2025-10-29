package tp2;
import java.util.Scanner;
public class Rectangle {
	private double longueur ;
	private double largeur;
	public Rectangle(double longueur,double largeur) {
		this.longueur=longueur;
		this.largeur=largeur;
	} 
    public double surface() {
		return largeur*longueur;
	}
	public void afficher() {
		System.out.println("la surface de votre rectangle de "+longueur+" longueur et de "+largeur+" largeur est "+surface());
	}
	}

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("entrer  longueur:");
		double lo=sc.nextDouble();
		System.out.println("entrer largeur:");
		double la=sc.nextDouble();
		Rectangle r=new Rectangle(lo,la);
		r.afficher();
	}



}
