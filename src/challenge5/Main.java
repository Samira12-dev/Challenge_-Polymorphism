package challenge5;

import challenge4_Banque_Comptes.CompteCourant;
import challenge4_Banque_Comptes.CompteEpargne;

public class Main {
    public static void main(String[] args) {
        Paiment p1 =new PaiementCarte();
        Paiment p2 =new PaiementCash();
        Paiment p3 =new PaiementVirement();
        traiterPaiement(p1,1000);
        traiterPaiement(p2,1500);
        traiterPaiement(p3,2000);
    }

    public static void traiterPaiement( Paiment p , double montant){
        p.effectuerPaiement(montant);
    }
}