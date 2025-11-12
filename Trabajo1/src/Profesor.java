public class Profesor extends Persona implements MiembroUniversidad {
    private String especialidad;
    private int aniosExperiencia;
    private Materia [] materiasAsignadas;
    private int cantMateriasAsignadas;

    public Profesor (String nombre, String apellido, int edad, String documento, String especialidad, int aniosExperiencia) {
        super(nombre, apellido, edad, documento);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.materiasAsignadas = new Materia[5];
        this.cantMateriasAsignadas = 0;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            System.out.println("Ingrese la especialidad.");
        } else {
            this.especialidad = especialidad;
        }
    }
    public int getAniosExperiencia(){
        return aniosExperiencia;
    }
    public void setAAniosExperiencia(int aniosExperiencia) {
        if (aniosExperiencia > 0) {
            this.aniosExperiencia = aniosExperiencia;
        } else {
            System.out.println("Ingrese un numero válido "); 
        }
    }
    public Materia[] getMateriasAsignadas() {
        return materiasAsignadas;
    }
    public void setMateriasAsignadas(Materia[] materiasAsignadas) {
      this.materiasAsignadas = materiasAsignadas;
    }
    public int getCantMateriasAsignadas() {
        return cantMateriasAsignadas;
    }
    
    public void asignarMateria (Materia materia) {
        if (this.cantMateriasAsignadas < this.materiasAsignadas.length) {
            this.materiasAsignadas[this.cantMateriasAsignadas] = materia;
            this.cantMateriasAsignadas++;
            System.out.println("Materia asignada: " + materia.getNombreM() + " al profesor " + getNombre());
        } else{
            System.out.println("El profesor " + getNombre() + " no puede tener más materias asignadas.");
            
        }
    }
    public String toString() {
        return "Profesor: " + getNombre() + " " + getEspecialidad() + ", años de experiencia: " + getAniosExperiencia();
    }

    @Override
    public String obtenerRol() {
        return "Profesor";
    }
    @Override
    public String obtenerInformacionCompleta() {
         return "Rol: " + this.obtenerRol() + " | " + this.toString();
    }
    
}
