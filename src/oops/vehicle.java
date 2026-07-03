package oops;

public class vehicle {

    protected int id;
    protected String Model;
    protected String Fueltype;
    protected String seatcount;

    public vehicle(int id, String Model, String Fueltype, String seatcount) {
        this.id = id;
        this.Model = Model;
        this.Fueltype = Fueltype;
        this.seatcount = seatcount;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return Model;
    }

    public String getFueltype() {
        return Fueltype;
    }

    public String getSeatcount() {
        return seatcount;
    }
}