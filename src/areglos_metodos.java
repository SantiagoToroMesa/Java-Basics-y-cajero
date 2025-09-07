import java.util.Scanner;
public class areglos_metodos {

    public static void main(String[] args) {

        int max = 0;
        int[] numeros = {7, 2, 3, 4, 5};
        System.out.println("El arreglo es:");

        for(int num : numeros){
            if(num > max){
                max = num;
            }
        }

        System.out.println("El numero mayor es: " + max);

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un mensaje: ");
        String message = sc.nextLine();

        String reversed = new StringBuilder(message).reverse().toString();
        System.out.println("El mensaje invertido es: " + reversed);

        int a = 5;
        int b = 15;
        int resultado = sumar(a, b);
        System.out.println("La suma de " + a + " y " + b + " es: " + resultado);
    }

    public static int sumar(int a, int b){
        return a + b;
    }

}
