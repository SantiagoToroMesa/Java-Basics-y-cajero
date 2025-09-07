import java.util.Scanner;
public class cajero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int saldo = 1000000;

        while (true){
            try {

                menu();
                System.out.println("Seleccione una opción:");
                int opci = sc.nextInt();

                switch (opci) {
                    case 1:
                        System.out.println("su saldo es de: " + saldo + " de pesos colombianos");
                        break;

                    case 2:
                        System.out.println("Ingrese el monto a depositar:");
                        int monto = sc.nextInt();
                        saldo = depositar(saldo,monto);
                        break;

                    case 3:
                        System.out.println("Ingrese el monto a retirar:");
                        int retiro = sc.nextInt();
                        saldo = retirar(saldo,retiro);
                        break;

                    case 4:
                        System.out.println("Gracias por usar el cajero");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Opción no válida, intente de nuevo. (1 - 4)");
                        break;
                }
            }catch(Exception e){
                System.out.println("Opción no válida, intente de nuevo.");
                sc.next(); // Limpiar el buffer del scanner
            }
        }
    }

    public static void menu(){
        System.out.println("-----Menu-----");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
        System.out.println("--------------");
        return;
    }

    public static int depositar(int saldo, int monto){
        if(monto <= 0){
            System.out.println("El monto a depositar debe ser mayor a cero.");
            return saldo;
        }
        int saldoactu = saldo + monto;
        System.out.println("Has depositado: $" + monto);
        return saldoactu;
    }

    public static int retirar(int saldo, int retiro){
        if(retiro <= 0){
            System.out.println("El monto a retirar debe ser mayor a cero.");
            return saldo;
        }
        if(retiro > saldo){
            System.out.println("No tienes suficiente saldo para retirar esa cantidad.");
            return saldo;
        }
        int saldoactu = saldo - retiro;
        System.out.println("Has retirado: $" + retiro);
        return saldoactu;
    }
}
