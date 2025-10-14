public class Duck extends Bird implements Swimable, Flyable{
    String duckName = "Duck";
    public Duck(String duckName){
        super(duckName);
    }
    public void swim() {System.out.println("swimming!");}
    public void fly() {System.out.println("Flying!");}
    @Override
    public void makeNest() {
        System.out.println("I have made a nest - duck.");
    }
}
