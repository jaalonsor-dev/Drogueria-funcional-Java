/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Drogueria;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {

    // Datos de conexión adaptados a tu base de datos
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/stock?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // Cambia si tu usuario es otro
    private static final String PASSWORD = ""; // Cambia si tu usuario tiene contraseña

    // Método para obtener la conexión
    public static Connection getConnection() {
        Connection conexion = null;
        try {
            // Registrar driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Crear conexión
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "❌ Error: Driver de MySQL no encontrado.\n" + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al conectar con la base de datos.\n" + e.getMessage());
        }
        return conexion;
    }
}