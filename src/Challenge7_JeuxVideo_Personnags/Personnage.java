package Challenge7_JeuxVideo_Personnags;

public class Personnage {
  protected String nom;
    protected int PoinDive;
    public Personnage(String nom, int PoinDive) {
        this.nom = nom;
        this.PoinDive = PoinDive;
    }


    public void attaquer(Personnage cible){
        System.out.println(nom + " attaque, mais la méthode n'est pas définie !");
    }
    public void recevoirDegats(int dg){
         PoinDive -= dg;
         if(PoinDive < 0){
             PoinDive = 0;
             System.out.println(cibleInfo());
         }
    }
    public String cibleInfo(){
        return nom+ "maintenant "+PoinDive;
    }

}
