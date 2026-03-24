import java.util.Scanner;
import java.util.Random;
public class RayaDanMain {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        RayaDanMenu menu = new RayaDanMenu();
        RayaDanProducto[] platos = {
                new RayaDanProducto("Hamburguesa", 2.50),
                new RayaDanProducto("Chicken Burger", 3.00),
                new RayaDanProducto("Nuggets", 2.80)
        };

        RayaDanProducto[] complementos = {
                new RayaDanProducto("Patatas fritas", 2.00),
                new RayaDanProducto("Tomates Cherry", 1.50),
                new RayaDanProducto("Ensalada", 1.80)
        };

        RayaDanProducto[] postres = {
                new RayaDanProducto("Manzana", 1.00),
                new RayaDanProducto("Piña", 1.20),
                new RayaDanProducto("Brocheta", 1.50)
        };

        RayaDanProducto[] bebidas = {
                new RayaDanProducto("Agua", 1.00),
                new RayaDanProducto("Zumo de naranja", 1.50),
                new RayaDanProducto("Zumo de piña", 1.50)
        };
        menu.setPlatoPrincipal(elegirOpcion(platos, "Plato principal"));
        menu.setComplemento(elegirOpcion(complementos, "Complemento"));
        menu.setPostre(elegirOpcion(postres, "Postre"));
        menu.setBebida(elegirOpcion(bebidas, "Bebida"));
        String[] sorpresas = {"Chuches", "Libro", "Juguete"};

        Random rand = new Random();
        int indice = rand.nextInt(sorpresas.length);

        menu.setSorpresa(sorpresas[indice]);
        menu.mostrarResumen();

    }
    public static RayaDanProducto elegirOpcion(RayaDanProducto[] opciones, String mensaje) {

        int opcion;

        while (true) {
            System.out.println("\n" + mensaje);

            for (int i = 0; i < opciones.length; i++) {
                System.out.println((i + 1) + ". "
                        + opciones[i].getNombre() + " ("
                        + opciones[i].getPrecio() + "€)");
            }

            try {
                System.out.print("Elige una opción: ");
                opcion = Integer.parseInt(sc.nextLine());

                if (opcion >= 1 && opcion <= opciones.length) {
                    return opciones[opcion - 1];
                } else {
                    System.out.println("Opción fuera de rango.");
                }

            } catch (Exception e) {
                System.out.println("Entrada no válida.");
            }
        }
    }
}