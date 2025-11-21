package challenge4_Banque_Comptes;

public class CompteCourant extends Compte{
    private double limitDecouvert;

    public CompteCourant(int numero, double solde, double limitDecouvert) {
        super(numero, solde);
        this.limitDecouvert = limitDecouvert;
    }

    public double getLimitDecouvert() {
        return limitDecouvert;
    }

    public void setLimitDecouvert(double limitDecouvert) {
        this.limitDecouvert = limitDecouvert;
    }

    @Override
    public void retirer( double montant) {
        if(montant<=limitDecouvert){
            solde -= montant;
            System.out.println("Solde Retaire : " + montant+ " Nouveau sold "+ solde);
        }else{
            System.out.println("Solde Retaire insuffisant " );
        }
    }

}
