public class Materia {
    private String nombreM; //nombre materia
    private String codigoM;
    private int creditos;
    private double calificacion;
    private Profesor profesor;

    public Materia (String nombreM, String codigoM, int creditos, double calificacion, Profesor profesor) {
        this.setNombreM(nombreM);
        this.setCodigoM(codigoM);
        this.setCreditos(creditos);
        this.setCalificacion(calificacion);
        this.setProfesor(profesor);
    }
    public String getNombreM() {
        return nombreM;
    }
    public void setNombreM(String nombreM) {
        if (nombreM == null || nombreM.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
        } else {
         this.nombreM = nombreM;
        }
    }

    public String getCodigoM() {
        return codigoM;
    }
    public void setCodigoM(String codigoM) {
        this.codigoM = codigoM;
    }

    public int getCreditos() {
        return creditos;
    }
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }
    public double getCalificacion() {
        return calificacion;
    }
    public void setCalificacion(double calificacion) {
        if (calificacion >= 0 && calificacion <= 10) {
         this.calificacion = calificacion;   
        } else {
            System.out.println("La calificación debe estar entre 0 y 10");
        }     
    }
    public Profesor getProfesor(){
        return profesor;
    }
    public void setProfesor(Profesor profesor){
        this.profesor = profesor;
    }
    public String toString() {
        return "Materia: " + getNombreM() + " (Código: " + getCodigoM() + "), Créditos: " + getCreditos() + ", Calificación: " + String.format("%.2f", calificacion) + ", Profesor: " + profesor.getNombre();
    }
}
