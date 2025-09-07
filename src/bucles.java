import java.util.Scanner;
public class bucles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1;
        while(i < 11){
            System.out.println("El valor de i es: " + i);
            i++;
        }

        System.out.println("Ingrese un numero a multiplicar: ");
        int num = sc.nextInt();
        for(int j = 1; j < 11; j++){
            System.out.println(num + " x " + j + " = " + (num * j));
        }

        int bclnum = -1;
        int suma = 0;
        while(bclnum != 0){
            System.out.println("Ingrese un numero para sumar (ingrese 0 para salir): ");
            bclnum = sc.nextInt();
            suma += bclnum;
        }
        System.out.println("La suma es: " + suma);
    }
}
