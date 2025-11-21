package Challenge6_Transport_Vehicules;

import challenge5.PaiementCarte;
import challenge5.PaiementCash;
import challenge5.PaiementVirement;
import challenge5.Paiment;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehicule> vehicules = new ArrayList<Vehicule>();
        vehicules.add(new Voiture("Range Rover", "Mercides"));
        vehicules.add(new Moto("Tmax","R1"));
        vehicules.add(new Camion("Volvo","FH&"));
        for(Vehicule v : vehicules){
            v.Demarrer();
            System.out.println("Autonomie : "+ v.calculAutonomie()+"km");

        }
    }
}