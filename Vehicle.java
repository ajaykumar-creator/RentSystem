package VechileRentalSystem;

public abstract class Vehicle extends BaseFunctionality implements VehicleInterface {

    public void book(int days){
        System.out.println("Booking Successful");
        System.out.println("rent days");
        System.out.println(days);
        System.out.println("the rent is");
        int store=this.getRent()*days;
        System.out.println(store);
    }
    public void cancel(){
        System.out.println("your booking is cancelled");
    }



}