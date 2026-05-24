package tests;

import empleados.EmpleadoPorHoras;

public class NominaTest {

    public static void main(String[] args) {

        System.out.println("INICIO DE PRUEBAS");

        EmpleadoPorHoras empleado =
                new EmpleadoPorHoras(
                        "Carlos",
                        2,
                        48,
                        12000,
                        false
                );

        double salarioCalculado =
                empleado.calcularSalarioBruto();

        double salarioEsperado = 624000;

        System.out.println(
                "Salario esperado: $" + salarioEsperado
        );

        System.out.println(
                "Salario calculado: $" + salarioCalculado
        );

        if (salarioCalculado == salarioEsperado) {

            System.out.println(
                    "RESULTADO: PRUEBA EXITOSA"
            );

        } else {

            System.out.println(
                    "RESULTADO: ERROR EN EL CALCULO"
            );
        }

        System.out.println("FIN DE PRUEBAS");
    }
}