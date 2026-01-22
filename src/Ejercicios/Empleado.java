package Ejercicios;

public class Empleado {
	
	private int id;
    private String nombre;
    private double salario;
    private String area;

    public Empleado(int id, String nombre, double salario, String area) {
        this.id = id;
        this.nombre = nombre;
        this.salario = salario;
        this.area = area;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String toString() {
        return "Empleado [ID=" + id +
               ", Nombre=" + nombre +
               ", Salario=" + salario +
               ", Área=" + area + "]";
    }

}
