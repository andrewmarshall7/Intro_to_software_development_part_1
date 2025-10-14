public class Rectangle extends Shape{
    int sideA;
    int sideB;
    public Rectangle(int sideA, int sideB){
        this.sideA = sideA;
        this.sideB = sideB;
    }
    public int getArea() {
        return sideA*sideB;
    }
    public int getCircumference() {
        return sideA + sideB;
    }

    @Override
    public String getCharacteristics(){
        String characteristics = "color: " + color + " Area: " + getArea() + " Circumference: " + getCircumference();
        return characteristics;
    }

}
