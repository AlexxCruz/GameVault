package game_vault.datos;

import game_vault.dominio.VideoJuego;

import java.util.List;

public interface IVideoJuegoDAO {

    //definimos los metodos del comportamiento DAO
    List<VideoJuego> listarVideojuegos();
    // DAO + BOOLEAN -> Confirmacion de exito
    boolean buscarVieoJuegoPorId(VideoJuego videoJuego);
    //boolean buscarVideoJuegoPorGenero(VideoJuego videoJuego);
    List<VideoJuego> buscarVideoJuegoPorGenero(String genero);
    boolean agregarVideoJuego(VideoJuego videoJuego);
    boolean modificarVideoJuego(VideoJuego videojuego);
    boolean eliminarVideoJuego(VideoJuego videoJuego);

}
