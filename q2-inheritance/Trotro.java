// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 2: Inheritance

class Trotro extends Vehicle {
    private final String route;
    public Trotro(String reg, int capacity, double baseFare, String route) {
        super(reg, capacity, baseFare);
        this.route = route;
    }
    @Override public double calculateFare(double km) { return baseFare + 0.80 * km; }
    @Override public String getDetails() { return super.getDetails() + " | Route: " + route; }
}