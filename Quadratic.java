import java.util.Scanner;

public class Quadratic {
    
    public static void main (String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        System.out.print("Input a: ");
        double a = s.nextDouble();
        System.out.print("Input b: ");
        double b = s.nextDouble();
        System.out.print("Input c: ");
        double c = s.nextDouble();

        while (checker(a, b, c)) {
            System.out.println("Invalid input. Please try again.");

            System.out.print("Input a: ");
            a = s.nextDouble();
            System.out.print("Input b: ");
            b = s.nextDouble();
            System.out.print("Input c: ");
            c = s.nextDouble();
        }
        
        System.out.print("The solutions of x are: " + pos(a, b, c) + " and " + neg(a, b, c) + ".");
        
    }
    
    private static boolean checker(double a, double b, double c) {
        
        return a == 0 || Math.pow(b, 2) - 4 * a * c < 0;
    }
    
    public static double pos (double a, double b, double c) {
        
        return (-b + Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
        
    }
    
    public static double neg (double a, double b, double c) {
        
        return (-b - Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
        
    }
    
}