package VechileRentalSystem;

public class Main{
    public static void main(String[] args) {
        CustomerInterface customer = new Customer();

        //car user
        customer.setVehicleType("Car");
        customer.setRentDays(5);

        CarInterface car=new Car();
        car.setRent(1000);
        car.setVehicleNo(1234);
        customer.setVehicleNo(car.getVehicleNo());
        car.book(customer.getRentDays());
        car.driverIncluded();

        //bike user

        customer.setVehicleType("Bike");
        customer.setRentDays(5);


        BikeInterface bike=new Bike();
        bike.setRent(2000);
        bike.setVehicleNo(1234);
        customer.setVehicleNo(bike.getVehicleNo());
        bike.book(customer.getRentDays());
        bike.helmetIncluded();
    }



}