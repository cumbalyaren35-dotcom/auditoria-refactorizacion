import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ServicioBaseDatos {
    private Connection conexionBD;

    public ServicioBaseDatos() {
        try {
            this.conexionBD = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tienda", "root", "y4r3n345");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void guardarPedido(String cliente, double total) {
        try {
            Statement stmt = conexionBD.createStatement();
            String sql = "INSERT INTO pedidos (cliente, total) VALUES ('" + cliente + "', " + total + ")";
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Error al guardar el pedido: " + e.getMessage());
        }
    }

    public void eliminarPedido(int idPedido) {
        try {
            Statement stmt = conexionBD.createStatement();
            String sql = "DELETE FROM pedidos WHERE id = " + idPedido;
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Error al cancelar el pedido: " + e.getMessage());
        }
    }
}