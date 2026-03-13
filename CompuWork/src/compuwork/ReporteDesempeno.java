package compuwork;

public class ReporteDesempeno {

    private Empleado empleado;
    private int calificacion;

    public ReporteDesempeno(Empleado empleado, int calificacion)
            throws CalificacionInvalidaException {

        if (calificacion < 0 || calificacion > 100) {

            throw new CalificacionInvalidaException(
                    "La calificación debe estar entre 0 y 100");
        }

        this.empleado = empleado;
        this.calificacion = calificacion;
    }

    public void generarReporte() {

        System.out.println("Reporte de Desempeño");
        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Calificación: " + calificacion);
    }
}