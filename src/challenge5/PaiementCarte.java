package challenge5;

public class PaiementCarte extends Paiment {
//    public PaiementCarte(double montant) {
//        super(montant);
//    }
    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiment par carte : "+montant +"dh");
    }
}
