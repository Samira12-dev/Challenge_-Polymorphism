package Challenge6_Transport_Vehicules;

public class Voiture extends Vehicule{
    private double capaciterReservoir= 30;
    private double consomation =0.10;

    public Voiture( String marque, String modele ){
        super(marque,modele);
    }
    @Override
    public void Demarrer(){
        System.out.println(" La voiture Demarrer");
    }
    @Override
    public double calculAutonomie(){
        return (capaciterReservoir /consomation);
    }

}
