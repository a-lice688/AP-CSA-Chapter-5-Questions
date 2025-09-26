import java.util.Scanner;

public class Fermat {
    
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        System.out.print("Input a: ");
        int a = s.nextInt();
        System.out.print("Input b: ");
        int b = s.nextInt();
        System.out.print("Input c: ");
        int c = s.nextInt();
        
        System.out.print("Input n (greater than 2): ");
        
        int n = s.nextInt();
        
        while (n <= 2) {
            System.out.print("Invalid. Input n (greater than 2): ");
            n = s.nextInt(); 
        }
        
        
        if (formula(a, b, c, n)) System.out.print("Holy smokes, Fermat was wrong!");
        else System.out.print("No, that doesn’t work.");
        
        
    }
    
    public static boolean formula(int a, int b, int c, int n) {
        
        return Math.pow(a, n) + Math.pow(b, n) == Math.pow(c, n);
        
    }
    
}