public abstract class Animal  implements Movable{
    AnimalType animalType;
    String name;

    public String getName() {
        return name;
    }
    public void move() {System.out.println("moving!");}

    Animal(String name) {
        this.name = name;
    }
}
