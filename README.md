# Pie Stick
### Estimating **π** by dropping sticks on the floor.

![img.png](img.png)


This is a little Java program that runs Buffon's needle experiment: throw a bunch of unit-length sticks onto a floor with parallel lines drawn 1 apart, and count how many sticks land crossing a line. That fraction comes out to 2/π, so you can flip it around and get π out of pure randomness. No trig, no `Math.PI` anywhere in the simulation — π just shows up.
## How it works
Buffon posed the problem back in 1777: drop a needle on a lined floor, what's the chance it crosses a line? When the needle is exactly as long as the line spacing (our case), the answer is 2/π ≈ 0.637.

So the program does the dumbest possible thing: it drops 100,000 random sticks, counts crossings, and divides. If ~63.7% of them cross a line, then π ≈ 2 / 0.637.

### Making a random stick

Each stick needs a random position *and* a random angle. Getting the angle right is the tricky part. `createUnitLine()` does it like this:

1. Pick a random first endpoint somewhere in a 10×10 area.
2. Pick a second point in the 2×2 square around it.
3. If that point falls outside the unit circle around the first one, throw it away and try again.
4. Stretch the segment out to length exactly 1.

Step 3 matters more than it looks. If you skip it and just normalize points from the square, diagonal angles show up more often than they should (a square has more "stuff" toward its corners), and the estimate quietly converges to the wrong number — about 0.642 instead of 0.637. Points inside a *circle* have perfectly uniform angles, so we reject the corners. About 21% of tries get thrown away, which is cheap.

### Counting crossings

The lines are vertical, at x = 0.5, 1.5, 2.5, and so on. The crossing check is a one-liner:

```java
public boolean isCrossingY(Line line) {
    return Math.round(line.p1().x()) - Math.round(line.p2().x()) != 0;
}
```

`Math.round` changes its answer exactly when you walk past a half-integer — so if the two endpoints round to different integers, there's a line between them. And since a stick of length 1 can never reach across two lines that are 1 apart, this one comparison catches every crossing. (Only x matters; the lines are vertical, so height is irrelevant.)

## Running it

You need JDK 17 or newer (it uses records and `Random.nextDouble(bound)`). No build tool, nothing to install:

```
javac -d out/production/pie-stick com/vozni/pistick/*.java
java  -cp out/production/pie-stick com.vozni.pistick.Main
```

You'll get something like:

```
Sticks dropped:  100000
Line crossings:  63767

Estimated 2/PI:  0.637670
Exact 2/PI:      0.636620

Estimated PI:    3.136419
Exact PI:        3.141593
```