public class Penguin extends Bird implements Swimable{
    String penguinName;
    public Penguin(String penguinName){ super(penguinName);}
    public void swim() {System.out.println("Swimming!");}
    @Override
    public void makeNest() {
        System.out.println("penguin made a nest");
    }
}
