package C1_Form_geometrique;

public class Rectangle extends Form{
    double largeur;
    double hauteur;
    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }
    @Override
    public double calculateArea() {
        return largeur * hauteur;
    }

}
