import empleados.*;
import servicios.*;

public class Main {

    public static void main(String[] args) {

        Empleado empleado1 = new EmpleadoAsalariado(
                "Carlos",
                6,
                3500000
        );

        Empleado empleado2 = new EmpleadoPorHoras(
                "Laura",
                2,
                48,
                12000,
                true
        );

        Empleado empleado3 = new EmpleadoPorComision(
                "Andres",
                4,
                2500000,
                22000000,
                0.05
        );

        Empleado empleado4 = new EmpleadoTemporal(
                "Maria",
                1,
                1600000
        );

        Empleado[] empleados = {
                empleado1,
                empleado2,
                empleado3,
                empleado4
        };

        for (Empleado empleado : empleados) {

            double bruto = empleado.calcularSalarioBruto();

            double deducciones =
                    CalculadoraDeducciones.calcular(bruto);

            double neto = bruto - deducciones;

            if (neto < 0) {
                neto = 0;
            }

            System.out.println(
                    "Empleado: " + empleado.nombre
            );

            System.out.println(
                    "Salario Bruto: $" + bruto
            );

            System.out.println(
                    "Deducciones: $" + deducciones
            );

            System.out.println(
                    "Salario Neto: $" + neto
            );

            System.out.println("-------------------");
        }
    }
}