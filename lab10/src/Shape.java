import java.awt.*;

public abstract class Shape {
    // color, position
    java.awt.Color color;
    Point position = new Point();
    public Shape(java.awt.Color color, int x, int y){
        this.color = color;
        this.position = new Point(x, y);
    }
    public Shape(){
        this.color = Color.blue;
        this.position = new Point();
    }
    public java.awt.Color getColor(){
        return color;
    }
    public Point getPosition(){
        return position;
    }
    public void setColor(Color color){
        this.color = color;
    }
    public void setPosition(int x, int y){
        this.position = new Point(x, y);
    }

    public String getCharacteristics() {
        return "";
    }
}
