import java.util.Scanner;

public class Main {

    // Main entry point of program
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter initial velocity: ");
        String initial_velocity = myScanner.nextLine();

        System.out.print("Enter initial angle: ");
        String angle = myScanner.nextLine();

        System.out.print("Enter y-coordinate gravity (enter a negative number): ");
        String y_gravity = myScanner.nextLine();

        System.out.print("Enter x-coordinate gravity: ");
        String x_gravity = myScanner.nextLine();

        double gy = Double.parseDouble(y_gravity);
        double v = Double.parseDouble(initial_velocity);
        double gx = Double.parseDouble(x_gravity);
        double angle_decimal = Double.parseDouble(angle);
        double angle_radians = Math.toRadians(angle_decimal);

        double t = -2 * ((Math.sin(angle_radians) * v) / gy);

        double xc = Math.cos(angle_radians) * v * t + .5 * gx * t * t;

        System.out.println(String.format("Position (x) when the projectile hits the ground: %.2f", xc));
        System.out.println(String.format("time (t) when the projectile hits the ground: %.2f", t));
    }
}
