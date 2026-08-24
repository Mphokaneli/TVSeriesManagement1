import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Series series = new Series();

        boolean running = true;

        while (running) {

            System.out.println("\n==================================");
            System.out.println("TV SERIES MANAGEMENT APPLICATION");
            System.out.println("==================================");

            System.out.println("1. Capture a new TV Series");
            System.out.println("2. Search for a TV Series");
            System.out.println("3. Update a TV Series");
            System.out.println("4. Delete a TV Series");
            System.out.println("5. View Series Report");
            System.out.println("6. Exit");

            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    series.CaptureSeries();

                    break;

                case "2":

                    System.out.print(
                            "Enter the series ID to search: "
                    );

                    String searchId = scanner.nextLine();

                    SeriesModel found =
                            series.SearchSeries(searchId);

                    if (found != null) {

                        System.out.println("\nSERIES FOUND");

                        System.out.println(
                                "Series ID: "
                                        + found.SeriesId
                        );

                        System.out.println(
                                "Series Name: "
                                        + found.SeriesName
                        );

                        System.out.println(
                                "Age Restriction: "
                                        + found.SeriesAge
                        );

                        System.out.println(
                                "Number of Episodes: "
                                        + found.SeriesNumberOfEpisodes
                        );

                    } else {

                        System.out.println(
                                "\nNo series data could be found."
                        );
                    }

                    break;

                case "3":

                    System.out.print(
                            "Enter the series ID to update: "
                    );

                    String updateId = scanner.nextLine();

                    if (series.UpdateSeries(updateId)) {

                        System.out.println(
                                "\nSeries updated successfully!"
                        );

                    } else {

                        System.out.println(
                                "\nSeries not found."
                        );
                    }

                    break;

                case "4":

                    System.out.print(
                            "Enter the series ID to delete: "
                    );

                    String deleteId = scanner.nextLine();

                    if (series.DeleteSeries(deleteId)) {

                        System.out.println(
                                "\nSeries deleted successfully!"
                        );

                    } else {

                        System.out.println(
                                "\nSeries was not deleted."
                        );
                    }

                    break;

                case "5":

                    series.SeriesReport();

                    break;

                case "6":

                    series.ExitSeriesApplication();

                    running = false;

                    break;

                default:

                    System.out.println(
                            "\nInvalid option. Please try again."
                    );
            }
        }

        scanner.close();
    }
}