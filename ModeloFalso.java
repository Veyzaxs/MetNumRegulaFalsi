import java.util.Scanner;

//Jose Angel Veyza Torres, Manuel Luna Mendoza
public class ModeloFalso{

    static int grado;
    static double[] coeficientes;
    static int tipo;
    static double constante; 

    public static double f(double x) {

        switch (tipo) {

            case 1:
                double resultado = 0;
                for (int i = 0; i <= grado; i++) {
                    resultado += coeficientes[i] * Math.pow(x, grado - i);
                }
                return resultado;

            case 2: 
                return Math.exp(x) - constante;

            case 3: 
                return Math.sin(x);

            case 4: 
                return Math.cos(x);
        }

        return 0;
    }

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        System.out.println("Bienvenido al metodo de la Regla Falsa");
        System.out.println("Por favor escoge un tipo de funcion:");
        System.out.println("1) Polinomio");
        System.out.println("2) e^x - c");
        System.out.println("3) sen(x)");
        System.out.println("4) cos(x)");
        tipo = leer.nextInt();

        if (tipo == 1) {
            System.out.print("Grado del polinomio: ");
            grado = leer.nextInt();

            coeficientes = new double[grado + 1];

            for (int i = 0; i <= grado; i++) {
                System.out.print("Coeficiente de x^" + (grado - i) + ": ");
                coeficientes[i] = leer.nextDouble();
            }
        }

        if (tipo == 2) {
            System.out.print("Valor de la constante c (e^x - c): ");
            constante = leer.nextDouble();
        }

        double a, b;
        System.out.print("Valor de a: ");
        a = leer.nextDouble();

        System.out.print("Valor de b: ");
        b = leer.nextDouble();

        if (f(a) * f(b) >= 0) {
            System.out.println("No hay raiz en el intervalo, por favor introduce otros valores");
            return;
        }

        double xr = 0;
        double xrAnterior = 0;
        double error = 1;
        double tolerancia = 0.0001;
        int iteracion = 0;
        int maxIter = 100;

        System.out.printf("%-10s %15s %15s %15s %15s\n",
                "Iteracion", "a", "b", "xr", "Error");
        System.out.println("-------------------------------------------------------------------------------");

        while (error > tolerancia && iteracion < maxIter) {

            xrAnterior = xr;

            xr = (a * f(b) - b * f(a)) / (f(b) - f(a));

            if (iteracion > 0) {
                error = Math.abs(xr - xrAnterior);
            }

            iteracion++;

            System.out.printf("%-10d %15.6f %15.6f %15.6f %15.6f\n",
                    iteracion, a, b, xr, error);

            if (Math.abs(f(xr)) < tolerancia) {
                System.out.println("\nRaiz aproximada encontrada en la iteracion " + iteracion);
                break;
            }

            if (f(a) * f(xr) < 0) {
                b = xr;
            } else {
                a = xr;
            }
        }

        System.out.printf("\n Raiz aproximada final: %.6f\n", xr);
    }
}