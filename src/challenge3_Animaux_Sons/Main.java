package challenge3_Animaux_Sons;

import Challenge_2_Employes_Salairee.EmployeCommission;
import Challenge_2_Employes_Salairee.EmployeHoraire;
import Challenge_2_Employes_Salairee.Employee;
import Challenge_2_Employes_Salairee.Manager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animaux> animaux = new ArrayList<>();
        animaux.add(new Chien("Malinio"));
        animaux.add(new Chat("liona"));
        animaux.add(new Vache("Betsy"));
        System.out.println("------ Sonds of Animals-------");
        for (Animaux an:animaux){
            an.faireSon();
        }
        System.out.println("------ habits of Eating-------");
        for (Animaux an:animaux){
            an.manger();
        }
    }
}