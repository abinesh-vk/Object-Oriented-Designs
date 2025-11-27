import java.util.*;
public class Main {
    public static void main(String[] args) {
        HashMap<String,Taxi>Taxi_list=new HashMap<>();

        for(int i=1;i<5;i++){
            Taxi_list.put("taxi"+i,new Taxi("taxi"+i));
        }
        Booking_function(Taxi_list);
    }

    static void Booking_function(HashMap<String,Taxi>Taxi_list){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("Enter 1 for booking");
            System.out.println("Enter 2 for taxi details");
            System.out.println("Enter 3 to exit");
            System.out.println("Enter your Choices:");
            int ch=sc.nextInt();
        switch(ch){
            case 1:
                System.out.print("Enter Booking ID:");
                String booking_id=sc.next();
                System.out.print("Enter customer ID:");
                String customer_id=sc.next();
                System.out.print("Enter pickup point:");
                char pickup=sc.next().charAt(0);
                System.out.print("Enter drop point:");
                char drop=sc.next().charAt(0);
                if(pickup==drop){
                    System.out.println("Pick and Drop cant be same.");
                    break;
                }
                if (pickup < 'A' || pickup > 'F' || drop < 'A' || drop > 'F') {
                    System.out.println("Pick and Drop must be within A-F");
                    break;
                }
                System.out.print("Enter pickup time:");
                int pickUpTime=sc.nextInt();
                if(pickUpTime < 0 || pickUpTime > 23){
                    System.out.println("Pickup time must be between 0 and 23");
                    break;
                }
                Taxi available=Nearest_taxi(pickup,pickUpTime,Taxi_list);
                if(available==null){
                    System.out.println("No available taxi.");
                    break;
                }
                System.out.println("Taxi alloted :"+available.taxiId);
                Bookings newBooking=new Bookings(booking_id,customer_id);
                newBooking.set_booking_details(pickup,drop,pickUpTime);
                available.addBooking(newBooking);
                break;
            case 2:
                System.out.print("Enter Taxi ID:");
                String taxiUnderCheck_ID_id=sc.next();
                Taxi taxiUndercheck=Taxi_list.get(taxiUnderCheck_ID_id);
                if(taxiUndercheck==null){
                    System.out.println("Invalid Taxi ID");
                    break;
                }
                taxiUndercheck.printDetails();
                break;
            case 3:
                sc.close();
                return;
            default:
                System.out.println("Invalid choice");
        }
        }
    }
        static Taxi Nearest_taxi(char pickup,int pickUpTime,HashMap<String,Taxi>Taxi_list){
            Taxi closest=null;
            int min=Integer.MAX_VALUE;
            for(Taxi t:Taxi_list.values()){
                if(t.available_time<=pickUpTime){
                    int d=Math.abs((pickup-'A')-(t.curr_loc-'A'));
                    if(d<min){
                        min=d;
                        closest=t;
                    }
                    else if(d==min){
                        if(t.total_earnings<closest.total_earnings)closest=t;
                    }
                }
                }
            return closest;
            }
    }
