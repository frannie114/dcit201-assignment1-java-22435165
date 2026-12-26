// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 3: Polymorphism


class HourlyEmployee extends Employee {
    private final double rate;
    private final double hours;
    public HourlyEmployee(String name, String id, double rate, double hours) {
        super(name, id, 0);
        this.rate = rate;
        this.hours = hours;
    }
    public double getHours() { return hours; }
    @Override public double calculatePay() {
        double normal = Math.min(hours, 160);
        double extra = Math.max(hours - 160, 0);
        return normal * rate + extra * rate * 1.5;
    }
    @Override public String getRole() { return "Hourly"; }
}