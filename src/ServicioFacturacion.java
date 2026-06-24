import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ServicioFacturacion {

    public void generarFacturaTexto(String nombreCliente, List<ItemPedido> items,
                                    double subtotal, double descuento, double impuesto, double total) {
        try {
            FileWriter writer = new FileWriter("factura_" + nombreCliente + ".txt");
            writer.write("FACTURA\n");
            writer.write("Cliente: " + nombreCliente + "\n");

            for (ItemPedido item : items) {
                writer.write(item.getNombre() + " x" + item.getCantidad()
                        + " = $" + item.getSubtotal() + "\n");
            }

            writer.write("Subtotal: $" + subtotal + "\n");
            writer.write("Descuento: $" + descuento + "\n");
            writer.write("Impuesto: $" + impuesto + "\n");
            writer.write("TOTAL: $" + total + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error al generar la factura: " + e.getMessage());
        }
    }
}