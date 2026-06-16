import java.util.*;

// ===== Bus CLASS (Encapsulation + OOP) =====
class Bus {
    private String busID;
    private String route;
    private int totalSeats;
    private boolean[] seats; // true = booked
    private double fare;

    public Bus(String busID, String route, int totalSeats, double fare) {
        this.busID = busID;
        this.route = route;
        this.totalSeats = totalSeats;
        this.fare = fare;
        seats = new boolean[totalSeats];
    }

    public String getBusID() {
        return busID;
    }

    public String getRoute() {
        return route;
    }

    public double getFare() {
        return fare;
    }

    public void showSeats() {
        System.out.println("Seat Map (X = Booked)");
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i]) {
                System.out.print("[X] ");
            } else {
                System.out.print("[" + (i + 1) + "] ");
            }
            if ((i + 1) % 4 == 0) {
                System.out.println();
            }
        }
        System.out.println(); // Extra line for better formatting
    }

    public boolean bookSeat(int s) {
        if (s < 1 || s > totalSeats || seats[s - 1]) {
            return false;
        }
        seats[s - 1] = true;
        return true;
    }

    public boolean cancelSeat(int s) {
        if (s < 1 || s > totalSeats || !seats[s - 1]) {
            return false;
        }
        seats[s - 1] = false;
        return true;
    }
}

// ===== Ticket CLASS =====
class Ticket {
    String ticketID;
    String busID;
    String passenger;
    int seat;
    double fare;

    public Ticket(String ticketID, String busID, String passenger, int seat, double fare) {
        this.ticketID = ticketID;
        this.busID = busID;
        this.passenger = passenger;
        this.seat = seat;
        this.fare = fare;
    }

    public String toString() {
        return "Ticket ID: " + ticketID + ", Bus: " + busID + ", Passenger: " + passenger + ", Seat: " + seat + ", Fare: " + fare;
    }
}

// ===== Main Class =====
public class bus_reservation {
    static ArrayList<Bus> busList = new ArrayList<>();
    static ArrayList<Ticket> ticketList = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Add some sample buses for testing
        busList.add(new Bus("B001", "Delhi to Lucknow", 20, 500.0));
        busList.add(new Bus("B002", "Mumbai to Pune", 15, 300.0));

        while (true) {
            System.out.println("\n===== BUS RESERVATION SYSTEM =====");
            System.out.println("1. Book a Ticket");
            System.out.println("2. Cancel a Ticket");
            System.out.println("3. Add a Bus");
            System.out.println("4. Show All Tickets");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            input.nextLine(); // Consume newline

            if (choice == 1) {
                bookTicket();
            } else if (choice == 2) {
                cancelTicket();
            } else if (choice == 3) {
                addBus();
            } else if (choice == 4) {
                showTickets();
            } else if (choice == 5) {
                System.out.println("Thank you for using the system!");
                break;
            } else {
                System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    static void bookTicket() {
        System.out.println("\nAvailable Buses:");
        for (int i = 0; i < busList.size(); i++) {
            System.out.println((i + 1) + ". " + busList.get(i).getBusID() + " - " + busList.get(i).getRoute());
        }

        System.out.print("Select a bus (number): ");
        int busIndex = input.nextInt() - 1;
        input.nextLine(); // Consume newline

        if (busIndex < 0 || busIndex >= busList.size()) {
            System.out.println("Invalid bus selection!");
            return;
        }

        Bus selectedBus = busList.get(busIndex);
        selectedBus.showSeats();

        System.out.print("Enter seat number: ");
        int seatNumber = input.nextInt();
        input.nextLine(); // Consume newline

        System.out.print("Enter passenger name: ");
        String passengerName = input.nextLine();

        if (selectedBus.bookSeat(seatNumber)) {
            String ticketID = "TKT" + (ticketList.size() + 1);
            Ticket newTicket = new Ticket(ticketID, selectedBus.getBusID(), passengerName, seatNumber, selectedBus.getFare());
            ticketList.add(newTicket);
            System.out.println("Booking successful! Ticket ID: " + ticketID);
        } else {
            System.out.println("Seat not available!");
        }
    }

    static void cancelTicket() {
        System.out.print("Enter Ticket ID: ");
        String ticketID = input.next();

        for (int i = 0; i < ticketList.size(); i++) {
            if (ticketList.get(i).ticketID.equalsIgnoreCase(ticketID)) {
                Ticket ticket = ticketList.get(i);
                for (Bus bus : busList) {
                    if (bus.getBusID().equals(ticket.busID)) {
                        if (bus.cancelSeat(ticket.seat)) {
                            ticketList.remove(i);
                            System.out.println("Ticket cancelled successfully!");
                            return;
                        }
                    }
                }
            }
        }
        System.out.println("Ticket not found!");
    }

    static void addBus() {
        System.out.print("Enter Bus ID: ");
        String busID = input.nextLine();
        System.out.print("Enter Route (Example: Delhi to Lucknow): ");
        String route = input.nextLine();
        System.out.print("Enter number of seats: ");
        int seatCount = input.nextInt();
        System.out.print("Enter fare: ");
        double fare = input.nextDouble();
        input.nextLine(); // Consume newline

        busList.add(new Bus(busID, route, seatCount, fare));
        System.out.println("Bus added successfully!");
    }

    static void showTickets() {
        System.out.println("\n===== ALL TICKETS =====");
        if (ticketList.isEmpty()) {
            System.out.println("No tickets booked yet.");
        } else {
            for (Ticket ticket : ticketList) {
                System.out.println(ticket);
            }
        }
    }
}
