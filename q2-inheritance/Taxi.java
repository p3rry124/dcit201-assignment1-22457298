public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.2;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String answer = "No";
        if (airConditioned) {
            answer = "Yes";
        }
        return super.getDetails() + " | A/C: " + answer;
    }
}
s fr