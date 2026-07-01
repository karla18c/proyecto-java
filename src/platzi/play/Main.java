package platzi.play;

import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Usuario;

import java.util.Scanner;

public class Main {
    static void main(String[] args) { //esto permite ejecutar el proyecto
        System.out.println("PLATZI PLAY 🍿"); //imprimir en consola
        //sout permite dar sigerencias de codigos que necesitas
        //permite capturar elementos d econsola y utilizarlos despues

        Pelicula pelicula = new Pelicula();
        pelicula.titulo = "El señor de los anillos";
        pelicula.anioEstreno = 2001;
        pelicula.genero = "fantasia";
        pelicula.calificar(4.7);

        Usuario usuario = new Usuario();
        usuario.nombre = "Juan";

        usuario.ver(pelicula);



//        Scanner scanner = new Scanner(System.in); //permite ver y verificar lo de la consola
//        System.out.println("cual es tu nombre?");
//        String nombre = scanner.nextLine(); //declara la variable nombre como string
//
//        System.out.println("Hola "+  nombre + ", esto es platzi play");
//
//        System.out.println(nombre + " cuantos años tienes?");
//        int edad = scanner.nextInt(); //declarae la variable entera
//
//        System.out.println(nombre + ", puedes ver contenido + " + edad);
    }
}
