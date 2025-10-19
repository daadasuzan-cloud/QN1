package accommodation;

import java.util.Scanner;

public class AccommodationManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Area activeArea = gym;
        char choice;

        System.out.println("Welcome to Speke Apartments Accommodation Management System");

        do {
            System.out.println("\n========= Main Menu =========");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON a light");
            System.out.println("Z – Switch OFF a light");
            System.out.println("R – Report status");
            System.out.println("Q – Quit program");
            System.out.print("Enter your choice: ");
            String input = sc.next();
            choice = Character.toUpperCase(input.charAt(0));

            switch (choice) {
                case 'S':
                    System.out.print("Enter area (G or P): ");
                    char areaChoice = Character.toUpperCase(sc.next().charAt(0));
                    if (areaChoice == 'G') {
                        activeArea = gym;
                        System.out.println("Active area changed to Gym.");
                    } else if (areaChoice == 'P') {
                        activeArea = pool;
                        System.out.println("Active area changed to Swimming.");
                    } else {
                        System.out.println("Invalid area selection. Try again.");
                    }
                    break;

                case 'W':
                    System.out.print("Enter number of occupants to add: ");
                    if (sc.hasNextInt()) {
                        int n = sc.nextInt();
                        if (n > 0) {
                            activeArea.addOccupants(n);
                            System.out.println(n + " occupants added.");
                        } else {
                            System.out.println("Please enter a positive number.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer value.");
                        sc.next();
                    }
                    break;

                case 'X':
                    System.out.print("Enter number of occupants to remove: ");
                    if (sc.hasNextInt()) {
                        int n = sc.nextInt();
                        if (n > 0) {
                            activeArea.removeOccupants(n);
                            System.out.println(n + " occupants removed.");
                        } else {
                            System.out.println("Please enter a positive number.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer value.");
                        sc.next();
                    }
                    break;

                case 'Y':
                    System.out.print("Enter light number (1–3) to switch ON: ");
                    if (sc.hasNextInt()) {
                        int l = sc.nextInt();
                        if (l >= 1 && l <= 3) {
                            activeArea.switchOnLight(l);
                            System.out.println("Light " + l + " switched ON.");
                        } else {
                            System.out.println("Light number must be between 1 and 3.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer between 1 and 3.");
                        sc.next();
                    }
                    break;

                case 'Z':
                    System.out.print("Enter light number (1–3) to switch OFF: ");
                    if (sc.hasNextInt()) {
                        int l = sc.nextInt();
                        if (l >= 1 && l <= 3) {
                            activeArea.switchOffLight(l);
                            System.out.println("Light " + l + " switched OFF.");
                        } else {
                            System.out.println("Light number must be between 1 and 3.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer between 1 and 3.");
                        sc.next();
                    }
                    break;

                case 'R':
                    activeArea.reportStatus();
                    break;

                case 'Q':
                    System.out.println("Program terminated successfully. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid menu option. Try again.");
            }
        } while (choice != 'Q');

        sc.close();
    }
}