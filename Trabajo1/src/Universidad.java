import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private String direccion;
    private List<MiembroUniversidad> miembrosUniversidad;
   
    public Universidad (String nombre, String direccion) { // Constructor con parámetros
        this.setNombre(nombre);
        this.setDireccion(direccion);
        this.miembrosUniversidad = new ArrayList<>(); //iniciar la lista
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
        } else {
            this.nombre = nombre;
        }
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        if(direccion == null || direccion.trim().isEmpty()) {
            System.out.println("La dirección no puede estar vacia.");
        } else {
            this.direccion = direccion;
        }
    } 
    public void agregarMiembro(MiembroUniversidad miembro) {
        if ( (miembro != null)) {
            this.miembrosUniversidad.add(miembro);
            System.out.println("Miembro agregado: " + miembro.obtenerRol() + "  " + ((Persona)miembro).getNombre() + ".");
        } else {
            System.out.println("No se puede agregar un miembro nulo.");
        }
    }
    public void listarMiembros() {
        System.out.println("Miembros de la Universidad ");
        if (this.miembrosUniversidad.isEmpty()) {
            System.out.println("La lista de miembros esta vacia.");
            return;
        }
        for (MiembroUniversidad miembro : this.miembrosUniversidad) {
            System.out.println(miembro.obtenerInformacionCompleta());
        }
    }
    public void buscarMiembrosPorRol(String rolBuscado) {
        System.out.println("\n--- Buscando: " + rolBuscado.toUpperCase() + " ---");
        boolean encontrado = false;

        for (MiembroUniversidad miembro : this.miembrosUniversidad) {
            if (miembro.obtenerRol().equalsIgnoreCase(rolBuscado)) {
                System.out.println(miembro.obtenerInformacionCompleta());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron miembros con el rol: " + rolBuscado);
        }
    }
    public static int contarEstudiantesRecursivo(Estudiante[] estudiantes, String carrera, int indice) {
        if (indice >= estudiantes.length) { //si el índice llega al final del arreglo, la cuenta es 0.
        return 0;
        }
        int contador = 0;
        if (estudiantes[indice] != null && estudiantes[indice].getCarrera().equalsIgnoreCase(carrera)) {
        contador = 1; // suma 1 si coincide
        } 
        return contador + contarEstudiantesRecursivo(estudiantes, carrera, indice + 1); 
    }


    public int contarEstudiantesIterativo(Estudiante[] estudiantes, String carrera) {
        int contador = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null && estudiantes[i].getCarrera().equalsIgnoreCase(carrera)) {
            contador++;
            }
        }
        return contador;
    }

    public static Estudiante buscarEstudianteRecursivo(Estudiante[] estudiantes, String documento, int indice) {
        if (indice >= estudiantes.length) {
            return null; //en caso de que el estudiante no sea encontrado, el indice llega al final del arreglo
        }

        if (estudiantes[indice] != null && estudiantes[indice].getDocumento().equals(documento)) {
            return estudiantes[indice];//si el estudiante es encontrado, el índice actual coincide con el documento
        }
    
    
        return buscarEstudianteRecursivo(estudiantes, documento, indice + 1);//llamar a la función para buscar en el resto del arreglo.
    }

    public Estudiante buscarEstudianteIterativo(Estudiante[] estudiantes, String documento) {
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null && estudiantes[i].getDocumento().equals(documento)) {
                return estudiantes[i]; // retorna al encontrarlo
            }
        }
        return null; // no encontrado después de recorrer todo el arreglo
    }

    public static Estudiante[] ordenarEstudiantesPorApellido(Estudiante[] estudiantes) {
        if (estudiantes == null) {
            return null;
        }
        int n = estudiantes.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMin = i;
            for (int j = i + 1; j < n; j++) {
                if (estudiantes[j].getApellido().compareTo(estudiantes[indiceMin].getApellido()) < 0) {
                    indiceMin = j;
                }
            }
            if (indiceMin != i) {
                Estudiante temp = estudiantes[i];
                estudiantes[i] = estudiantes[indiceMin];
                estudiantes[indiceMin] = temp;
            }
        }
        return estudiantes;
    }

    public static Estudiante busquedaBinariaEstudiantes(Estudiante[] estudiantes, String apellido) {
        if (estudiantes == null) {
            return null;
        }
        int inicio = 0;
        int fin = estudiantes.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2; 
            int comparacion = apellido.compareTo(estudiantes[medio].getApellido());
            if (comparacion == 0) {
                return estudiantes[medio];
            } else if (comparacion < 0) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }
        return null; 
    }
    
}