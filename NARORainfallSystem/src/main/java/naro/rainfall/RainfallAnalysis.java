package naro.rainfall;

public class RainfallAnalysis {

    private int[] rainfall;

    public RainfallAnalysis(int[] rainfall) {
        this.rainfall = rainfall;
    }

    public int getTotal() {
        int total = 0;
        for (int value : rainfall) {
            total += value;
        }
        return total;
    }

    public double getAverage() {
        return getTotal() / 30.0;
    }

    public int getWetDays() {
        int count = 0;
        for (int value : rainfall) {
            if (value > 30) {
                count++;
            }
        }
        return count;
    }

    public String classifyMonth() {
        int total = getTotal();

        if (total <= 300) {
            return "Dry Month";
        } else if (total < 600) {
            return "Normal Month";
        } else {
            return "Flood-risk Month";
        }
    }
}