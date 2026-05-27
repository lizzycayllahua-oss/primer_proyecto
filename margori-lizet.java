import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner namber = new Scanner(System.in);
        int num1, num2, suma;
        System.out.println("Ingrese el primer número:");
        num1 = namber.nextInt();
        System.out.println("Ingrese el segundo número:");
        num2 = namber.nextInt();
        suma = num1 + num2;
        System.out.println("La suma es: " + suma);
    }
}