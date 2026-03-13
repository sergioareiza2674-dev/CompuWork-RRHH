package compuwork;

public class Main {

    public static void main(String[] args) {

        System.out.println("Sistema CompuWork iniciado");

        Empleado emp1 = new Empleado(1, "Carlos", "Permanente", 3000000);

        Departamento dep = new Departamento("Recursos Humanos");

        try {

            dep.agregarEmpleado(emp1);
            dep.agregarEmpleado(emp1);

        } catch (EmpleadoYaExisteException e) {

            System.out.println("Error: " + e.getMessage());
        }

        try {

            ReporteDesempeno r1 = new ReporteDesempeno(emp1, 90);
            r1.generarReporte();

        } catch (CalificacionInvalidaException e) {

            System.out.println("Error: " + e.getMessage());
        }

        dep.mostrarEmpleados();
    }
}