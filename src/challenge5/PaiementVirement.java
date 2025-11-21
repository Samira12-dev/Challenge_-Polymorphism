package challenge5;

public class PaiementVirement extends Paiment{
//    public PaiementVirement(double montant) {
//        super(montant);
//    }
    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement par virement bancaire  "+montant +"dh");
    }
}
