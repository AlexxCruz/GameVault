package game_vault.datos;

import game_vault.conexion.Conexion;
import game_vault.dominio.VideoJuego;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VideoJuegoDAO implements IVideoJuegoDAO {

    @Override
    public List<VideoJuego> listarVideojuegos() {
        //se cre la lista donde se recuperaran todos los videojuegos recuperados
        List<VideoJuego> videoJuegos = new ArrayList<>();
        PreparedStatement ps; //almacenara instruccion sql
        ResultSet rs; //interface que permite recibir la informacion de la consulta
        Connection con = Conexion.getConexion();
        //Connection con = getConexion(); se importa el metodo static

        var sql = "SELECT * FROM video_juego ORDER BY id"; //consulta todos los clientes ordenados
        try {
            ps = con.prepareStatement(sql); //la conexion recibe el sql y crea un objeto preparado
            rs = ps.executeQuery(); //ejecuta la consulta y recibe los registros
            while (rs.next()) { //next avanzara linea por linea
                var videoJuego = new VideoJuego(); //se crea un objeto vacio
                videoJuego.setId(rs.getInt("id")); //obtiene el valor de la columna
                videoJuego.setNombre(rs.getString("nombre"));
                videoJuego.setGenero(rs.getString("genero"));
                videoJuego.setPlataforma(rs.getString("plataforma"));
                videoJuego.setHorasJugadas(rs.getInt("horas_jugadas"));
                videoJuego.setEstado(rs.getString("estado"));
                videoJuegos.add(videoJuego); //agrega a la lista

            }
        } catch (Exception e) {
            System.out.println("Error al listar videojuegos: " + e.getMessage());
        } finally {
            try {
                con.close(); //cierra recursos aunque haya un error
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
        return videoJuegos;
    }

    @Override
    public boolean buscarVieoJuegoPorId(VideoJuego videoJuego) {
        PreparedStatement ps; //preparamos
        ResultSet rs;
        var con = Conexion.getConexion();
        var sql = "SELECT * FROM video_juego WHERE id = ?"; // ? - valor pendiente
        try {
            ps = con.prepareStatement(sql);// se prepara la consulta
            ps.setInt(1, videoJuego.getId()); //regresara ID
            rs = ps.executeQuery(); //ejecuta consulta
            if (rs.next()) {//pregunta a next() si tiene un registro por leer
                videoJuego.setNombre(rs.getString("nombre"));
                videoJuego.setGenero(rs.getString("genero"));
                videoJuego.setPlataforma(rs.getString("plataforma"));
                videoJuego.setHorasJugadas(rs.getInt("horas_jugadas"));
                videoJuego.setEstado(rs.getString("estado"));
                return true;

            }

        } catch (Exception e) {
            System.out.println("Error al recuperar video juego por Id: " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    @Override
    public List<VideoJuego> buscarVideoJuegoPorGenero(String genero) {

        List<VideoJuego> lista = new ArrayList<>();

        PreparedStatement ps;
        ResultSet rs;
        var con = Conexion.getConexion();

        var sql = "SELECT * FROM video_juego WHERE genero = ?";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, genero);

            rs = ps.executeQuery();

            while (rs.next()) { // 👈 IMPORTANTE: while, no if

                var videoJuego = new VideoJuego();

                videoJuego.setId(rs.getInt("id"));
                videoJuego.setNombre(rs.getString("nombre"));
                videoJuego.setGenero(rs.getString("genero"));
                videoJuego.setPlataforma(rs.getString("plataforma"));
                videoJuego.setHorasJugadas(rs.getInt("horas_jugadas"));
                videoJuego.setEstado(rs.getString("estado"));

                lista.add(videoJuego);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error cerrar conexión: " + e.getMessage());
            }
        }

        return lista;
    }


    @Override
    public boolean agregarVideoJuego(VideoJuego videoJuego) {
        PreparedStatement ps;
        Connection con = Conexion.getConexion();
        //el id es incrementable, como sera un nuevo registro no se trabaja con ResultSet, solo se usa para leer datos
        String sql = " INSERT INTO video_juego(nombre, genero, plataforma, horas_jugadas, estado)" +
                " VALUES( ?, ?, ?, ?, ?)"; //seran 5 parametros
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, videoJuego.getNombre());
            ps.setString(2, videoJuego.getGenero());
            ps.setString(3, videoJuego.getPlataforma());
            ps.setInt(4, videoJuego.getHorasJugadas());
            ps.setString(5, videoJuego.getEstado());
            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al agregar videojuego: " + e.getMessage());
        } finally {
            try {
                con.close();

            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }


        return false;
    }

    @Override
    public boolean modificarVideoJuego(VideoJuego videojuego) {
        PreparedStatement ps;
        Connection con = Conexion.getConexion();
        var sql = "UPDATE video_juego SET nombre =?, genero =?, plataforma =?, horas_jugadas = ? , estado = ?" +
                " WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);

            ps = con.prepareStatement(sql);
            ps.setString(1, videojuego.getNombre());
            ps.setString(2, videojuego.getGenero());
            ps.setString(3, videojuego.getPlataforma());
            ps.setInt(4, videojuego.getHorasJugadas());
            ps.setString(5, videojuego.getEstado());
            ps.setInt(6, videojuego.getId());
            ps.execute();
            return true;
        } catch (Exception e) {
            System.out.println("Error al modificar el videojuego: " + e.getMessage());
        } finally {
            try {
                con.close();
                ;
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }


        return false;
    }

    @Override
    public boolean eliminarVideoJuego(VideoJuego videoJuego) {
        PreparedStatement ps;
        Connection con = Conexion.getConexion();
        String sql = "DELETE FROM video_juego WHERE id = ?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, videoJuego.getId());
            ps.execute();
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar videojuego: " + e.getMessage());
        } finally {
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }

        return false;
    }
//****              PRUEBAS             ****
//    public static void main(String[] args) {
//        var videoJuego = new VideoJuegoDAO();
//        System.out.println("*** Listar videojuegos ***");
//        var videoJuegos = videoJuego.listarVideojuegos();
//        System.out.println(videoJuegos);
//        System.out.println("Usando forEach: \n");
//        videoJuegos.forEach(System.out::println);
//
//        System.out.println();
//        System.out.println("Consultar videojuego por id: ");
//        var buscarVideoJuegoId = new VideoJuego(3);//aqui tenemos el constructor que recibe un valor
//        var encontrado = videoJuego.buscarVieoJuegoPorId(buscarVideoJuegoId);
//        if (encontrado)
//            System.out.println("videojuego encontrado " + buscarVideoJuegoId);
//        else
//            System.out.println("video juego no encontrado " + buscarVideoJuegoId);
//
//
//        System.out.println();
//        System.out.println("consultar videojuego por genero");
//        var buscarPorGenero = videoJuego.buscarVideoJuegoPorGenero("Accion");
//        buscarPorGenero.forEach(System.out::println);
////
////        //agregar registro
////        System.out.println("nuevo registro: ");
////        var nuevoVideoJuego = new VideoJuego("Gears", "Guerra", "Xbox", 28, "Completado");
////        encontrado = videoJuego.agregarVideoJuego(nuevoVideoJuego);
////        if (encontrado)
////            System.out.println("Se agrego correctamente el videojuego: "+ nuevoVideoJuego);
////        else
////            System.out.println("No se agrego el videojuego: " + nuevoVideoJuego);
//
//        System.out.println("Modificar cliente");
//        var modificarCliente = new VideoJuego(3, " Halo", " Disparos", "Xbox", 21, "Completado");
//        encontrado = videoJuego.modificarVideoJuego(modificarCliente);
//        if (encontrado)
//            System.out.println("video juego modificado: " + modificarCliente);
//        else
//            System.out.println("No se modifico el cliente: " + modificarCliente);
//
//
//        System.out.println("eliminar videojuego");
//        var eliminarVideoJuego = new VideoJuego(1);
//        var eliminado = videoJuego.eliminarVideoJuego(eliminarVideoJuego);
//        if (eliminado)
//            System.out.println("Se elimino correctamente el videojuego:  " + eliminarVideoJuego);
//        else System.out.println("No se pudo eliminar el videojuego: " + eliminarVideoJuego);
//
//        System.out.println("Listar videojuegos");
//        videoJuegos.forEach(System.out::println);
//    }


}
