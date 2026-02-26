import java.util.Scanner;

// class name Hotel
class Hotel {

    int roomNumber;
    String customerName;
    int days;
    double pricePerDay;

    // Constructor
    Hotel(int roomNumber, String customerName, int days, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.days = days;
        this.pricePerDay = pricePerDay;
    }

    // this is to calculate bill
    double calculateBill() {
        return days * pricePerDay;
    }

    // it is display details
    void displayDetails() {
        System.out.println("Room Number : " + roomNumber);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Days Stayed : " + days);
        System.out.println("Total Bill : ₹" + calculateBill());
        System.out.println("---------------------------");
    }
}

// this is Main class
class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bookings: ");
        int n = sc.nextInt();

        Hotel[] bookings = new Hotel[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Booking " + (i + 1));

            System.out.print("Enter the Room Number: ");
            int room = sc.nextInt();

            sc.nextLine(); // clear buffer

            System.out.print("Enter the Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter the Number of Days: ");
            int days = sc.nextInt();

            System.out.print("Enter the Price per Day: ");
            double price = sc.nextDouble();

            bookings[i] = new Hotel(room, name, days, price);
        }

        System.out.println("\nHotel Booking Details");
        System.out.println("---------------------------");

        for (int i = 0; i < n; i++) {
            bookings[i].displayDetails();
        }

        sc.close();
    }
}