public class CarRental {
    int id;
    String make;
    boolean available;
    int carsAvailable = 5;

    public CarRental (int id, String make, boolean available) {
        this.id = id;
        this.make = make;
        this.available = available;
    }
    public String getDetails() {
        String carDetails = "make: " + make + " id: " + id + " available " + available ;
        return carDetails;
    }
    public String bookCar() {
        if (available) {
            carsAvailable -=1;
            available = false;
            return "car booked";
        }
        else if (carsAvailable>0)  {
            return "choose a different car! ";
        }
        else {
            return "Sorry, all cars are rented out!";
        }
    }

}
