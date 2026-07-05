package com.vozni.pistick;

import java.util.Random;

record Point(double x, double y){}
record Line(Point p1, Point p2){}
public class PiStick {
    private final Random random = new Random();

    public double getRandom10(){
        return random.nextDouble(10);
    }
    public double getRandom2(){
        return random.nextDouble(2);
    }
    public Line createUnitLine(){
        double x1 = getRandom10();
        double y1 = getRandom10();

        double x2, y2, length;
        do {
            x2 = x1 + getRandom2() - 1;
            y2 = y1 + getRandom2() - 1;
            length = length(x1, y1, x2, y2);
        } while (length > 1 || length == 0);

        x2 = x1 + (x2-x1)/length;
        y2 = y1 + (y2-y1)/length;

        Point p1 = new Point(x1,y1);
        Point p2 = new Point(x2,y2);

        return new Line(p1,p2);
    }

    public double length(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
    }

    public boolean isCrossingY(Line line){
        return Math.round(line.p1().x()) - Math.round(line.p2().x()) != 0;
    }
}
