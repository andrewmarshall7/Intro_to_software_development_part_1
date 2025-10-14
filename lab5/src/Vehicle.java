public class Vehicle {
    private int speed;
    private int lane;
    private double distanceTravelled;
    private RegistrationPlate registrationPlate;
    public Vehicle(int speed, int lane) {
        this.speed = speed;
        this.lane = lane;
        this.distanceTravelled = distanceTravelled;
        this.registrationPlate = RegistrationPlateFactory.getNextRegistrationPlate();
    }

    public void getDistanceTravelled() {
        double doubleSpeed = (double) speed;
        distanceTravelled += doubleSpeed / (Math.pow(60, 2));
    }
    public double giveDistanceTravelled() {
        return distanceTravelled;
    }
    public void accelerate(int acceleration) {
        if ((200 - (speed+acceleration)) > 0) {
            speed += acceleration;
        }
        else {
            speed = 200;
        }
    }
    public void breaking(int breaking) {
        if ((speed - breaking) > 0) {
            speed -= breaking;
        }
        else {
            speed = 0;
        }
    }
    public String getDetails() {
        String carDetails = "speed: " + speed + "\nDistance Travelled: " + distanceTravelled + "\nPlate: " + registrationPlate.getName() + "\nDistance: "+ distanceTravelled;
        return carDetails;
    }

}
