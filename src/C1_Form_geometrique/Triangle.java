package C1_Form_geometrique;

public class Triangle extends Form{
    private double base;
    private double hauteur;
    public Triangle(double base, double hauteur) {
        this.base = base;
        this.hauteur = hauteur;
    }
    @Override
    public double calculateArea() {
        return (base * hauteur)/2;
    }
}
