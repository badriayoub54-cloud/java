package tp9;

public class Rectangle {
	package tp6;

	class Rectangle {
	private double longueur;
	private double largeur;
	public Rectangle(double longueur,double largeur) {
		this.longueur=longueur;
		this.largeur=largeur;
	}
	public double surface() {
		return largeur*longueur;
	}
	public void afficher() {
		System.out.println("la surface de votre rectangle de "+longueur+" longueur et de "+largeur+"est "+surface());
	}
	}


}
