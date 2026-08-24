import java.util.Scanner;

public class PruebaLibroCalificaciones {
    
    public static void main( String args[] ) {
        
      
        Scanner entrada = new Scanner( System.in );
        
    
        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones();
        
        LibroCalificaciones miLibroCalificacionesIniciado = new LibroCalificaciones(
            "Programacion II", "Ana Luisa", 4);
            
        
        System.out.printf( "El nombre inicial del curso: %s\nEl profesor es: %s\ny las horas a la semana son: %d\n",
            miLibroCalificacionesIniciado.getNombreDelCurso(), miLibroCalificacionesIniciado.getNombreDelProfesor(),
            miLibroCalificacionesIniciado.getHorasDelCurso());
            
        // pide y lee el nombre del curso
        System.out.println( "\nEscriba el nombre del curso:" );
        String elNombre = entrada.nextLine(); // lee una linea de texto
        
        // pide y lee el nombre del profesor
        System.out.println( "Escriba el nombre del profesor:" );
        String elProfe = entrada.nextLine(); // lee una linea de texto
        
        // pide y lee las horas del curso 
        System.out.println( "Escriba la cantidad de horas por semana del curso:" );
        int horasSemana = entrada.nextInt(); 
        
    
        miLibroCalificaciones.setParametrosDelCurso(elNombre, elProfe, horasSemana);
        miLibroCalificaciones.mostrarMensaje();
        
        entrada.nextLine();
        
        System.out.println("\nVamos a cambiar los valores del objeto mLCIniciado");
        
        System.out.println( "Escriba el nuevo nombre del curso para el objeto mLCIniciado:" );
        elNombre = entrada.nextLine();
        
        // pide y lee el nombre del profesor
        System.out.println( "Escriba el nuevo nombre del profesor para el objeto mLCIniciado:" );
        elProfe = entrada.nextLine();
        
        // pide y lee las horas del curso
        System.out.println( "Escriba las nueva cantidad de horas por semana del curso para el objeto mLCIniciado:" );
        horasSemana = entrada.nextInt();
        
        miLibroCalificacionesIniciado.setParametrosDelCurso( elNombre, elProfe, horasSemana );
        
        miLibroCalificacionesIniciado.mostrarMensaje();
        
    }
    
} 