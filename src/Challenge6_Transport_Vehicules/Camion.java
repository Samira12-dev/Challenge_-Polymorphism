package Challenge6_Transport_Vehicules;

public class Camion extends Vehicule{
    private double capaciterReservoir =100;
    private double consomation= 2.24;
    public Camion(String marque, String modele){
        super(marque,modele);
    }
    @Override
    public void Demarrer(){
        System.out.println(" La Camion Demarrer");
    }
    @Override
    public double calculAutonomie(){
        return (capaciterReservoir/consomation);
    }
}
