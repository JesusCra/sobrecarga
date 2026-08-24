public class LibroCalificaciones
{
    private String nombreDelCurso, nombreDelProfesor;
    private int horasDelCurso;
    
    public LibroCalificaciones(){
        
    }

    public LibroCalificaciones(String nombre, String profesor, int horas){
        this.nombreDelCurso = nombre;
        this.nombreDelProfesor = profesor;
        this.horasDelCurso = horas;
    }

    public void setParametrosDelCurso( String nombre, String profesor,
     int horas )
    {
        nombreDelCurso = nombre;
        nombreDelProfesor = profesor;
        horasDelCurso = horas; // almacena el nombre del curso
    }

    //metodo para obtener el nombre del curso
    public String getNombreDelCurso( )
    {
        return nombreDelCurso;
    } 

    public String getNombreDelProfesor( )
    {
        return nombreDelProfesor;
    }

    public int getHorasDelCurso( )
    {
        return horasDelCurso;
    }

    public void setHorasDelCurso(int horasDelCurso) {
        this.horasDelCurso = horasDelCurso;
    }

    public void setNombreDelCurso(String nombreDelCurso ) {
        this.nombreDelCurso = nombreDelCurso;
    }

    public void setNombreDelProfesor(String nombreDelProfesor) {
        this.nombreDelProfesor = nombreDelProfesor;
    }





    
    public void mostrarMensaje()
    {
        //esta instruccion llama a obtenerNombreDelCurso para obtener el
        //nombre del curso que representa este LibroCalificaciones3
        System.out.printf( "Bienvenido al libro de calificaciones para\n%s!\n",
           getNombreDelCurso());
        System.out.printf( "Tu profesor asignado es: %s\n",
           getNombreDelProfesor());
        System.out.printf( "Tienes %d horas a la semana\n",
           getHorasDelCurso());
        
    }
} 