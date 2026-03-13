package compuwork;

import java.util.ArrayList;

public class Departamento {

    private String nombre;
    private ArrayList<Empleado> empleados;

    public Departamento(String nombre) {
        this.nombre = nombre;
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado e) throws EmpleadoYaExisteException {

        for (Empleado emp : empleados) {

            if (emp.getId() == e.getId()) {

                throw new EmpleadoYaExisteException(
                        "El empleado con ID " + e.getId() + " ya existe");
            }
        }

        empleados.add(e);
    }

    public void mostrarEmpleados() {

        System.out.println("Departamento: " + nombre);

        for (Empleado e : empleados) {
            e.mostrarEmpleado();
        }
    }
}