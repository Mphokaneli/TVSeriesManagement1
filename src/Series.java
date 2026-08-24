import java.util.ArrayList;
import java.util.Scanner;

public class Series {

    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void CaptureSeries() {

        System.out.println("\nCAPTURE A NEW TV SERIES");
        System.out.println("=======================");

        System.out.print("Enter the series ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;

        while (true) {

            System.out.print("Enter the age restriction (2 - 18): ");
            age = scanner.nextLine();

            if (SeriesAgeRestriction(age)) {
                break;
            }

            System.out.println("Invalid age restriction.");
            System.out.println("Please enter a number between 2 and 18.");
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        SeriesModel newSeries =
                new SeriesModel(id, name, age, episodes);

        seriesList.add(newSeries);

        System.out.println("\nSeries details have been successfully saved.");
    }

    public SeriesModel SearchSeries(String id) {

        for (SeriesModel series : seriesList) {

            if (series.SeriesId.equalsIgnoreCase(id)) {
                return series;
            }
        }

        return null;
    }

    public boolean UpdateSeries(String id) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        System.out.print("Enter the new series name: ");
        series.SeriesName = scanner.nextLine();

        String age;

        while (true) {

            System.out.print("Enter the new age restriction (2 - 18): ");
            age = scanner.nextLine();

            if (SeriesAgeRestriction(age)) {
                break;
            }

            System.out.println("Invalid age restriction.");
        }

        series.SeriesAge = age;

        System.out.print("Enter the new number of episodes: ");
        series.SeriesNumberOfEpisodes = scanner.nextLine();

        return true;
    }

    public boolean DeleteSeries(String id) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        System.out.print(
                "Are you sure you want to delete this series? (Y/N): "
        );

        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("Y")) {

            seriesList.remove(series);

            return true;
        }

        return false;
    }

    public void SeriesReport() {

        System.out.println("\nSERIES REPORT");
        System.out.println("=============");

        if (seriesList.isEmpty()) {

            System.out.println("No series data could be found.");

            return;
        }

        int count = 1;

        for (SeriesModel series : seriesList) {

            System.out.println("\nSeries " + count);
            System.out.println("-----------------------");
            System.out.println("Series ID: "
                    + series.SeriesId);

            System.out.println("Series Name: "
                    + series.SeriesName);

            System.out.println("Age Restriction: "
                    + series.SeriesAge);

            System.out.println("Number of Episodes: "
                    + series.SeriesNumberOfEpisodes);

            count++;
        }
    }

    public boolean SeriesAgeRestriction(String age) {

        try {

            int ageNumber = Integer.parseInt(age);

            return ageNumber >= 2 && ageNumber <= 18;

        } catch (NumberFormatException e) {

            return false;
        }
    }

    public void ExitSeriesApplication() {

        System.out.println(
                "\nThank you for using the TV Series Management Application."
        );

        System.out.println("Goodbye!");
    }

    public void addSeriesForTest(SeriesModel series) {
        seriesList.add(series);
    }

    public boolean updateSeriesDetails(
            String id,
            String name,
            String age,
            String episodes) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        if (!SeriesAgeRestriction(age)) {
            return false;
        }

        series.SeriesName = name;
        series.SeriesAge = age;
        series.SeriesNumberOfEpisodes = episodes;

        return true;
    }

    public boolean deleteSeriesWithoutConfirmation(String id) {

        SeriesModel series = SearchSeries(id);

        if (series == null) {
            return false;
        }

        seriesList.remove(series);

        return true;
    }

}