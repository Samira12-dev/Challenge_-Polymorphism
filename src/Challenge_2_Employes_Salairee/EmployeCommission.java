package Challenge_2_Employes_Salairee;

public class EmployeCommission extends Employee {
    double ventes;
    double commission;
    public EmployeCommission(String name, double salaryBase, double ventes, double commission) {
        super(name,salaryBase);
        this.ventes = ventes;
        this.commission = commission;
    }
    @Override
    public double calculateSalary() {
        return salaryBase +(ventes * commission) ;

    }
}
