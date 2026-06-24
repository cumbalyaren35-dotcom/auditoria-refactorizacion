public class ItemPedido {
    private String nombre;
    private double precio;
    private int cantidad;

    public ItemPedido(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCancelidad() { return cantidad; }
    public int getCantidad() { return cantidad; }


    public double getSubtotal() {
        return this.precio * this.cantidad;
    }
}