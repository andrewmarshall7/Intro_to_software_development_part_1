import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        Duck duck = new Duck("craig");
        Fish fish = new Fish("gary");
        Penguin bird = new Penguin("cooper");
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(duck);
        animals.add(bird);
        animals.add(fish);
        for (Animal animal : animals){
            System.out.println(animal.getName());
            if (animal instanceof Bird){
                ((Bird) animal).makeNest();
            }
            else if (animal instanceof Fish){
                ((Fish) animal).idiotFish();
            }
            if (animal instanceof Swimable) {
                ((Swimable) animal).swim();
            }
            animal.move();
        }
    }
}