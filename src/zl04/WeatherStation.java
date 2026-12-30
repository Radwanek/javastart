package zl04;

public class WeatherStation {
    private String name;
    private double[] temperatures = new double[MAXREADINGS];
    private int readerCounter;
    private static final int MAXREADINGS = 7;

    public WeatherStation(String name) {
        this.name = name;
    }

    public boolean addReading(double temp) {

        if (temp < -50 || temp > 50) {
            System.out.println("Temp " + temp + " out of range");
            return false;
        } else if (readerCounter < MAXREADINGS) {
            temperatures[readerCounter] = temp;
            readerCounter++;
        } else {
            for (int i = 0; i < MAXREADINGS - 1; i++) {
                temperatures[i] = temperatures[i + 1];
            }
            temperatures[MAXREADINGS - 1] = temp;
        }
        return true;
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

    public int getFreezingDays() {
        if (readerCounter == 0) {
            return 0;
        }
        int freezingDaysCounter = 0;
        for (int i = 0; i < readerCounter; i++) {
            if (temperatures[i] < 0) {
                freezingDaysCounter++;
            }
        }
        return freezingDaysCounter;
    }

    public String getTemperatureRapot() {
        if (readerCounter==0){
            return name+ " brak pomiarow";
        }
        StringBuilder raport = new StringBuilder();
        raport.append(name)
                .append(" ");
        for (int i = 0; i < readerCounter; i++) {
            raport.append(temperatures[i]).append(" ");
        }
        raport.append("Średnia: %.2f".formatted(getAverageOfTemperatures()))
                .append(", najcieplej: ")
                .append(getMaxTemperature())
                .append(", dni z mrozem: ")
                .append(getFreezingDays());
        return raport.toString();
    }


}
