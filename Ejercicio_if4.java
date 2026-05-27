import java.util.Scanner;

public class Ejercicio_if4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Alumnos: ");
        int a = sc.nextInt();
        double c;

        if(a >= 100)
            c = 65;
        else if(a >= 50)
            c = 70;
        else if(a >= 30)
            c = 95;
        else
            c = 4000.0/a;

        System.out.println("Pago compañía: " + (a*c));
        System.out.println("Pago alumno: " + c);
    }
}