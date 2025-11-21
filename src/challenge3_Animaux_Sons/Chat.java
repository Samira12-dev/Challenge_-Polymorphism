package challenge3_Animaux_Sons;

public class Chat extends Animaux{
    public Chat(String nom){
        super(nom);
    }
    @Override
    public void faireSon(){
        System.out.println("Chat faire son");
    }
    public void manger(){
        System.out.println(nom+ " eats Mouse" );
    }
}
