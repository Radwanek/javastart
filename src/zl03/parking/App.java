package zl03.parking;

public class App {
    public static void main(String[] args) {
        Car[] cars = new Car[4];

        cars[0] = new Car("Toyota", "Corolla", 2004);
        cars[1] = new Car("Lexus", "ES", 2021);
        cars[2] = new Car("Mazda", "RX-7", 1997);
        cars[3] = new Car(cars[1]);

        cars[1].drive(120).drive(80);
        cars[0].drive(1200).drive(8);
        cars[2].drive(24).drive(500);

        getAllCarsDescription(cars);
        System.out.println("-----------------------------");
        System.out.println("Number of cars to inspect: " + countCarsToGetInspected(cars) + " from " + Car.getTotalCarsCreated());
        System.out.println("Total cars mileage: " + getCarsTotalmileage(cars));
        System.out.println("Car with highest mileage: " + getBiggestMileageCar(cars).getDescription());

    }

    private static void getAllCarsDescription(Car[] cars) {
        for (Car car : cars) {
            System.out.println(car.getDescription());
        }
    }

    private static double getCarsTotalmileage(Car[] cars) {
        double totalMileage = 0;

        for (int i = 0; i < cars.length; i++) {
            totalMileage += cars[i].getMileage();

        }
        return totalMileage;
    }

    private static int countCarsToGetInspected(Car[] cars) {
        int carsToInspectcounter = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].getYear() < 2015 || cars[i].getMileage() > 10_000) {
                carsToInspectcounter++;
            }
        }
        return carsToInspectcounter;
    }

    private static Car getBiggestMileageCar(Car[] cars) {
        Car biggestMileageCar = cars[0];
        for (Car car : cars) {
            if (car.getMileage() > biggestMileageCar.getMileage()) {
                biggestMileageCar = car;
            }
        }
        return biggestMileageCar;
    }
}
