package zl04;

public class App {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation("Gdańsk");
        station.addReading(5.1);
        station.addReading(1.3);
        station.addReading(2.5);
        station.getTemperatureRapot();
    }
}
