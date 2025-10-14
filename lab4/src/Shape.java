public class Shape {
    public int x, y, w, h;
    private int dirX, dirY;
    static int worldW, worldH;
    public ShapeTypes shapeType;

    public static void setWorld(int w, int h) {
        worldW = w;
        worldH = h;
    }
    public Shape(int x, int y, int w, int h, int dirX, int dirY, ShapeTypes shapeType) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.dirX = dirX;
        this.dirY = dirY;
        this.shapeType = shapeType;
    }
    public Shape(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }
    public void move() {
        if (x < (0+w)) {
            dirX = -dirX;
        }
        else if (x > (Shape.worldW - w)){
            dirX = -dirX;
        }
        if (y < (0 + h)) {
            dirY = -dirY;
        }
        else if (y > (Shape.worldH - h)) {
            dirY = -dirY;
        }
        x += dirX;
        y += dirY;
    }

    public ShapeTypes getShapeType() {
        return shapeType;
    }

}
