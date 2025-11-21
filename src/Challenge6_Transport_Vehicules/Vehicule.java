package Challenge6_Transport_Vehicules;

public class Vehicule {
    private String marque;
    private String modele;
    public Vehicule(String marque, String modele) {
        this.marque = marque;
        this.modele = modele;
    }
   void  Demarrer(){
        System.out.println("Demarrer");
    }
    public double calculAutonomie(){
        return 0;
    }

}
