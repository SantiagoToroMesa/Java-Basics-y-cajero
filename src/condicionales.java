import java.util.Scanner;

public class condicionales {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero: ");
        int number = sc.nextInt();

        if (number % 2 == 0){
            System.out.println("el numero es par");
        }
        else {
            System.out.println("el numero es impar");
        }

        System.out.println("Ingrese el numero 1: ");
        int n1 = sc.nextInt();
        System.out.println("Ingrese el numero 2: ");
        int n2 = sc.nextInt();

        if(n1 > n2){
            System.out.println("el numero mayor es: " + n1);
        }
        else if (n2 > n1){
            System.out.println("el numero mayor es: " + n2);
        }
        else {
            System.out.println("los numeros son iguales");
        }

        System.out.println("Ingresa tu edad: ");
        int edad = sc.nextInt();
        if (edad >= 18){
            System.out.println("Puedes votar");
        }
        else {
            System.out.println("No puedes votar");
        }

    }
}
