

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;

public class Game extends Canvas {
    public static void main(String[] args) {
        new Game();
    }

    // create an array of 3 Shapes
// call this array Shapes
//    Shape[] Shapes = {
//        new Shape(100, 50, 50, 50, 20, 2, ShapeTypes.RoundRectangle),
//        new Shape(50, 50, 50, 50, 4, 3, ShapeTypes.Arc),
//        new Shape(20, 90, 50, 50, 4, 9, ShapeTypes.Oval),
//    };
    ArrayList<Shape> Shapes = new ArrayList<>();

    Game() {
        makeShape();
        makeShape();
        makeShape();
        JFrame frame = new JFrame();
        this.setSize(400, 400);
        frame.add(this);
        frame.pack();
        frame.setVisible(true);

        Shape.setWorld(400, 300);

        Timer t = new Timer();
        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });
    }

    public void draw() {
// call the move() method of each Shapes
// Tip: use an enhanced for loop to pick
//	  each Shape in the Shapes array.
        for (Shape shape : Shapes) {
            shape.move();
        }
        this.repaint();
    }

    public void paint(Graphics g) {
        g.drawRect(0, 0, Shape.worldW, Shape.worldH);
        for (Shape shape : Shapes) {
            if (shape.getShapeType() == ShapeTypes.RoundRectangle) {
                g.drawRoundRect(shape.x, shape.y, shape.w, shape.h, (shape.w) / 2, (shape.h) / 2);
            } else if (shape.getShapeType() == ShapeTypes.Rectangle) {
                g.drawRect(shape.x, shape.y, shape.w, shape.h);
            } else if (shape.getShapeType() == ShapeTypes.ThreeDRectangle) {
                g.draw3DRect(shape.x, shape.y, shape.w, shape.h, true);
            } else if (shape.getShapeType() == ShapeTypes.Oval) {
                g.drawOval(shape.x, shape.y, shape.w, shape.h);
            } else if (shape.getShapeType() == ShapeTypes.Arc) {
                g.drawArc(shape.x, shape.y, shape.h, shape.h, 30, 30);
            }
        }
// draw each Shape in Shapes array
// Tip: See these examples of using the Graphics object
//        g.setColor(Color.RED);
//        g.fillRect(0, 0, 300, 300);
//        g.setColor(Color.blue);
//        g.fillOval(0, 0, 10, 10);
    }

    public void makeShape() {
        Shapes.add(new Shape(100, 50, 50, 50, 20, 2, ShapeTypes.RoundRectangle));
    }
}