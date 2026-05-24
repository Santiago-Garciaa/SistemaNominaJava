package empleados;

public class EmpleadoAsalariado extends Empleado {

    private double salarioMensual;

    public EmpleadoAsalariado(String nombre,
                              int antiguedad,
                              double salarioMensual) {

        super(nombre, antiguedad);
        this.salarioMensual = salarioMensual;
    }

    @Override
    public double calcularSalarioBruto() {

        double bono = 0;

        if (antiguedad > 5) {
            bono = salarioMensual * 0.10;
        }

        return salarioMensual + bono + 1000000;
    }
}