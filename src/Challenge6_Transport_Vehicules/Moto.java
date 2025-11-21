package Challenge6_Transport_Vehicules;

public class Moto extends Vehicule{
    private double capaciteReservoir = 20;
    private double consommation = 0.04;
    public Moto(String marque, String modele){
        super(marque,modele);
    }
    @Override
    public void Demarrer(){
        System.out.println(" La moto Demarrer");
    }
    @Override
    public double calculAutonomie(){
        return (capaciteReservoir / consommation);
    }
}
