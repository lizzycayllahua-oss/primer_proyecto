import java.util.Scanner;

public class Ejercicios_if3 {
    public static void main(String[] args) {
        Scanner s = new Scanner (System.in);
        double a =  s.nextDouble();
        double b = s.nextDouble();

        System.out.println(b == 0 ? "error": a/b);   
     }

}
