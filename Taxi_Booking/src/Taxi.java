import java.util.ArrayList;

public class Taxi {
    ArrayList<Bookings>bookingList=new ArrayList<>();
    int available_time=0;
    char curr_loc='A';
    String taxiId;
    int total_earnings=0;
    Taxi (String taxiId){
        this.taxiId=taxiId;
    }
    void addBooking(Bookings b){
        bookingList.add(b);
        this.total_earnings+=b.amount;
        curr_loc=b.To;
        available_time=b.DropTime;
    }
    void printDetails(){
        System.out.print("Taxi-ID :"+taxiId);
        System.out.print("  Total Earnings :"+total_earnings);
        System.out.println("  current location :"+curr_loc);
        for(Bookings b:bookingList){
            System.out.print(b.BookingID+"  ");
            System.out.print(b.CustomerID+"  ");
            System.out.print(b.From+"  ");
            System.out.print(b.To+"  ");
            System.out.print(b.pickUpTime+"  ");
            System.out.print(b.DropTime+"  ");
            System.out.println(b.amount+"  ");
        }
    }
}