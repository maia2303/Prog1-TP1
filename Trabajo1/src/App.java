public class App {
    public static void main(String[] args)  {

       //instanciar universidad
       Universidad miUniversidad = new Universidad ("UNVIME", "GENERAL PAZ 951");
       System.out.println("Universidad creada: " + miUniversidad.getNombre() + ", direccion: " + miUniversidad.getDireccion());

       //Creacion de estudiantes
       Estudiante lucas = new Estudiante("Lucas", "Gomez", 22,"32.567.880", "Programador de Sistemas", 0.0, 5);
        Estudiante lucia = new Estudiante("Lucia", "Suarez", 21, "47.978.891", "Programador de Sistemas", 0.0, 5);
        Estudiante ana = new Estudiante("Ana", "Lucero", 18, "12.345.678", "Programador de Sistemas", 0.0, 5);
        
        //Creacion de profesor
        Profesor carlos = new Profesor("Carlos", "Ramirez", 45, "23.456.789", "Informatica", 20);
        Profesor carla = new Profesor("Carla", "Fernandez", 39, "29.876.543", "Matematica", 15);
        
        //Creacion de personal administrativo
        Personal maria = new Personal("Administracion", "Secretaria", "15/03/2010", "Maria", "Lopez", 38, "34.567.890");
       

        //Agregar miembros a la universidad
        miUniversidad.agregarMiembro(lucas);
        miUniversidad.agregarMiembro(lucia);
        miUniversidad.agregarMiembro(ana);
        miUniversidad.agregarMiembro(carlos);
        miUniversidad.agregarMiembro(maria);
        miUniversidad.agregarMiembro(carla);

        //Asignacion de materias
        Materia prog1 = new Materia("Programacion 1", "P01", 10, 8.0, carla);
        Materia mat1 = new Materia("Matematica 1", "P002", 8, 7.6, carla);
        Materia ing1 = new Materia("Ingles Tecnico 1", "P003", 5, 10.0, carlos);
        Materia bd = new Materia("Base de datos", "P004", 9, 8.5, carlos);

        System.out.println("Asignacion de materias: ");

        lucas.agregarMateria(mat1);
        lucas.agregarMateria(ing1);
        lucas.calcularPromedio();
        lucia.agregarMateria(prog1);
        lucia.agregarMateria(mat1);
        lucia.calcularPromedio();
        ana.agregarMateria(bd);
        ana.calcularPromedio();


        carla.asignarMateria(mat1);
        carla.asignarMateria(prog1);    
        carlos.asignarMateria(ing1);
        carlos.asignarMateria(bd);  
        

        //Lista de todos los miembros de la universidad
        System.out.println("\nListado de miembros de la universidad:");
        miUniversidad.listarMiembros();

        //Busqueda de miembros por rol
        System.out.println("\nBusqueda por Rol:");
        miUniversidad.buscarMiembrosPorRol("Estudiante");

        //Mostrar informacion individual de un miembro
        System.out.println("\nInformacion de Lucas: ");
        System.out.println(lucas.toString());
        
        //Mostrar informacion individual de un miembro
        System.out.println("\nInformacion del Profesor: ");
        System.out.println(carla.toString());


        Estudiante[] estudiantesParaBusqueda = new Estudiante[] {lucas, lucia, ana};
        
        System.out.println("Orden Inicial: " + estudiantesParaBusqueda[0].getApellido() + ", " + estudiantesParaBusqueda[1].getApellido() + ", " + estudiantesParaBusqueda[2].getApellido());
        Estudiante[] estudiantesOrdenados = Universidad.ordenarEstudiantesPorApellido(estudiantesParaBusqueda);
        
        System.out.println("Ordenado Final: " + estudiantesOrdenados[0].getApellido() + ", " + estudiantesOrdenados[1].getApellido() + ", " + estudiantesOrdenados[2].getApellido());
        
        //busqueda binaria
        String apellidoBuscado = "Gomez";
        System.out.println("\nBusqueda Binaria del Apellido: " + apellidoBuscado);
        
        Estudiante encontrado = Universidad.busquedaBinariaEstudiantes(estudiantesOrdenados, apellidoBuscado);
        
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido()); 
        } else {
            System.out.println("Estudiante con apellido '" + apellidoBuscado + "' no encontrado.");
        }
    }
}


