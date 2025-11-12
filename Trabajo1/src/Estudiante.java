public class Estudiante extends Persona implements MiembroUniversidad {
   private String carrera;
   private double promedio;
   //relación de estudiante con materia
   private Materia[] materias; //array materias
   private int cantMaterias;
   


    public Estudiante (String nombre, String apellido, int edad, String documento, String carrera, double promedio, int cantMaterias) { //constructor con parámetros
        super(nombre,apellido,edad,documento);
        this.setCarrera(carrera);
        this.setPromedio(promedio);
        this.cantMaterias = 0;
        this.materias = new Materia [5]; 
    }  

   

    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
          this.promedio = promedio;  
        } else {
            System.out.println("El promedio debe estar entre 0 y 10.");
        }
        
    }
    
    public void agregarMateria(Materia materia){
        if (this.cantMaterias < this.materias.length) {
            this.materias[this.cantMaterias] = materia;
            this.cantMaterias++;
            System.out.println("Materia agregada " + materia.getNombreM());
        } else {
            System.out.println("No se pueden agregar más materias");
        }
      
    }

    public double calcularPromedio(){
        double sumaCalif = 0.0;
        if(this.cantMaterias == 0){
            System.out.println("No hay materias registradas para calcular el promedio");
            return 0.0;
        } else {
            for (int i = 0; i < this.cantMaterias; i++) {
                sumaCalif += this.materias[i].getCalificacion();
            }
        }
        double newPromedio = sumaCalif / this.cantMaterias;
        this.setPromedio(newPromedio);
        return newPromedio;
    }
    public String toString() {
        return "Estudiante: " + getNombre() + " " + getApellido() + ", Carrera: " + getCarrera() + ", Promedio: " + String.format("%.2f", promedio);
    }

    //método recursivo
    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
    
    if (indice >= materias.length) { //si el índice llega al final del arreglo, la suma restante es 0
        return 0.0;
    }
    
    
    return materias[indice].getCalificacion() + 
           calcularPromedioRecursivo(materias, indice + 1); 
    } //retorna la calificación actual + el resultado de la llamada para el resto.
    
    //metodo iterativo es mejor para recorridos lineales
    public double calcularPromedioIterativo() {
    double sumaCalif = 0.0;
    if (this.cantMaterias == 0) {
        return 0.0;
    }
    for (int i = 0; i < this.cantMaterias; i++) {
        sumaCalif += this.materias[i].getCalificacion();
    }
    double newPromedio = sumaCalif / this.cantMaterias;
    this.setPromedio(newPromedio);
    return newPromedio;
    }
    
    @Override
    public String obtenerRol() {
        return "Estudiante";
    }
    @Override
    public String obtenerInformacionCompleta() {
        return "Rol: " + this.obtenerRol() + " | " + this.toString();
    }

}



