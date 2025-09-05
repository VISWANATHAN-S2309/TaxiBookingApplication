import java.util.*;
public class TaxiBookingSystem {
    static List<Taxi>taxis=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    static int customercount=1;
    public static void main(String[] args){
        System.out.print("Enter the number of taxis: ");
        int numtaxis=sc.nextInt();
        initalizetaxis(numtaxis);
        while(true){
            System.out.println("\n1. Book Taxi\n2. Display Taxi Details\n3. Exit");
            System.out.print("Enter your choice");
            int choices=sc.nextInt();
            switch (choices){
                case 1:
                    booktaxi();
                    break;
                case 2:
                    displaytaxidetails();
                    break;
                case 3:
                    System.out.println("Exiting");
                    return;
                default:
                    System.out.println("Invalid choice. Please Try again.....");

            }
        }
    }
    public static void initalizetaxis(int n){
        for(int i=1;i<=n;i++){
            taxis.add(new Taxi(i));
        }
    }
    public static void booktaxi(){
        int customerid=customercount++;
        System.out.print("Enter Pickup point(A-F): ");
        char pickup=sc.next().toUpperCase().charAt(0);
        System.out.print("Enter Drop point(A-F): ");
        char drop=sc.next().toUpperCase().charAt(0);
        System.out.print("Enter Pickup Time (in hours):");
        int pickuptime=sc.nextInt();
        Taxi selecttaxi=null;
        int mindistance=Integer.MAX_VALUE;
        for(Taxi taxi:taxis){
            if(taxi.isavailable(pickuptime)){
                int distance=Math.abs(taxi.currentpoint-pickup);
                if(distance<mindistance || (distance==mindistance &&taxi.totalearnings<selecttaxi.totalearnings)){
                    mindistance=distance;
                    selecttaxi=taxi;
                }
            }
        }
        if(selecttaxi==null){
            System.out.println("Booking rejected. No taxis availabel");
            return;
        }
        int droptime=pickuptime+Math.abs(drop-pickup);
        int amount=selecttaxi.calculateearnings(pickup,drop);
        int bookingid=selecttaxi.bookings.size()+1;
        Booking booking=new Booking(bookingid,customerid,pickuptime,droptime,amount,pickup,drop);
        selecttaxi.addbooking(booking);
        System.out.println("Taxi-"+selecttaxi.id+"is allocated");

    }
    public static void displaytaxidetails(){
        for(Taxi taxi:taxis){
            System.out.println("Taxi-"+taxi.id+" Total Eaarnings: Rs."+taxi.totalearnings);
            System.out.printf("%-10s %-10s %-5s %-5s %-12s %-9s %-6s%n",
                    "BookingId","CustomerId","From","To","PickupTime","DropTime","Amount");
            for(Booking booking: taxi.bookings){
                System.out.printf("%-10d %-10d %-5c %-5c %-12d %-9d %-6d%n",
                        booking.bookingid,booking.customerid,booking.from,booking.to,
                        booking.pickuptime,booking.droptime,booking.amount);
            }
        }
    }
}






