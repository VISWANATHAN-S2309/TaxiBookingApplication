public class Booking {
    int bookingid,customerid,pickuptime,droptime,amount;
    char from,to;
    public Booking(int bookingid,int customerid,int pickuptime,int droptime,int amount,char from,char to){
        this.bookingid=bookingid;
        this.customerid=customerid;
        this.pickuptime=pickuptime;
        this.droptime=droptime;
        this.amount=amount;
        this.from=from;
        this.to=to;

    }
}
