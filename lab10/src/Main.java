import java.awt.*;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        //

        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle(2, 2));
        shapes.add(new Circle(1));
        shapes.add(new Sphere());
        for (Shape s : shapes){
            System.out.println(s.getCharacteristics());
        }
    }
}
