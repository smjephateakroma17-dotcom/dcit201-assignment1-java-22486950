
// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 2: Inheritance

public class Taxi extends Vehicle {

    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + airConditioned;
    }
}

