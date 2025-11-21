package challenge4_Banque_Comptes;

import Challenge_2_Employes_Salairee.EmployeCommission;
import Challenge_2_Employes_Salairee.EmployeHoraire;
import Challenge_2_Employes_Salairee.Employee;
import Challenge_2_Employes_Salairee.Manager;

public class Main {
    public static void main(String[] args) {

        System.out.println("-------Compte Courant------");
        CompteCourant c1= new CompteCourant(1,1000,500);
        c1.retirer(100);
        c1.retirer(1000);

        System.out.println("-------Compte Epagne------");
        CompteEpargne cE= new CompteEpargne(2,1300,0.50);
cE.appliquerInteret();
cE.appliquerInteret();
    }
}