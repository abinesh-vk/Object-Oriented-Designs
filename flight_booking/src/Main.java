import java.util.*;
import java.util.HashMap;
class Flight {
    String flight_id;
    int available_seats=50;
    int ticket_price=5000;
    int total_amt=0;
    HashMap<String,Booking>Booking_List=new HashMap<>();
    Flight(String flight_id){
        this.flight_id=flight_id;
    }

    void addBookings(String b_id,Booking b){
        this.Booking_List.put(b_id,b);
        this.available_seats-=b.no_of_seats;
        total_amt+=b.booking_cost;
        ticket_price+=200;
    }
    void flight_details(){
        System.out.println("Flight_ID: "+flight_id);
        System.out.println("Available seats: "+available_seats);
        for(String b_id:Booking_List.keySet()){
            Booking_List.get(b_id).booking_details();
        }
    }
    void cancel_Booking(String Booking_ID){
            Booking b=Booking_List.get(Booking_ID);
            if(b!=null){
                total_amt-=b.booking_cost;
                Booking_List.remove(Booking_ID);
                available_seats +=b.no_of_seats;
                ticket_price-=200;
            }
    }
}
class Booking{
    int no_of_seats;
    String Booking_id;
    int ticket_price;
    int booking_cost;
    ArrayList<Passenger>Passenger_list;
    Booking(String Booking_id){
        this.Booking_id=Booking_id;
        Passenger_list=new ArrayList<>();
    }
    void add_passengers(Passenger p){
        Passenger_list.add(p);
    }
    void booking_details(){
        System.out.println("Booking_Id :"+Booking_id);
        System.out.println("Booking cost : "+booking_cost);
        for(Passenger p:Passenger_list)
            p.details();
    }
}
class Passenger{
     String name;
     int age;
     Passenger(String name,int age){
         this.name=name;
         this.age=age;
     }
    void details(){
         System.out.println("Passenger Name : "+name);
         System.out.println("Age : "+age);
     }
}
public class Main {
    public static void main(String[] args) {
        HashMap<String,Flight> Flight_list=new HashMap<>();
        Flight_list.put("F1",new Flight("F1"));
        Flight_list.put("F2",new Flight("F2"));
        Scanner sc=new Scanner(System.in);
        while(true) {
            System.out.println("Press 1 for booking");
            System.out.println("Press 2 to cancel booking");
            System.out.println("Press 3 to view Details");
            System.out.println("Press 4 to exit");
            System.out.print("Enter your Choice: ");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    //System.out.println();
                    System.out.print("Enter Flight Id:");
                    Flight f=Flight_list.get(sc.next());
                    if(f==null){
                        System.out.println("No Such Flights exists!!!");
                        break;
                    }
                    //System.out.println();
                    System.out.print("Enter booking Id:");
                    String b_id=sc.next();
                    System.out.print("Enter no of seats :");
                    int seats=sc.nextInt();
                    if(f.available_seats<seats){
                        System.out.println("Available seat count: "+f.available_seats);
                        break;
                    }
                    Booking b=new Booking(b_id);
                    for(int i=0;i<seats;i++) {
                        System.out.print("Enter name :");
                        String name=sc.next();
                        System.out.print("Enter age:");
                        int age=sc.nextInt();
                        Passenger p = new Passenger(name,age);
                        b.add_passengers(p);
                    }
                    b.no_of_seats=seats;
                    b.ticket_price=f.ticket_price;
                    b.booking_cost=seats* b.ticket_price;
                    f.addBookings(b.Booking_id,b);
                    break;
                case 2:
                    System.out.print("Enter Flight Id:");
                    Flight c_f=Flight_list.get(sc.next());
                    if(c_f==null){
                        System.out.println("No Such Flights exists!!!");
                        break;
                    }
                    //System.out.println();
                    System.out.print("Enter booking Id:");
                    c_f.cancel_Booking(sc.next());
                    break;
                case 3:
                    System.out.print("Enter Flight Id:");
                    Flight fd=Flight_list.get(sc.next());
                    if(fd==null){
                        System.out.println("No Such Flights exists!!!");
                        break;
                    }
                    fd.flight_details();
                    break;
                case 4:
                    System.out.println("Thank you for using our service!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}