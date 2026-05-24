package empleados;

public class EmpleadoTemporal extends Empleado {

    private double salarioMensual;

    public EmpleadoTemporal(String nombre,
                            int antiguedad,
                            double salarioMensual) {

        super(nombre, antiguedad);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSalarioBruto() {
        return salarioMensual;
    }
}