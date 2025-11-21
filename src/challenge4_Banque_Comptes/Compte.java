package challenge4_Banque_Comptes;

public class Compte {
    int numero;
   double solde;
public Compte(int numero, double solde){
    this.numero=numero;
    this.solde=solde;
}
   public void verser(double montant ){
      solde += montant ;
       System.out.println("Versersement de  "+montant+ "Nouveau sold "+solde);
   }
   public void retirer(double montant ){
    if( montant<=solde){
        solde -= montant ;
        System.out.println("Retrait de  "+montant+ "Nouveau sold "+solde);
    }else {
        System.out.println("Retra non valide  ");
    }

   }
   public double getSolde(){
    return solde;
   }

}
