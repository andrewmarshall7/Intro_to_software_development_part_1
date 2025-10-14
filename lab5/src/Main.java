public class Main {
    public static void main(String[] args){
        Vehicle[] vehicles = {
                new Vehicle(0, 1),
                new Vehicle(0, 2),
                new Vehicle(0,3),
        };
        boolean racing = true;
        while (racing == true) {
            for (Vehicle vehicle : vehicles) {
                int randomAcceleration = (int)(Math.random()*100);
                vehicle.accelerate(randomAcceleration);
                vehicle.getDistanceTravelled();
            }
            for (Vehicle vehicle: vehicles) {
                if (vehicle.giveDistanceTravelled() > 1000){
                    System.out.println(vehicle.getDetails());
                    racing = false;
                    break;
                }
            }
        }
    }
}