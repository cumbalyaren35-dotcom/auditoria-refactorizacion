import java.util.*;
import java.io.*;
import java.sql.*;
public class GestorPedidos {
    private final ServicioBaseDatos servicioBD;
    private final ServicioFacturacion servicioFacturacion;
    private final ServicioNotificacion servicioNotificacion;

    public GestorPedidos() {
        this.servicioBD = new ServicioBaseDatos();
        this.servicioFacturacion = new ServicioFacturacion();
        this.servicioNotificacion = new ServicioNotificacion();
    }
    public void procesarPedido(String nombreCliente, String emailCliente,
                               List<ItemPedido> items,
                               String tipoCliente) {
        try {

            ValidadorCliente.validar(nombreCliente, emailCliente);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        double subtotal = 0;
        for (ItemPedido item : items) {
            subtotal += item.getSubtotal();
        }

        TipoCliente tipo = TipoCliente.obtenerPorNombre(tipoCliente);
        double descuento = tipo.calcularDescuento(subtotal);

        double impuesto = (subtotal - descuento) * 0.12;
        double total = subtotal - descuento + impuesto;

        servicioBD.guardarPedido(nombreCliente, total);

        servicioFacturacion.generarFacturaTexto(nombreCliente, items, subtotal, descuento, impuesto, total);

        servicioNotificacion.enviarCorreoConfirmacion(emailCliente, nombreCliente, total);
    }

    public void cancelarPedido(String nombreCliente, String emailCliente, int idPedido) {
        try {
            ValidadorCliente.validar(nombreCliente, emailCliente);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        servicioBD.eliminarPedido(idPedido);

        servicioNotificacion.enviarCorreoCancelacion(emailCliente, nombreCliente, idPedido);
    }


}