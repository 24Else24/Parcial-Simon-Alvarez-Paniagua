import java.util.Scanner;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public obj[][] LlenarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                obj o = new obj();
                System.out.println("Ingrese el nombre del producto: ");
                o.setNombre(sc.nextLine());
                System.out.println("Ingrese el precio del producto: ");
                o.setPrecio(sc.nextInt());
                sc.nextLine();
                System.out.println("Ingrese si el producto esta en oferta");
                System.out.println("1) Esta en oferta");
                System.out.println("2) No esta en oferta");
                boolean b = true;
                while (b) {
                    switch (sc.nextInt()) {
                        case 1:
                            o.setOferta(true);
                            sc.nextLine();
                            b = false;
                            break;
                        case 2:
                            o.setOferta(false);
                            sc.nextLine();
                            b = false;
                            break;

                        default:
                            System.out.println("Opcion Incorrecta.");
                            sc.nextLine();
                            break;
                    }
                }
                r[i][j] = o;
            }
        }
        return r;
    }

    public void MostrarMatriz(obj[][] r) {
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                System.out.println("================================");
                System.out.println("Nombre " + r[i][j].getNombre());
                System.out.println("Precio " + r[i][j].getPrecio());
                if (r[i][j].getOferta()) {
                    System.out.println("El articulo esta en oferta");
                } else {
                    System.out.println("El articulo no esta en oferta");
                }
            }
        }
    }

    public void Ofertas(obj[][] r) {
        boolean of = false;
        for (int i = 0; i < r.length; i++) {
            for (int j = 0; j < r.length; j++) {
                if (r[i][j].getOferta()) {
                    System.out.println("Nombre: " + r[i][j].getNombre());
                    System.out.println("Precio: " + r[i][j].getPrecio());
                    of = true;
                }
                if (!of) {
                    System.out.println("No hay articulos en oferta.");
                }
            }
        }
    }
}
