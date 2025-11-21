package Challenge_2_Employes_Salairee;

import C1_Form_geometrique.Cercle;
import C1_Form_geometrique.Form;
import C1_Form_geometrique.Rectangle;
import C1_Form_geometrique.Triangle;

public class Main {
    public static void main(String[] args) {
  Employee[] employees = new Employee[4];
  employees[0]= new Employee("Samira",1200.0);
  employees[1]= new EmployeHoraire("Nawal",1300,10,15);
  employees[2]= new EmployeCommission("Ouiam",1350,55,0.05);
  employees[3]= new Manager("Ali",300,30);
  for (Employee e: employees) {
      System.out.println(e.name+ " salaire :"+e.calculateSalary());
  }

    }
}