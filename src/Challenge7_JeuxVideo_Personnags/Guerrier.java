package Challenge7_JeuxVideo_Personnags;

public class Guerrier extends Personnage {
    public Guerrier(String nom, int PoinDive) {
            super(nom, PoinDive);
    }
    @Override
    public void attaquer(Personnage cible) {
        int detags =10;
        cible.recevoirDegats(detags);
        System.out.println( nom+ "attqaue "+cible.nom +" et lui enleve "+detags+" pv");
    }

}
