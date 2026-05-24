package servicios;

public class CalculadoraDeducciones {

    public static double calcular(double salarioBruto) {

        double saludPension = salarioBruto * 0.04;
        double arl = salarioBruto * 0.01;

        return saludPension + arl;
    }
}