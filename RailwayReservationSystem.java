
import java.util.*;

class Train {
    int trainNo;
    String trainName;
    int seats;

    Train(int trainNo, String trainName, int seats) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.seats = seats;
    }

    void display() {
        System.out.println(trainNo + "  " + trainName
                + "  Available Seats: " + seats);
    }
}

class Ticket {
    int pnr;
    String passengerName;
    Train train;

    Ticket(int pnr, String name, Train train) {
        this.pnr = pnr;
        passengerName = name;
        this.train = train;
    }

    void displayTicket() {
        System.out.println("\nPNR: " + pnr);
        System.out.println("Passenger: " + passengerName);
        System.out.println("Train: " + train.trainName);
        System.out.println("Train Number: " + train.trainNo);
    }
}

public class RailwayReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Train t1 = new Train(101, "Chennai Express", 5);
        Train t2 = new Train(102, "Coimbatore Express", 5);

        ArrayList<Ticket> tickets = new ArrayList<>();

        int pnr = 1001;
        int choice;

        do {
            System.out.println("\n--- RAILWAY RESERVATION ---");
            System.out.println("1. Display Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Ticket");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    t1.display();
                    t2.display();
                    break;

                case 2:
                    System.out.println("Select Train:");
                    System.out.println("101. Chennai Express");
                    System.out.println("102. Coimbatore Express");

                    int no = sc.nextInt();

                    Train selected = null;

                    if (no == 101)
                        selected = t1;
                    else if (no == 102)
                        selected = t2;

                    if (selected == null) {
                        System.out.println("Invalid Train!");
                        break;
                    }

                    if (selected.seats > 0) {
                        sc.nextLine();

                        System.out.print("Enter Passenger Name: ");
                        String name = sc.nextLine();

                        Ticket ticket = new Ticket(pnr++, name, selected);

                        tickets.add(ticket);
                        selected.seats--;

                        System.out.println("Ticket Booked!");
                        ticket.displayTicket();
                    } else {
                        System.out.println("No Seats Available!");
                    }
                    break;

                case 3:
                    System.out.print("Enter PNR: ");
                    int search = sc.nextInt();

                    boolean found = false;

                    for (Ticket ticket : tickets) {
                        if (ticket.pnr == search) {
                            ticket.displayTicket();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Ticket Not Found!");
                    break;

                case 4:
                    System.out.print("Enter PNR: ");
                    int cancel = sc.nextInt();

                    boolean cancelled = false;

                    Iterator<Ticket> it = tickets.iterator();

                    while (it.hasNext()) {
                        Ticket ticket = it.next();

                        if (ticket.pnr == cancel) {
                            ticket.train.seats++;
                            it.remove();
                            cancelled = true;
                            System.out.println("Ticket Cancelled!");
                            break;
                        }
                    }

                    if (!cancelled)
                        System.out.println("Ticket Not Found!");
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
