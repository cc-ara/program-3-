
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MarathonProgram {

    public static void main(String[] args) {

        String[] runners = new String[5];
        double[][] miles = new double[5][7];

        try {
            readData("marathonData.txt", runners, miles);

            double[][] results = calculateMiles(miles);

            displayResults(runners, miles, results);

        } catch (FileNotFoundException e) {
            System.out.println("Input file not found.");
        }
    }

    // Reads runner names and daily miles from the file
    public static void readData(String fileName, String[] runners,
                                double[][] miles) throws FileNotFoundException {

        Scanner input = new Scanner(new File(fileName));

        for (int i = 0; i < runners.length; i++) {

            runners[i] = input.next();

            for (int j = 0; j < miles[i].length; j++) {
                miles[i][j] = input.nextDouble();
            }
        }

        input.close();
    }

    // Calculates weekly total and daily average for each runner
    public static double[][] calculateMiles(double[][] miles) {

        double[][] results = new double[2][5];

        for (int i = 0; i < miles.length; i++) {

            double total = 0;

            for (int j = 0; j < miles[i].length; j++) {
                total += miles[i][j];
            }

            results[0][i] = total;
            results[1][i] = total / 7;
        }

        return results;
    }

    // Displays each runner's mileage information
    public static void displayResults(String[] runners,
                                      double[][] miles,
                                      double[][] results) {

        for (int i = 0; i < runners.length; i++) {

            System.out.println("\nRunner: " + runners[i]);

            for (int j = 0; j < miles[i].length; j++) {
                System.out.printf("Day %d: %.2f miles%n",
                        j + 1, miles[i][j]);
            }

            System.out.printf("Total Weekly Miles: %.2f%n",
                    results[0][i]);

            System.out.printf("Average Daily Miles: %.2f%n",
                    results[1][i]);
        }
    }
}
