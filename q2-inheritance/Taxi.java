// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 2: Inheritance

class Taxi extends Vehicle {
    private final boolean airConditioned;
    public Taxi(String reg, double baseFare, boolean airConditioned) {
       super(reg, 4, baseFare);
       this.airConditioned = airConditioned;
    } 
    @Override public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.2 : fare;
    }
    @Override public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}