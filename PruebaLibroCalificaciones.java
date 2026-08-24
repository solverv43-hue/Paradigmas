
import java.util.Scanner;

public class PruebaLibroCalificaciones {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones();
        
        LibroCalificaciones miLibroCalificacionesIniciado = new LibroCalificaciones("Programacion II", "Ana Luisa", 4);

        System.out.printf("El nombre inicial del curso es; %s\nElprofesor es: %s\n y Las horas a la semana son: %s\n\n",
        miLibroCalificacionesIniciado.obtenerNombreDelCurso(), 
        miLibroCalificacionesIniciado.obtenerNombreDelProfesor(), 
        miLibroCalificacionesIniciado.obtenerHorasDelCurso()
        );
        System.out.println("Escribe el nombre del curso: ");
        String elNombre = entrada.nextLine();

        System.out.println("Escriba el nombre del profesor: ");
        String elProfe = entrada.nextLine();

        System.out.println("Escriba el numero de horas semanales: ");
        int horasSemana = entrada.nextInt();

        System.out.println("");

        miLibroCalificaciones.establecerParametrosDelCurso(elNombre, elProfe, horasSemana);

        miLibroCalificaciones.mostrarMensaje(elNombre, elProfe, horasSemana);
        entrada.nextLine();

        System.out.println("vamos a cambiar los valores del objeto mLCIniciado ");

        System.out.println("escriba el nuevo nombre del curso");
        elNombre = entrada.nextLine();

        System.out.println("Escriba el nuevo nombre del profesor: ");
        elProfe = entrada.nextLine();
        
        System.out.println("Escriba la nueva cantidad de horas semanales: ");
        horasSemana = entrada.nextInt();

        miLibroCalificacionesIniciado.establecerParametrosDelCurso(elNombre, elProfe, horasSemana);
        miLibroCalificacionesIniciado.mostrarMensaje(elNombre, elProfe, horasSemana);

}
}