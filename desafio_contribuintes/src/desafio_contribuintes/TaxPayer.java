package desafio_contribuintes;

public class TaxPayer {

    private double salaryIncome;
    private double servicesIncome;
    private double capitalIncome;
    private double healthSpending;
    private double educationSpending;

    public TaxPayer(double salaryIncome, double servicesIncome, double capitalIncome,
                    double healthSpending, double educationSpending) {
        this.salaryIncome = salaryIncome;
        this.servicesIncome = servicesIncome;
        this.capitalIncome = capitalIncome;
        this.healthSpending = healthSpending;
        this.educationSpending = educationSpending;
    }

    public double getSalaryIncome() {
        return salaryIncome;
    }

    public double getServicesIncome() {
        return servicesIncome;
    }

    public double getCapitalIncome() {
        return capitalIncome;
    }

    public double getHealthSpending() {
        return healthSpending;
    }

    public double getEducationSpending() {
        return educationSpending;
    }

    

    
    public double salaryTax() {
        double monthly = salaryIncome / 12.0;

        if (monthly < 3000.0) {
            return 0.0;
        }
        else if (monthly < 5000.0) {
            return salaryIncome * 0.10;
        }
        else {
            return salaryIncome * 0.20;
        }
    }

    
    public double servicesTax() {
        return servicesIncome * 0.15;
    }

    
    public double capitalTax() {
        return capitalIncome * 0.20;
    }

    
    public double grossTax() {
        return salaryTax() + servicesTax() + capitalTax();
    }

   
    public double taxRebate() {
        double maxDeduction = grossTax() * 0.30;
        double actualExpenses = healthSpending + educationSpending;

        return Math.min(actualExpenses, maxDeduction);
    }

    
    public double netTax() {
        return grossTax() - taxRebate();
    }
}

