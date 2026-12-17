
import java.util.Scanner;

public class SportsTournament {

    static String[] teams = new String[20];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SPORTS TOURNAMENT MANAGEMENT =====");
            System.out.println("1. Register Team");
            System.out.println("2. View Teams");
            System.out.println("3. Record Match Scores");
            System.out.println("4. View Match Result");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count < teams.length) {
                        System.out.print("Enter Team Name: ");
                        teams[count] = sc.nextLine();
                        count++;
                        System.out.println("Team Registered Successfully!");
                    } else {
                        System.out.println("Team Registration Full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Teams Registered!");
                    } else {
                        System.out.println("\nRegistered Teams:");
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + teams[i]);
                        }
                    }
                    break;

                case 3:
                    if (count >= 2) {
                        System.out.println("Select First Team:");
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + teams[i]);
                        }

                        System.out.print("Enter First Team Number: ");
                        int t1 = sc.nextInt();

                        System.out.print("Enter Second Team Number: ");
                        int t2 = sc.nextInt();

                        if (t1 >= 1 && t1 <= count &&
                            t2 >= 1 && t2 <= count && t1 != t2) {

                            System.out.print("Enter Score for " + teams[t1 - 1] + ": ");
                            int score1 = sc.nextInt();

                            System.out.print("Enter Score for " + teams[t2 - 1] + ": ");
                            int score2 = sc.nextInt();

                            System.out.println("Match Scores Recorded!");
                            System.out.println(teams[t1 - 1] + ": " + score1);
                            System.out.println(teams[t2 - 1] + ": " + score2);

                            if (score1 > score2) {
                                System.out.println("Winner: " + teams[t1 - 1]);
                            } else if (score2 > score1) {
                                System.out.println("Winner: " + teams[t2 - 1]);
                            } else {
                                System.out.println("Match Draw!");
                            }

                        } else {
                            System.out.println("Invalid Team Selection!");
                        }
                    } else {
                        System.out.println("Register at least two teams!");
                    }
                    break;

                case 4:
                    System.out.println("Record a match using Option 3 to view its result.");
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
