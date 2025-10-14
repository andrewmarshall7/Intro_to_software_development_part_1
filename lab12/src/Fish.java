public class Fish extends Animal implements Swimable{
    String fishName;

    public Fish(String fishName) { super(fishName); }
    public void swim() {System.out.println("Swimming!");}
    public void idiotFish(){
        System.out.println("i am a stupid fish!");
    }
}
