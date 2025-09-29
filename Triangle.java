import java.util.Scanner;

public class Triangle {
    
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        System.out.print("Input a: ");
        double a = s.nextDouble();
        System.out.print("Input b: ");
        double b = s.nextDouble();     
        System.out.print("Input c: ");
        double c = s.nextDouble();
                
        while (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Invalid input, please try again.");
            System.out.print("Input a: ");
            a = s.nextDouble();
            System.out.print("Input b: ");
            b = s.nextDouble();     
            System.out.print("Input c: ");
            c = s.nextDouble();
        }
        
        if (checker(a, b, c)) System.out.println("These numbers cannot make a triangle.");
        else System.out.println("These numbers can make a triangle.");
    }
    
    public static boolean checker(double a, double b, double c) {
        
        return (a + b <= c) || (a + c <= b) || (c + b < a);
        
    }
    
}