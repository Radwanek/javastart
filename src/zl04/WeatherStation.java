package zl04;

public class WeatherStation {
    private String name;
    private double[] temperatures = new double[MAXREADINGS];
    private static int readerCounter;
    private static final int MAXREADINGS = 7;

    public WeatherStation(String name) {
        this.name = name;
    }

    public void addReading(double temp) {

        if (temp < -50 || temp > 50) {
            System.out.println("Temp out of range");
            return;
        } else if (readerCounter < MAXREADINGS) {
            temperatures[readerCounter] = temp;
            readerCounter++;
        } else {
            for (int i = 0; i < MAXREADINGS - 1; i++) {
                temperatures[i] = temperatures[i + 1];
            }
            temperatures[MAXREADINGS - 1] = temp;
        }
    }

    public double getAverageOfTemperatures() {
        if (readerCounter == 0) {
            return 0.0;
        }
        double sumOfTemps = 0;
        for (int i = 0; i < readerCounter; i++) {
            sumOfTemps += temperatures[i];
        }
        return sumOfTemps / readerCounter;
    }

    public double getMaxTemperature() {
        if (readerCounter == 0) {
            return 0.0;
        }
        double maxTempRead = temperatures[0];
        for (int i = 0; i < readerCounter; i++) {
            if (temperatures[i] > maxTempRead) {
                maxTempRead = temperatures[i];
            }
        }
        return maxTempRead;
    }

    public int freezingDays() {
        if (readerCounter == 0) {
            return 0;
        }
        int freezingDaysCounter = 0;
        for (int i = 0; i < readerCounter; i++) {
            if (temperatures[i] <= 0){
                freezingDaysCounter++;
            }
        }
        return freezingDaysCounter;
    }

    public void getTemperatureRapot(){
        System.out.print(name+": ");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.print(temperatures[i]+" ");
        }
        System.out.print(",średnia: " + getAverageOfTemperatures());
        System.out.print(",najcieplej: " + getMaxTemperature());

    }



}
