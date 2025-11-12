public class Personal extends Persona implements MiembroUniversidad{
    private String departamento;
    private String puesto;
    private String fechaIngreso;


    public Personal(String departamento, String puesto, String fechaIngreso, String nombre, String apellido, int edad, String documento) {
        super(nombre, apellido, edad, documento);
        this.setDepartamento(departamento);
        this.setPuesto(puesto);
        this.setFechaIngreso(fechaIngreso);
    }
    public String getDepartamento(){
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    public String getPuesto() {
        return puesto;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public String getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public String toString() {
        return "Personal: " + getNombre() + " " + getApellido() + ", Departamento: " + getDepartamento() + ", Puesto: " + getPuesto() + ", Fecha de Ingreso: " + getFechaIngreso();
    }

    @Override
    public String obtenerRol() {
        return "Personal Administrativo";
    }
    @Override
    public String obtenerInformacionCompleta() {
         return "Rol: " + this.obtenerRol() + " | " + this.toString();
    }
}
