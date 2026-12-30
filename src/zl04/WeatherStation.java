package zl04;

public class WeatherStation {
    private String name;
    private Double[] temperatures = new Double[MAXREADINGS];
    private int readerCounter;
    private static final int MAXREADINGS = 7;

    public WeatherStation(String name) {
        this.name = name;
    }

    public boolean addReading(double temp) {
        Double valueToInsert = temp;
        if (temp < -50 || temp > 50) {
            System.out.println("Temp " + temp + " out of range");
            return false;
        }
            for (int i = MAXREADINGS-1; i >= 0; i--) {
                Double previous = temperatures[i];
                temperatures[i] = valueToInsert;
                if (previous==null){
                    break;
                }
                valueToInsert=previous;
            }
            if (readerCounter<MAXREADINGS){
                readerCounter++;
            }
            return true;
        }

    public double getAverageOfTemperatures() {
        if (readerCounter == 0) {
            return 0.0;
        }
        Double sumOfTemps = 0.0;
        for (int i = MAXREADINGS-readerCounter; i < MAXREADINGS; i++) {
            sumOfTemps += temperatures[i];
        }
        return sumOfTemps / readerCounter;
    }

    public double getMaxTemperature() {
        if (readerCounter == 0) {
            return 0.0;
        }
        Double maxTempRead = temperatures[MAXREADINGS-readerCounter];
        for (int i = MAXREADINGS-readerCounter; i < MAXREADINGS; i++) {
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
        for (int i = MAXREADINGS-readerCounter; i < MAXREADINGS; i++) {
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
        for (int i = MAXREADINGS-readerCounter; i < MAXREADINGS; i++) {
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
