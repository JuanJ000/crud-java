package main;

import dao.ProductoDAO;
import java.util.List;
import java.util.Scanner;
import modelo.Producto;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertar");
            System.out.println("2. Listar");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Salir");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.next();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();

                    dao.insertar(new Producto(nombre, precio, stock));
                    break;

                case 2:
                    List<Producto> lista = dao.listar();
                    lista.forEach(p -> System.out.println(
                            p.getId() + " - " + p.getNombre() + " - " + p.getPrecio()
                    ));
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Nuevo nombre: ");
                    String n = sc.next();
                    System.out.print("Nuevo precio: ");
                    double pr = sc.nextDouble();
                    System.out.print("Nuevo stock: ");
                    int st = sc.nextInt();

                    dao.actualizar(new Producto(id, n, pr, st));
                    break;

                case 4:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    dao.eliminar(idEliminar);
                    break;
            }

        } while (opcion != 5);
    }
}
