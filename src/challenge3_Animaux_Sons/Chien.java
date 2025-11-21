package challenge3_Animaux_Sons;

public class Chien extends Animaux {
    public Chien(String nom){
        super(nom);
    }
    @Override
    public void faireSon(){
        System.out.println("Chien faire son");
    }
    @Override
    public void manger(){
        System.out.println(nom+" eats Meat");
    }
}
