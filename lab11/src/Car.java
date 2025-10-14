public class Car {
    String model;
    int speed;
    public Car(String model, int speed){
        this.model = model;
        this.speed = speed;
    }
    public Car() {
        this.model = "mini";
        this.speed = 0;
    }
    public void accelerate(int secconds){
        speed += 5 * secconds;
    }
    public String getModel(){
        return model;
    }
    public int getSpeed(){
        return speed;
    }
    public void getToSixty(){
        speed = 60;
    }
    public void setModel(String newModel){
        model = newModel;
    }
    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }
}
