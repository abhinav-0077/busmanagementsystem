import java.util.Scanner;

class Bus {
    int busNo;
    String driverName;
    String origin;
    String destination;
    int totalSeats = 40;
    int bookedSeats = 0;

    String[] passengerNames = new String[40]; // Store passenger names

    Bus(int busNo, String driverName, String origin, String destination) {
        this.busNo = busNo;
        this.driverName = driverName;
        this.origin = origin;
        this.destination = destination;
    }

    boolean bookSeat(String passengerName) {
        if (bookedSeats < totalSeats) {
            passengerNames[bookedSeats] = passengerName;
            bookedSeats++;
            return true;
        }
        return false;
    }

    void displayInfo() {
        System.out.println("Bus No: " + busNo +
                ", Driver: " + driverName +
                ", From: " + origin +
                ", To: " + destination +
                ", Available Seats: " + (totalSeats - bookedSeats));
    }

    void viewBookings() {
        System.out.println("\nBookings for Bus No: " + busNo);
        if (bookedSeats == 0) {
            System.out.println("No bookings yet.");
        } else {
            for (int i = 0; i < bookedSeats; i++) {
                System.out.println((i + 1) + ". " + passengerNames[i]);
            }
        }
    }
}

public class BusManagementSystem {
    static Bus[] buses = new Bus[20];
    static int busCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- BUS MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Bus Details");
            System.out.println("2. View Available Buses");
            System.out.println("3. Book a Seat");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addBus(sc);
                    break;
                case 2:
                    viewBuses();
                    break;
                case 3:
                    bookSeat(sc);
                    break;
                case 4:
                    viewAllBookings();
                    break;
                case 5:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addBus(Scanner sc) {
        if (busCount >= buses.length) {
            System.out.println("Cannot add more buses.");
            return;
        }

        System.out.print("Enter Bus Number: ");
        int busNo = sc.nextInt();
        sc.nextLine(); // clear buffer
        System.out.print("Enter Driver Name: ");
        String driverName = sc.nextLine();
        System.out.print("Enter Origin: ");
        String origin = sc.nextLine();
        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        buses[busCount++] = new Bus(busNo, driverName, origin, destination);
        System.out.println("Bus added successfully!");
    }

    static void viewBuses() {
        if (busCount == 0) {
            System.out.println("No buses available.");
            return;
        }

        System.out.println("\n--- Available Buses ---");
        for (int i = 0; i < busCount; i++) {
            buses[i].displayInfo();
        }
    }

    static void bookSeat(Scanner sc) {
        System.out.print("Enter Bus Number to book: ");
        int busNo = sc.nextInt();
        sc.nextLine(); // clear buffer

        boolean found = false;
        for (int i = 0; i < busCount; i++) {
            if (buses[i].busNo == busNo) {
                found = true;
                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine();
                if (buses[i].bookSeat(name)) {
                    System.out.println("Seat booked for " + name);
                } else {
                    System.out.println("No seats available.");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Bus not found.");
        }
    }

    static void viewAllBookings() {
        if (busCount == 0) {
            System.out.println("No buses available.");
            return;
        }

        for (int i = 0; i < busCount; i++) {
            buses[i].viewBookings();
        }
    }
}