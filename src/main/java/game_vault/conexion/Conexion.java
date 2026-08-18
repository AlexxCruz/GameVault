package game_vault.conexion;

import java.sql.Connection; //interfaz que representa una conexión activa con una base de datos.
import java.sql.DriverManager;

public class Conexion {
    public static Connection getConexion() {//intenta conectarse a MYSQL
        Connection conexion = null;
        //variables de conexion
        var baseDatos = "game_vault_db"; // escribimos el nombre de nuestra base de datos
        var url = "jdbc:mysql://localhost:3306/" + baseDatos;
        var usuario = "root";
        var password = "admin";
        try {
            //forza a java a cargar driver
           Class.forName("com.mysql.cj.jdbc.Driver"); // Driver es la clase que nos permite hacer la conexion
            conexion = DriverManager.getConnection(url, usuario, password);//establecer conexion a mysql

        } catch (Exception e) {
            System.out.println("Fallo la conexion a la base de datos: " + e.getMessage());
        }

        return conexion;
    }


    public static void main(String[] args) {
        var conexion = Conexion.getConexion();
        if (conexion!= null)
            System.out.println("Conexion exitosa: " + conexion);
        else
            System.out.println("Conexion fallida: " + conexion);
    }
}
