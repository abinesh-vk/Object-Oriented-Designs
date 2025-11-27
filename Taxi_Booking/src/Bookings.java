public class Bookings {
    String BookingID;
    String CustomerID;
    char From;
    char To;
    int pickUpTime;
    int DropTime;
    int amount;
    Bookings(String BookingID,String CustomerID){
        this.BookingID=BookingID;
        this.CustomerID=CustomerID;
    }

    public void set_booking_details(char From,char To,int pickUpTime){
        this.From=From;
        this.To=To;
        this.pickUpTime=pickUpTime;
        int distanceUnits=Math.abs((To-'A')-(From-'A'));
        this.DropTime=(pickUpTime+distanceUnits)%24;
        this.amount=((distanceUnits*15)-5)*10+500;
    }
}
