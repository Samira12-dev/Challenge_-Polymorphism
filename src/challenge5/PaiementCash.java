package challenge5;

public class PaiementCash extends Paiment{
//    public PaiementCash(double montant) {
//        super(montant);
//    }
    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement enespeces : "+montant +"dh");
    }
}
