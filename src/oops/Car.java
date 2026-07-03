package oops;

public class Car extends vehicle {

    public Car(int id, String Model, String Fueltype, String seatcount) {
        super(id, Model, Fueltype, seatcount);
    }

    public void show() {
        System.out.println("Car ID: " + getId() + " Model: " + getModel() + " Fuel: " + getFueltype() + " Seats: " + getSeatcount());
    }

}
