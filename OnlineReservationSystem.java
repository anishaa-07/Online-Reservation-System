import java.util.*;

class User {
    String userId;
    String password;

    User(String userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    boolean authenticate(String inputId, String inputPass) {
        return userId.equals(inputId) && password.equals(inputPass);
    }
}

class Reservation {
    static int pnrCounter = 1000;
    int pnr;
    String name, trainNo, trainName, classType, date, from, to;

    Reservation(String name, String trainNo, String trainName, String classType, String date, String from, String to) {
        this.pnr = pnrCounter++;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    void display() {
        System.out.println("PNR: " + pnr);
        System.out.println("Name: " + name);
        System.out.println("Train No: " + trainNo);
        System.out.println("Train Name: " + trainName);
        System.out.println("Class: " + classType);
        System.out.println("Date: " + date);
        System.out.println("From: " + from + " To: " + to);
    }
}

public class OnlineReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Reservation> reservations = new ArrayList<>();
    static User user = new User("admin", "1234");

    public static void main(String[] args) {
        System.out.println("Welcome to Online Reservation System");
        if (!login()) return;

        while (true) {
            System.out.println("\n1. Make Reservation\n2. Cancel Reservation\n3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> makeReservation();
                case 2 -> cancelReservation();
                case 3 -> {
                    System.out.println("Thank you for using the system!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static boolean login() {
        System.out.print("Enter Login ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.authenticate(id, pass)) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Invalid credentials.");
            return false;
        }
    }

    static void makeReservation() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Train No: ");
        String trainNo = sc.nextLine();
        String trainName = getTrainName(trainNo);
        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();
        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();

        Reservation r = new Reservation(name, trainNo, trainName, classType, date, from, to);
        reservations.add(r);
        System.out.println("Reservation successful! Your PNR is: " + r.pnr);
    }

    static void cancelReservation() {
        System.out.print("Enter PNR to cancel: ");
        int pnr = sc.nextInt();
        sc.nextLine(); // consume newline

        for (Reservation r : reservations) {
            if (r.pnr == pnr) {
                System.out.println("Reservation Found:");
                r.display();
                System.out.print("Confirm cancellation (yes/no): ");
                String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("yes")) {
                    reservations.remove(r);
                    System.out.println("Reservation cancelled.");
                } else {
                    System.out.println("Cancellation aborted.");
                }
                return;
            }
        }
        System.out.println("PNR not found.");
    }

    static String getTrainName(String trainNo) {
        // Dummy train name logic
        return switch (trainNo) {
            case "12345" -> "Rajdhani Express";
            case "54321" -> "Shatabdi Express";
            default -> "Generic Express";
        };
    }
}