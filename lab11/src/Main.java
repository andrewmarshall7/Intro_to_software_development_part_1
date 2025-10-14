import java.util.ArrayList;

public class Main {
    // create some cars
    // set speed to 60
    public static void main(String[] args){
        System.out.println("hello");
        RacingCar rc1 = new RacingCar("mini", 0, "Andrew", 2);
        Car c1 = new Car("fiat", 0);
        Car c2 = new Car("ford", 0);

        ArrayList<Car> cars = new ArrayList<>();
        cars.add(rc1);
        cars.add(c1);
        cars.add(c2);

        for (Car c : cars) {
            c.getToSixty();
            c.accelerate(2);
            if (c instanceof RacingCar) {
                System.out.println("model: " + c.getModel() + " speed: " + c.getSpeed() + " driver: " + ((RacingCar) c).getDriver() + " turbo factor: " + ((RacingCar) c).getTurboFactor());
            }
            else {
                System.out.println("model: " + c.getModel() + " speed: " + c.getSpeed());
            }
        }
    }
}