import java.util.*;
import java.io.*;
import java.sql.*;
public class GestorPedidos {
    private final ServicioBaseDatos servicioBD;
    private final ServicioFacturacion servicioFacturacion;

    public GestorPedidos() {
        this.servicioBD = new ServicioBaseDatos();
        this.servicioFacturacion = new ServicioFacturacion();
    }
    public void procesarPedido(String nombreCliente, String emailCliente,
                               List<String> nombresProductos,
                               List<Double> preciosProductos,
                               List<Integer> cantidades,
                               String tipoCliente) {
        try {

            ValidadorCliente.validar(nombreCliente, emailCliente);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        double subtotal = 0;
        for (int i = 0; i < nombresProductos.size(); i++) {
            subtotal += preciosProductos.get(i) * cantidades.get(i);
        }

        TipoCliente tipo = TipoCliente.obtenerPorNombre(tipoCliente);
        double descuento = tipo.calcularDescuento(subtotal);

        double impuesto = (subtotal - descuento) * 0.12;
        double total = subtotal - descuento + impuesto;

        servicioBD.guardarPedido(nombreCliente, total);

        servicioFacturacion.generarFacturaTexto(nombreCliente, nombresProductos, preciosProductos,
                cantidades, subtotal, descuento, impuesto, total);

        System.out.println("Enviando correo a " + emailCliente + "...");
        System.out.println("Asunto: Confirmacion de pedido");
        System.out.println("Cuerpo: Estimado " + nombreCliente + ", su pedido por $"
                + total + " ha sido procesado.");
        System.out.println("[LOG] Pedido procesado para " + nombreCliente
                + " - Total: " + total);
    }

    public void cancelarPedido(String nombreCliente, String emailCliente, int idPedido) {
        try {
            ValidadorCliente.validar(nombreCliente, emailCliente);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        servicioBD.eliminarPedido(idPedido);

        System.out.println("Enviando correo a " + emailCliente + "...");
        System.out.println("Asunto: Cancelacion de pedido");
        System.out.println("Cuerpo: Estimado " + nombreCliente + ", su pedido #"
                + idPedido + " ha sido cancelado.");
    }


}