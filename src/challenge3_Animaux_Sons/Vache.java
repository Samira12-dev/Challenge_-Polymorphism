package challenge3_Animaux_Sons;

public class Vache extends Animaux{
    public Vache(String nom){
        super(nom);
    }
    @Override
    public void faireSon(){
        System.out.println("Vache faire son");
    }
    public void manger(){
        System.out.println(nom +" eats grass");
    }
}
