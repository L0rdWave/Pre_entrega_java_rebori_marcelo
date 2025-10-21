import java.util.ArrayList;
import java.util.Scanner;

public class Menu implements CRUD {
    private ArrayList<Producto> productos = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void crear() {
        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese descripción: ");
        String desc = sc.nextLine();
        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();

        Producto p = new Producto(id, desc, precio);
        productos.add(p);
        System.out.println("Producto creado!\n");
    }

    @Override
    public void listar() {
        if(productos.isEmpty()) {
            System.out.println("No hay productos.\n");
            return;
        }
        System.out.println("Listado de productos:");
        for(Producto p : productos) {
            p.mostrarInfo();
        }
        System.out.println();
    }

    @Override
    public void modificar() {
        System.out.print("Ingrese ID del producto a modificar: ");
        int id = sc.nextInt();
        sc.nextLine();
        for(Producto p : productos) {
            if(p.getId() == id) {
                System.out.print("Nueva descripción: ");
                p.setDescripcion(sc.nextLine());
                System.out.print("Nuevo precio: ");
                p.setPrecio(sc.nextDouble());
                System.out.println("Producto modificado!\n");
                return;
            }
        }
        System.out.println("Producto no encontrado.\n");
    }

    @Override
    public void eliminar() {
        System.out.print("Ingrese ID del producto a eliminar: ");
        int id = sc.nextInt();
        for(int i = 0; i < productos.size(); i++) {
            if(productos.get(i).getId() == id) {
                productos.remove(i);
                System.out.println("Producto eliminado!\n");
                return;
            }
        }
        System.out.println("Producto no encontrado.\n");
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("===== CRUD Artículos =====");
            System.out.println("1. Crear");
            System.out.println("2. Listar");
            System.out.println("3. Modificar");
            System.out.println("4. Eliminar");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch(opcion) {
                case 1: crear(); break;
                case 2: listar(); break;
                case 3: modificar(); break;
                case 4: eliminar(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida!\n");
            }
        } while(opcion != 0);
    }
}