package Ass1;

import biuoop.DrawSurface;
import biuoop.GUI;
import geometry.Line;
import geometry.Point;

import java.awt.*;
import java.util.Random;

public class AbstractArtDrawing {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int NUM_LINES = 10;
    private static final int RADIUS = 3;

    private final Random rand = new Random();

    private Line generateRandomLine(int width, int height) {
        double startX = rand.nextInt(height);
        double startY = rand.nextInt(width);
        double endX = rand.nextInt(height);
        double endY = rand.nextInt(width);

        return new Line(startX, startY, endX, endY);
    }


    private void drawLine (Line l, DrawSurface d){
        if (l != null) {
            d.setColor(Color.black);

            geometry.Point start = l.start();
            geometry.Point end = l.end();
            int x1 = (int) start.getX();
            int y1 = (int) start.getY();
            int x2 = (int) end.getX();
            int y2 = (int) end.getY();
            d.drawLine(x1, y1, x2, y2);

            Point middle = l.middle();
            d.setColor(Color.blue);
            d.fillCircle((int) middle.getX(), (int) middle.getY(), RADIUS);
        }
    }


    public void drawLinesAndCircles() {
        GUI gui = new GUI("10 Lines With Middle And Intersection Points", 500, 500);
        DrawSurface d = gui.getDrawSurface();

        Line[] lines = new Line[NUM_LINES];
        // Adding 10 new random lines to the array
        for (int i = 0; i < NUM_LINES; i++) {
            lines[i] = generateRandomLine(WIDTH, HEIGHT);
        }

        //Drawing the lines in the array with their middle point
        for (int i = 0; i < NUM_LINES; i++) {
            drawLine(lines[i], d);
        }

        //Drawing all the intersection points between every two lines
        for(int i = 0; i < NUM_LINES; i++){
            for (int j = i+1 ; j < NUM_LINES; j++){
                if (lines[i] != null && lines[j] != null && lines[i].isIntersecting(lines[j])) {
                    geometry.Point inter = lines[i].intersectionWith(lines[j]);
                    if(inter != null) {
                        d.setColor(Color.red);
                        d.fillCircle((int) inter.getX(), (int) inter.getY(), RADIUS);
                    }
                }
            }
        }


        gui.show(d);
    }

    public static void main(String[] args) {
        AbstractArtDrawing example = new AbstractArtDrawing();
        example.drawLinesAndCircles();

    }

}
