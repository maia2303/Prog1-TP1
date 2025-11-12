
public class Carrera {
    private String nombreCarrera;
    private Estudiante estudiantes[]; //array estudiantes
    private int cantEstudiantes;

    public Carrera (String nombreCarrera, int cantEstudiantes) { //constructor
        this.setNombreCarrera(nombreCarrera);
        this.estudiantes = new Estudiante[cantEstudiantes];
        this.cantEstudiantes = 0;
    }

    public String getNombreCarrera(){
        return nombreCarrera;
    }
    public void setNombreCarrera(String nombreCarrera){
        if(nombreCarrera == null || nombreCarrera.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
        } else {
            this.nombreCarrera = nombreCarrera;
        }
    }
    public int getCantEstudiantes(){
        return cantEstudiantes;
    }
    public void agregarEstudiante(Estudiante estudiante){ 
        if (this.cantEstudiantes < this.estudiantes.length){
            this.estudiantes[this.cantEstudiantes] = estudiante;
            this.cantEstudiantes++;
            System.out.println("Estudiante " + estudiante.getNombre() + " inscripto en la carrera" + this.nombreCarrera + " ✅");
        } else {
            System.out.println("La carrera " + this.nombreCarrera + " ha alcanzado el máximo de inscriptos.");
        }
    }
    public void listarEstudiantes() { 
        if (cantEstudiantes == 0) {
            System.out.println("No hay estudiantes inscriptos en " + this.nombreCarrera + ".");
            return;
        } else {
            System.out.println("Estudiantes inscriptos en " + this.nombreCarrera + ":");
            for(int i = 0; i < this.cantEstudiantes; i++){
                Estudiante e = estudiantes[i];
                System.out.println("Estudiante " + e.getNombre() + "  " + e.getApellido() + "\n Edad: " + e.getEdad() + "\n -Promedio: " + String.format("%.2f", e.getPromedio()));
            }
        }
    }
    public Estudiante buscarEstudiante(String nombreBuscar) {
        if (nombreBuscar == null || nombreBuscar.trim().isEmpty()) {
            System.out.println("Debe escribir un nombre para buscar.");
            return null;            
        } else {
            System.out.println("Buscando estudiante " + nombreBuscar + " en " + getNombreCarrera() + "...");
        }
        for(int i = 0; i < this.cantEstudiantes; i++){
            Estudiante e = estudiantes[i];
            if (e.getNombre().equalsIgnoreCase(nombreBuscar.trim())) { //equal busca a pesar de las minúsculas y mayúsculas
                System.out.println("Estudiante encontrado " + e.getNombre() + " " + e.getApellido());
                return e;
            } 
        }
        System.out.println(" Estudiante " + nombreBuscar + " no encontrado en" + this.getNombreCarrera());
        return null;
    }
    public String toString() {
        return "Carrera: " + getNombreCarrera() + " -Cantidad de estudiantes: " + getCantEstudiantes();
    }
}
