import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de productos: ");
        int n = sc.nextInt();
        sc.nextLine();
        obj[][] r = new obj[n][n];
        metodos m = new metodos();
        boolean b = true;
        boolean ll = false;
        while (b) {
            System.out.println("================================");
            System.out.println("Bienvenido a Tiendas Ara");
            System.out.println("Que desea realizar?");
            System.out.println("1) Llenar Productos");
            System.out.println("2) Mostrar Todos los productos");
            System.out.println("3) Ver productos en oferta");
            System.out.println("4) Salir del Programa");

            switch (sc.nextInt()) {
                case 1:
                    m.LlenarMatriz(r);
                    ll = true;
                    break;
                case 2:
                    if (ll) {
                        m.MostrarMatriz(r);
                    } else {
                        System.out.println("La matriz no se ha llenado.");
                    }
                    break;
                case 3:
                    if (ll) {
                        System.out.println("========Productos en oferta========");
                        m.Ofertas(r);
                    } else {
                        System.out.println("La matriz no se ha llenado.");
                    }
                    break;
                case 4:
                    b = false;
                    break;

                default:
                    System.out.println("Ingrese una opcion valida.");
                    break;
            }
        }
    }
}
