package Challenge_2_Employes_Salairee;

public class EmployeHoraire extends Employee {
    int  horaireTravailles;
       double tauxHoraire;

       public EmployeHoraire(String name,double salaryBase, int horaireTravailles,int tauxHoraire) {
           super(name,salaryBase);
           this.horaireTravailles = horaireTravailles;
           this.tauxHoraire = tauxHoraire;
       }
       @Override
       public double calculateSalary() {
           return salaryBase + horaireTravailles * tauxHoraire ;
       }
}
