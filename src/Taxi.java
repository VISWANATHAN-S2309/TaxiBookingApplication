import java.util.*;
class Taxi{
    int id;
    char currentpoint='A';
    int totalearnings=0;
    List<Booking>bookings=new ArrayList<>();
    public Taxi(int id){
        this.id=id;
    }
    public boolean isavailable(int requesttime){
        if(bookings.isEmpty()){
            return true;
        }
        Booking lastBooking=bookings.get(bookings.size()-1);
        return lastBooking.droptime<=requesttime;

    }
    public int calculateearnings(char from,char to){
        int distance=Math.abs(to-from)*15;
        return 100+Math.max(0,(distance-5)*10);
    }
    public void addbooking(Booking booking){
        bookings.add(booking);
        totalearnings+=booking.amount;
        currentpoint=booking.to;
    }
}