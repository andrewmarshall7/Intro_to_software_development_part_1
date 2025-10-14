import java.util.HashMap;

public class Zoo {
    HashMap<String, Integer> animalMap;
    String[] originalAnimals;
    String[] newAnimals;

    Zoo(String[] originalAnimals, String[] newAnimals){
        this.originalAnimals = originalAnimals;
        this.newAnimals = newAnimals;
        this.animalMap = new HashMap<String, Integer>();

        System.out.println("constructer called.");
    }
    void addAnimals(String[] animals) {
        for (String animal : animals) {
            animalMap.merge(animal, 1, Integer::sum);
        }
    }
    void displayAnimalData() {
        for (String i : animalMap.keySet()) {
            System.out.println((i + ": " + animalMap.get(i)));
        }
