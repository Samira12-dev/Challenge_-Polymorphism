package C1_Form_geometrique;

public class Main {
    public static void main(String[] args) {
  Form [] forms = new Form[3];
  forms[0] =new Cercle(5);
  forms[1] =new Rectangle(5,5);
  forms[2] =new Triangle(5,15);

  for(Form form:forms){
      if(form ==forms[0]){
      System.out.println("Area of circle is ="+form.calculateArea());
      }else if(form ==forms[1]){
          System.out.println("Area of rectangle is ="+form.calculateArea());
      }else if(form ==forms[2]){
          System.out.println("Area of triangle is ="+form.calculateArea());
      }else {
          System.out.println("Erreur !");
      }
  }

    }
}