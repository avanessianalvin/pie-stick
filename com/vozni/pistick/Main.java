package com.vozni.pistick;

/**
 * Buffon's needle experiment: sticks of length 1 are dropped at random
 * positions and angles onto a plane ruled with parallel vertical lines
 * spaced 1 apart. The probability that a stick crosses a line is 2/PI,
 * so the observed crossing ratio estimates 2/PI - and from it PI -
 * without using PI anywhere in the simulation itself.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Buffon's Needle - a Monte Carlo estimation of PI");
        System.out.println("------------------------------------------------");
        System.out.println("Unit-length sticks are dropped at random onto a plane with");
        System.out.println("parallel lines spaced 1 apart. The fraction of sticks that");
        System.out.println("cross a line approaches 2/PI, which lets us estimate PI.");
        System.out.println();

        int iterations = 100000;
        PiStick piStick = new PiStick();

        int crossingCount = 0;

        for (int i = 0; i < iterations; i++) {
            Line unitLine = piStick.createUnitLine();
            if (piStick.isCrossingY(unitLine)) crossingCount++;
        }

        double crossingRatio = (double) crossingCount / iterations;

        System.out.println("Sticks dropped:  " + iterations);
        System.out.println("Line crossings:  " + crossingCount);
        System.out.println();
        System.out.printf("Estimated 2/PI:  %.6f%n", crossingRatio);
        System.out.printf("Exact 2/PI:      %.6f%n", 2 / Math.PI);
        System.out.println();
        System.out.printf("Estimated PI:    %.6f%n", 2 / crossingRatio);
        System.out.printf("Exact PI:        %.6f%n", Math.PI);
    }
}
