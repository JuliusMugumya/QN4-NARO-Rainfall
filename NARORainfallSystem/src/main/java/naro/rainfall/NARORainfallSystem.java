package naro.rainfall;

import java.util.Random;

public class NARORainfallSystem {

    public static void main(String[] args) {

        int[] rainfall = new int[30];
        Random rand = new Random();

        System.out.println("=== NARO RAINFALL SYSTEM ===\n");

        // generate data
        for (int i = 0; i < 30; i++) {
            rainfall[i] = rand.nextInt(61);
            System.out.println("Day " + (i + 1) + ": " + rainfall[i] + " mm");
        }

        // pass data to analysis class
        RainfallAnalysis analysis = new RainfallAnalysis(rainfall);

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total Rainfall: " + analysis.getTotal());
        System.out.println("Average Rainfall: " + analysis.getAverage());
        System.out.println("Wet Days: " + analysis.getWetDays());
        System.out.println("Classification: " + analysis.classifyMonth());
    }
}