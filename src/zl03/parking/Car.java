package zl03.parking;

public class Car {
    private final String brand;
    private final String model;
    private final int year;
    private double mileage;
    private static int totalCarsCreated = 0;

    public Car drive(int kmDrived) {
        if (kmDrived > 0) {
            double newMileage = this.mileage + kmDrived;
            this.mileage = newMileage;
        }
        return this;
    }

    public int getYear() {
        return year;
    }

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        totalCarsCreated++;
    }

    public double getMileage() {
        return mileage;
    }

    public Car(Car car) {
        this(car.brand, car.model, car.year);
        this.mileage = car.mileage;
    }

    public static int getTotalCarsCreated() {
        return totalCarsCreated;
    }

    public String getDescription() {
        return "Vehicle: " + brand + " " + model + " " + mileage + " " + year;
    }

}
