package empleados;

public class EmpleadoPorComision extends Empleado {

    private double salarioBase;
    private double ventas;
    private double porcentajeComision;

    public EmpleadoPorComision(String nombre,
                               int antiguedad,
                               double salarioBase,
                               double ventas,
                               double porcentajeComision) {

        super(nombre, antiguedad);

        if (ventas < 0) {
            throw new IllegalArgumentException(
                "Las ventas no pueden ser negativas"
            );
        }

        this.salarioBase = salarioBase;
        this.ventas = ventas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSalarioBruto() {

        double salario = salarioBase
                + (ventas * porcentajeComision);

        if (ventas > 20000000) {
            salario += ventas * 0.03;
        }

        salario += 1000000;

        return salario;
    }
}