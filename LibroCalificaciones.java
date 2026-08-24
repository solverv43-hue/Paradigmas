public class LibroCalificaciones {

        private String nombreDelCurso, nombreDelProfesor;
        private int horasDelCurso;

        public LibroCalificaciones(){}

        public LibroCalificaciones(String curso, String profesor, int horas){
        nombreDelCurso = curso;
        this.nombreDelProfesor = profesor;
        this.horasDelCurso = horas;
        }
        public void mostrarMensaje(String curso, String profesor, int horas){
        nombreDelCurso = curso;
        this.nombreDelProfesor = profesor;
        this.horasDelCurso = horas;
        
        System.out.printf("Bienvenido al libro de calificaciones para\n%s\n", obtenerNombreDelCurso());
        System.out.printf("El profesor asignado es %s\n",obtenerNombreDelProfesor());
        System.out.printf("Tienes %d horas a la semana\n", obtenerHorasDelCurso());
        }// fin mostrarmensaje
        
        public void establecerParametrosDelCurso(String curso, String Profesor, int horas){
        nombreDelCurso = curso;
        this.nombreDelProfesor = Profesor;
        this.horasDelCurso = horas;
    
        }//fin establecer parametros del curso

        public String obtenerNombreDelCurso(){
                return nombreDelCurso;
        }
        public String obtenerNombreDelProfesor(){
                return nombreDelProfesor;
        }
        public int obtenerHorasDelCurso(){
                return horasDelCurso;
        }
        public void setNombreDelCurso(String nombreDelCurso){
                this.nombreDelCurso = nombreDelCurso;
        }
        public void setNombreDelProfesor(String nombreDelProfesor){
                this.nombreDelProfesor = nombreDelProfesor;
        }
        public void setHorasDelCurso(int horasDelCurso){
                this.horasDelCurso = horasDelCurso;
        }
}//fin clase
