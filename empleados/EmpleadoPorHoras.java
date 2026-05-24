package empleados;

public class EmpleadoPorHoras extends Empleado {

    private double horasTrabajadas;
    private double tarifaHora;
    private boolean fondoAhorro;

    public EmpleadoPorHoras(String nombre,
                            int antiguedad,
                            double horasTrabajadas,
                            double tarifaHora,
                            boolean fondoAhorro) {

        super(nombre, antiguedad);

        if (horasTrabajadas < 0) {
            throw new IllegalArgumentException(
                "Las horas trabajadas no pueden ser negativas"
            );
        }

        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
        this.fondoAhorro = fondoAhorro;
    }

    @Override
    public double calcularSalarioBruto() {

        double salario;

        if (horasTrabajadas <= 40) {
            salario = horasTrabajadas * tarifaHora;
        } else {

            double normales = 40 * tarifaHora;
            double extras = (horasTrabajadas - 40)
                    * (tarifaHora * 1.5);

            salario = normales + extras;
        }

        if (antiguedad > 1 && fondoAhorro) {
            salario += salario * 0.02;
        }

        return salario;
    }
}