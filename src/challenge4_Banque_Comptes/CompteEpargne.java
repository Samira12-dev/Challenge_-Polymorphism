package challenge4_Banque_Comptes;

public class CompteEpargne extends Compte{
    private double tauxInteret;
    public CompteEpargne(int numero,double solde, double tauxInteret){
        super(numero,solde);
        this.tauxInteret=tauxInteret;
    }
    public void appliquerInteret(){
        double interet = solde *tauxInteret;
        solde+=interet;
        System.out.println("Interet appliquer = "+interet+ "sold :"+solde);
    }
}
