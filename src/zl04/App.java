package zl04;

public class App {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation("Gdańsk");
        station.addReading(-2.5);
        station.addReading(4.0);
        station.addReading(80);
        station.addReading(-6.0);
        station.addReading(7.5);
        station.addReading(3.0);
        station.addReading(1.0);
        station.addReading(0.0);
        station.addReading(4.5);
        System.out.println(station.getTemperatureRapot());
    }
}
