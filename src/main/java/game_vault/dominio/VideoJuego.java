package game_vault.dominio;

import java.util.Objects;

public class VideoJuego {
    private int id;
    private String nombre;
    private String genero;
    private String plataforma;
    private int horas_jugadas;
    private String estado;

    public VideoJuego(){
        //constructor vacio
    }
    public VideoJuego(int id){//eliminar un videojuego
        this.id = id;
    }
    public VideoJuego(String genero){
        this.genero = genero;
    }

    public VideoJuego(String nombre, String genero, String plataforma, int horasJugadas, String estado  ){//insercion de un videojuego
        this.nombre = nombre;
        this.genero = genero;
        this.plataforma = plataforma;
        this.horas_jugadas = horasJugadas;
        this.estado = estado;
    }

    public VideoJuego(int id, String nombre, String genero, String plataforma, int horasJugadas, String estado){//consultar o recuperar videojuego
    //encadenamiento de constructores para no repetir codigo
        this(nombre, genero, plataforma, horasJugadas,estado);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getHorasJugadas() {
        return horas_jugadas;
    }

    public void setHorasJugadas(int horas_jugadas) {
        this.horas_jugadas = horas_jugadas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "VideoJuego{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", genero='" + genero + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", horasJugadas=" + horas_jugadas +
                ", estado='" + estado + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VideoJuego that = (VideoJuego) o;
        return id == that.id && horas_jugadas == that.horas_jugadas && Objects.equals(nombre, that.nombre) && Objects.equals(genero, that.genero) && Objects.equals(plataforma, that.plataforma) && Objects.equals(estado, that.estado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, genero, plataforma, horas_jugadas, estado);
    }
}
