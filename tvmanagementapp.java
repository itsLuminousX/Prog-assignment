import java.util.Scanner;

public class tvmanagementapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Series seriesManager = new Series();

        while (true) {
            System.out.println("LATEST SERIES – 2016");
            System.out.println("************************************");
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report – 2016.");
            System.out.println("(6) Exit Application.");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter the series id: ");
                    String id = sc.nextLine();
                    System.out.print("Enter the series name: ");
                    String name = sc.nextLine();

                    int age;
                    while (true) {
                        System.out.print("Enter the series age restriction: ");
                        try {
                            age = Integer.parseInt(sc.nextLine());
                            if (seriesManager.validateAge(age)) break;
                            else System.out.println("You have entered an incorrect value!!!");
                        } catch (NumberFormatException e) {
                            System.out.println("You have entered an incorrect value!!!");
                        }
                    }

                    System.out.print("Enter the number of episodes: ");
                    int episodes = Integer.parseInt(sc.nextLine());

                    seriesManager.captureSeries(new SeriesModel(id, name, age, episodes));
                    break;

                case "2":
                    System.out.print("Enter the series id to search: ");
                    SeriesModel found = seriesManager.searchSeries(sc.nextLine());
                    if (found != null) System.out.println(found);
                    else System.out.println("Series not found!");
                    break;

                case "3":
                    System.out.print("Enter the series id to update: ");
                    String updateId = sc.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter new age restriction: ");
                    int newAge = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter new number of episodes: ");
                    int newEpisodes = Integer.parseInt(sc.nextLine());

                    if (seriesManager.updateSeries(updateId, newName, newAge, newEpisodes))
                        System.out.println("Series updated successfully!");
                    else
                        System.out.println("Series not found!");
                    break;

                case "4":
                    System.out.print("Enter the series id to delete: ");
                    if (seriesManager.deleteSeries(sc.nextLine()))
                        System.out.println("Series deleted successfully!");
                    else
                        System.out.println("Series not found!");
                    break;

                case "5":
                    seriesManager.seriesReport();
                    break;

                case "6":
                    System.out.println("Exiting application...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
