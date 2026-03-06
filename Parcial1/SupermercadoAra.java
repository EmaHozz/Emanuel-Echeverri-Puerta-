import java.util.Scanner;

public class SupermercadoAra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de productos: ");
        int n = sc.nextInt();
        sc.nextLine();

        Producto[] productos = new Producto[n];

        int contadorOfertas = 0;

        for (int i = 0; i < n; i++) {

            Producto p = new Producto();

            System.out.println("\nProducto " + (i + 1));

            System.out.print("Nombre: ");
            p.setNombre(sc.nextLine());

            System.out.print("Precio: ");
            p.setPrecio(sc.nextDouble());

            System.out.print("¿Está en oferta? (true/false): ");
            p.setOferta(sc.nextBoolean());
            sc.nextLine();

            productos[i] = p;

            if (p.isOferta()) {
                contadorOfertas++;
            }
        }

        System.out.println("\nCantidad de productos en oferta: " + contadorOfertas);

        sc.close();
    }
}