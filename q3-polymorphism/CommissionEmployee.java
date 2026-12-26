// Name: Wilson Francisca Naa Ayorkor
//Student ID: 22435165
// Question 3: Polymorphism

class CommissionEmployee extends Employee {
    private final double sales;
    private final double commissionRate;
    public CommissionEmployee(String name, String id, double base, double sales, double commissionRate) {
        super(name, id, base);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }
    public double getSales() { return sales; }
    @Override public double calculatePay() { return super.calculatePay() + sales * commissionRate; }
    @Override public String getRole() { return "Commission"; }
}