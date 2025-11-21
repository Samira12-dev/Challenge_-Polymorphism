package Challenge_2_Employes_Salairee;

public class Manager extends Employee {
    double prime;
    public Manager(String name, double salary, double prime) {
        super(name, salary);
       this.prime=prime;
    }
    @Override
    public double calculateSalary() {
        return salaryBase + prime;
    }
}
