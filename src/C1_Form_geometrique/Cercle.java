package C1_Form_geometrique;

public class Cercle extends Form {
    double rayon;
    public Cercle(double rayon) {
        this.rayon = rayon;
    }
    @Override
    public double calculateArea() {
        return 3.14 * rayon * rayon;
    }
}
