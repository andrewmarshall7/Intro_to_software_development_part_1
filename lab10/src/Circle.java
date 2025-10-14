public class Circle extends Shape {
    double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    public Circle() {
        this.radius = 1;
    }
    public double getArea() {
        double Area = Math.PI * Math.pow(radius, 2);
        return Area;
    }
    public double getCircumference() {
        double circumference = Math.PI * 2 * radius;
        return circumference;
    }
    public double getRadius() {
        return radius;
    }
    public void setRadius(double newRadius) {
        radius = newRadius;
    }

    @Override
    public String getCharacteristics() {
        String characteristics = "Area: " + getArea() + " circumference: " + getCircumference() + " radius: " + getRadius();
        return characteristics;
    }
}
