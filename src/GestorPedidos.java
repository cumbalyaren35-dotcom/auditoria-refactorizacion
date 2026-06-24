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