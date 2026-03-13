package compuwork;

public class Empleado {

    private int id;
    private String nombre;
    private String tipo;
    private double salario;

    public Empleado(int id, String nombre, String tipo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarEmpleado() {

        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Salario: " + salario);
        System.out.println("---------------------");
    }
}