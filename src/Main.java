import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Iniciando Gestor de Pedidos...");
        GestorPedidos gestor = new GestorPedidos();

        System.out.println("\n=== INGRESO DE DATOS DEL PEDIDO ===");

        System.out.print("Nombre del cliente: ");
        String cliente = scanner.nextLine();

        System.out.print("Email del cliente: ");
        String email = scanner.nextLine();

        System.out.print("Tipo de cliente (VIP, FRECUENTE, REGULAR, NUEVO): ");
        String tipoCliente = scanner.nextLine().toUpperCase().trim();


        List<String> productos = new ArrayList<>();
        List<Double> precios = new ArrayList<>();
        List<Integer> cantidades = new ArrayList<>();

        String continuar = "S";
        while (continuar.equalsIgnoreCase("S")) {
            System.out.println("\n--- Agregar Producto ---");
            System.out.print("Nombre del producto: ");
            productos.add(scanner.nextLine());

            System.out.print("Precio unitario: ");
            precios.add(Double.parseDouble(scanner.nextLine()));

            System.out.print("Cantidad: ");
            cantidades.add(Integer.parseInt(scanner.nextLine()));

            System.out.print("¿Desea agregar otro producto? (S/N): ");
            continuar = scanner.nextLine();
        }

        System.out.println("\n--- PROCESANDO PEDIDO ---");
        gestor.procesarPedido(cliente, email, productos, precios, cantidades, tipoCliente);

        System.out.println("\n--- ¿DESEA PROBAR CANCELAR UN PEDIDO? (S/N) ---");
        String respuestaCancelacion = scanner.nextLine();
        if (respuestaCancelacion.equalsIgnoreCase("S")) {
            System.out.print("Ingrese el ID del pedido a eliminar: ");
            int idPedido = Integer.parseInt(scanner.nextLine());
            gestor.cancelarPedido(cliente, email, idPedido);
        }

        System.out.println("\nEjecución finalizada.");
        scanner.close();
    }
}