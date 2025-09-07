import java.util.Scanner;
public class Main {


    public static void main(String[] args) {

        // Hola mundo
        System.out.println("Hello, World!");

        // Declaracion de variables
        int a = 5;
        double b = 10.5;
        String message = "The sum of " + a + " and " + b + " is " + (a + b);
        System.out.println(message);
        boolean activo = true;
        System.out.println("Activo: " + activo);

        // operaciones matematicas
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();
        int sum = number1 + number2;
        int difference = number1 - number2;
        int product = number1 * number2;
        int quotient = number1 / number2;
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);

    }

}