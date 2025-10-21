public class Producto extends Articulo {

    public Producto(int id, String descripcion, double precio) {
        super(id, descripcion, precio);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("ID: " + getId() + " | Descripción: " + getDescripcion() + " | Precio: $" + getPrecio());
    }
}