import java.util.Objects; // Importar Objects para usar en equals y hashCode

public class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String documento;

    public Persona(String nombre, String apellido, int edad,String documento) {
        this.setNombre(nombre);
        this.setApellido(apellido);
        this.setEdad(edad);
        this.setDocumento(documento);
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre){
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
        } else {
         this.nombre = nombre;
        }
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            System.out.println("El apellido no puede estar vacío");
        } else {
           this.apellido = apellido; 
        }   
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (edad > 16) {
            this.edad = edad;
        } else {
           System.out.println("La edad debe ser mayor a 16 años."); 
        }
    }
    public String getDocumento() {
        return documento;
    }
    public void setDocumento(String documento) {
        if (documento == null || documento.trim().isEmpty()) {
            System.out.println("Ingrese un documento");
        } else {
            this.documento = documento;
        }

    }
    public String toString() {
        return "Persona: " + getNombre() + " " + getApellido() + ", Edad: " + getEdad() + ", Documento: " + getDocumento();
    }

    public boolean equals(Object objecto) {
        
        if (this == objecto) {
            return true;
        }    
        if (!(objecto instanceof Persona)) {// Usar 'instanceof' que retorna false si objeto es null
            return false;
        }
        Persona otra = (Persona) objecto; // convertir a Persona
        return Objects.equals(this.documento, otra.documento); // Compara el atributo 'documento' usando Objects.equals
    }
    public int hashCode() {
        return Objects.hash(documento); // hacer el hashCode usando solo el atributo que define la igualdad
    }
}
