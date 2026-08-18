package game_vault.presentacion;

import game_vault.datos.IVideoJuegoDAO;
import game_vault.datos.VideoJuegoDAO;
import game_vault.dominio.VideoJuego;

import java.util.Scanner;

public class GameVaultApp {
    public static void main(String[] args) {
        gameVaultApp();

    }

    private static void gameVaultApp() {
        var salir = false;
        var consola = new Scanner(System.in);
        //se crea un objeto de la clase VideoJuegoDAO

        IVideoJuegoDAO videoJuegoDao = new VideoJuegoDAO();
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(consola, opcion, videoJuegoDao);


            } catch (Exception e) {
                System.out.println("Error al ejecutar opciones: " + e.getMessage());
            }
            System.out.println(); //salto del linea, para cuando se itere no este junto
        }

    }

    private static int mostrarMenu(Scanner consola) {
        System.out.print("""
                *** ZONA FIT (GYM) ***
                1. LISTAR 
                2. AGREGAR
                3. BUSCAR POR ID
                4. BUSCAR POR GENERO
                5. MODIFICAR VIDEOJUEGO
                6. ELIMINAR VIDEOJUEGO
                7. SALIR
                ELIJE UNA OPCION:\s""");
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutarOpciones(Scanner consola, int opcion
            , IVideoJuegoDAO videoJuegoDAO) {

        var salir = false;
        switch (opcion) {
            case 1 -> {//listar videojuegos
                System.out.println("------ LISTAR VIDEOJUEGOS ------ ");
                var videojuegos = videoJuegoDAO.listarVideojuegos();
                videojuegos.forEach(System.out::println);

            }
            case 2 -> {//agregar registro
                System.out.println("------ AGREGAR VIDEOJUEGO ------");
                System.out.print("Nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Genero: ");
                var genero = consola.nextLine();
                System.out.print("Plataforma: ");
                var plataforma = consola.nextLine();
                System.out.print("Horas Jugadas: ");
                var horasJugadas = Integer.parseInt(consola.next());
                consola.nextLine(); //jalamos el salto de linea
                System.out.print("Estado: ");
                var estado = consola.nextLine();

                //creamos el objeto
                var videoJuego = new VideoJuego(nombre, genero, plataforma, horasJugadas, estado);
                var agregado = videoJuegoDAO.agregarVideoJuego(videoJuego);
                if (agregado)
                    System.out.println("VideoJuego agregado: " + videoJuego);
                else
                    System.out.println("VideoJuego no agregado: " + videoJuego);

            }
            case 3 -> {//buscar videojuego por id
                System.out.print("Introduce el id del ieojuego a buscar: ");
                var idVideoJuego = Integer.parseInt(consola.nextLine());
                var videojueego = new VideoJuego(idVideoJuego);// se usa la clase entidad, ya que interactuamos con ella
                var encontrado = videoJuegoDAO.buscarVieoJuegoPorId(videojueego);
                if (encontrado)
                    System.out.println("VideoJuego enontrado: " + videojueego);
                else
                    System.out.println("Videojuego no encontrado: " + videojueego);


            }
            case 4 -> {
                //buscar videojuego por genero
                System.out.print("Introduce el genero del videojuego: ");
                var generoVideojuego = consola.nextLine();
                var videoJuego = new VideoJuego(generoVideojuego);
                var videoJuegos = videoJuegoDAO.buscarVideoJuegoPorGenero(generoVideojuego);
                videoJuegos.forEach(System.out::println);


            }
            case 5 -> {//MODIFICAR VIDEOJUEGO
                System.out.println("------ MODIFICAR VIDEOJUEGO ------");
                System.out.print("Id videojuego: ");
                var idVideoJuego = Integer.parseInt(consola.nextLine());
                System.out.print("Nombre: ");
                var nombre = consola.nextLine();
                System.out.print("Genero: ");
                var genero = consola.nextLine();
                System.out.print("Plataforma: ");
                var plataforma = consola.nextLine();
                System.out.print("Horas Jugadas: ");
                var horasJugadas = Integer.parseInt(consola.next());
                consola.nextLine(); //jalamos el salto de linea
                System.out.print("Estado: ");
                var estado = consola.nextLine();

                //creamos el objeto a modificar
                var videoJuego = new VideoJuego(nombre, genero, plataforma,horasJugadas, estado);
                var modificado = videoJuegoDAO.modificarVideoJuego(videoJuego);
                if (modificado)
                    System.out.println("VideoJuego modificado: " + videoJuego);
                else
                    System.out.println("VideoJuego no modificado: " + videoJuego);

            }
            case 6 -> {//eliminar registro
                System.out.println("------ ELIMINAR VIDEOJUEGO ------");
                System.out.print("Id videojuego a eliminar: ");
                var idVideoJuego = Integer.parseInt(consola.nextLine());
                var videoJuego = new VideoJuego(idVideoJuego);
                var eliminado = videoJuegoDAO.eliminarVideoJuego(videoJuego);
                if (eliminado)
                    System.out.println("VideoJuego eliminado: " + videoJuego);
                else
                    System.out.println("VideoJuego no eliminado: " + videoJuego);


            }
            case 7 -> {//salir
                System.out.println("HASTA PRONTO!");
                salir = true;
            }
            default -> System.out.println("Opcion no reconocida: " + opcion);
        }

        return salir;

    }


}
