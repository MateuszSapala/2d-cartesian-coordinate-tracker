package sapala;

public class Main {
    public static void main(String[] args) {
        final var coordinateTracker = new Cartesian2DCoordinateTracker();

        // TODO: Create points and then register them in the system
        coordinateTracker.registerPoint(); // A = 4,  1.5
        coordinateTracker.registerPoint(); // B = 8, -1.5

        // TODO: Calculate and enter the Euclidean distance between the two recorded points.
        var distance = coordinateTracker.distanceBetween("A", "B");
        System.out.println("Distance between points \"A\" and \"B\": " + distance); // expected result is 5

        // TODO: Print the point classification
        var classification = coordinateTracker.classifyPointQuadrant("B");
        System.out.println("Quadrant of point \"B\": " + classification); // expected result is Q4
    }
}
