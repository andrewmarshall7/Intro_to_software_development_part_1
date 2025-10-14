public abstract class Bird extends Animal{
    String birdName;
    public Bird(String birdName){
        super(birdName);
        this.animalType = AnimalType.Bird;
    }
    public abstract void makeNest();
}
