public class RacingCar extends Car {
    String driver;
    int turboFactor;
    public RacingCar(String model, int speed, String driver, int turboFactor){
        this.model = model;
        this.speed = speed;
        this.driver = driver;
        this.turboFactor = turboFactor;
    }
    // accelerate from car with *turboFactor
    public void accelerate(int secconds){
        super.accelerate(secconds);
        speed *= turboFactor;
    }
    public String getDriver(){
        return driver;
    }
    public int getTurboFactor() {
        return turboFactor;
    }
    private void setDriver(String newDriver) {
        driver = newDriver;
    }
    private void setTurboFactor(int newTurboFactor) {
        turboFactor = newTurboFactor;
    }
}
