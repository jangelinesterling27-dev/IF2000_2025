/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Jange
 */
public class Ejercicios_Semana2_Lab2 {
    import java.util.Scanner;
/*23. Dados 10 números enteros, visualizar la suma de los números pares de la lista. 
¿Cuántos números pares e impares existen?, ¿Cuál es la suma total de los números y 
cuanto es la suma de los impares y los pares por separado?  */ 
public class AnalisidesNumeros {
    public  void AnalisisDeNumeros() {
        Scanner scanner = new Scanner(System.in);
        int sumaPares = 0;
        int sumaImpares = 0;
        int totalPares = 0;
        int totalImpares = 0;
        int sumaTotal = 0;

        System.out.println("Ingrese 10 números enteros:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numero = scanner.nextInt();
            sumaTotal += numero;

            if (numero % 2 == 0) {
                sumaPares += numero;
                totalPares++;
            } else {
                sumaImpares += numero;
                totalImpares++;
            }
        }

        System.out.println("\nAnalisis de los números ingresados:");
        System.out.println("Suma de los números pares: " + sumaPares);
        System.out.println("Suma de los números impares: " + sumaImpares);
        System.out.println("Cantidad de números pares: " + totalPares);
        System.out.println("Cantidad de números impares: " + totalImpares);
        System.out.println("Suma total de todos los números: " + sumaTotal);
      
      
      
        scanner.close();
    
    }
 

}


import java.util.Scanner;
/*17. Calcular e imprimir el resultado de la evaluación de la siguiente funcion: 
F(x)= {x+5, ∀ x > 0 
{X², ∀ x < 0 
{1, x=0  */
public class CalculoFuncion {
    public  void EvaluarFuncion() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un valor para x: ");
        double x = scanner.nextDouble();
        double resultado;

        if (x > 0) {
            resultado = x + 5;
        } else if (x < 0) {
            resultado = Math.pow(x, 2);
        } else {
            resultado = 1;
        }
        System.out.println("El resultado de F(x) es: " + resultado);
        scanner.close();

    }
}

/*25. Calcular la suma de los cuadrados de los 100 primeros números naturales.   */
public class CuadradosNaturales {
    public  void ImprimeLaSumaDeLosCuadradosDeLosPrimeros100NumerosNaturales() {
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            suma += i * i;
        }
        System.out.println("La suma de los cuadrados de los primeros 100 números naturales es: " + suma);
    }
}

import java.util.Scanner;
/*20. Elabore un diagrama de flujo que permita encontrar la ecuación de la recta 
y=mx+b donde M= (Y₀-Y₁)/(X₀-X₁) b=y-mx  */
public class EcuacionRecta {
    public  void EcuacionRectaYMXB() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese las coordenadas del primer punto (x0, y0):");
        System.out.print("x0: ");
        double x0 = scanner.nextDouble();
        System.out.print("y0: ");
        double y0 = scanner.nextDouble();

        System.out.println("Ingrese las coordenadas del segundo punto (x1, y1):");
        System.out.print("x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("y1: ");
        double y1 = scanner.nextDouble();

        if (x0 == x1) {
            System.out.println("La recta es vertical, su ecuación es x = " + x0);
        } else {
            double m = (y1 - y0) / (x1 - x0);
            double b = y0 - m * x0;
            System.out.println("La ecuación de la recta es: y = " + m + "x + " + b);
        }
        scanner.close();
    }
}



import java.util.Scanner;
/*26. Desarrollar el algoritmo necesario para calcular el factorial de un numero entero 
positivo N que responde a la formula;  
N! = 1 * 2 * 3 * 4 *…………………….. (n-1) * n 
Si n es 0 entonces 0!= 1 
Si n es 1 entonces 1!= 1  */
public class Factorial {
  public  void calculoFactorial() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero no negativo, preferiblemente menor que 40: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("El número debe ser no negativo.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }
            System.out.println("El factorial de " + n + " es: " + factorial);
        }
        scanner.close();
    }
}


import java.util.Scanner;
/*19. Realizar un algoritmo que permita intercambiar entre si los valores de dos 
variables A y B.   */
public class IntercambioValores {
    public  void CambiaValores() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el valor de A: ");
        int a = scanner.nextInt();
        System.out.print("Ingrese el valor de B: ");
        int b = scanner.nextInt();

        System.out.println("Valores originales: A = " + a + ", B = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("Valores después del intercambio: A = " + a + ", B = " + b);
        scanner.close();
    }
}


import java.util.Scanner;
/*16. Elabore un DF que reciba del teclado un número e imprima el mes del año al cual 
corresponde ese número.  */
public class Mes {
    public  void NumeroMes () {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número del 1 al 12: ");
        int numeroMes = scanner.nextInt();
        String mes;

        switch (numeroMes) {
            case 1: mes = "Enero"; break;
            case 2: mes = "Febrero"; break;
            case 3: mes = "Marzo"; break;
            case 4: mes = "Abril"; break;
            case 5: mes = "Mayo"; break;
            case 6: mes = "Junio"; break;
            case 7: mes = "Julio"; break;
            case 8: mes = "Agosto"; break;
            case 9: mes = "Septiembre"; break;
            case 10: mes = "Octubre"; break;
            case 11: mes = "Noviembre"; break;
            case 12: mes = "Diciembre"; break;
            default: mes = "Número no válido para un mes."; break;
        }
        System.out.println("El mes correspondiente es: " + mes);
        scanner.close();
    }
}

import java.util.Scanner;
/*15. Programa que lee un numero entero X y otro número entero Ny, calcula la enésima 
potencia de X. X^n  */
public class Potencia {
    public void CalcularPotencia() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la base (X): ");
        int x = scanner.nextInt();
        System.out.print("Ingrese el exponente (N): ");
        int n = scanner.nextInt();
        long resultado = 1;

        if (n == 0) {
            resultado = 1;
        } else {
            for (int i = 0; i < n; i++) {
                resultado *= x;
            }
        }
        System.out.println(x + "^" + n + " = " + resultado);
        scanner.close();
    }
}



import java.util.Scanner;
/*22. Calcular la media (promedio) de una serie de números positivos. El promedio es la 
suma total de los números leídos entre la cantidad de números.   */
public class Promedio {
    public void media() {
        Scanner scanner = new Scanner(System.in);
        double suma = 0;
        int contador = 0;
        double numero;

        System.out.println("Ingrese números positivos para calcular la media. Ingrese un número no positivo para terminar.");
        
        do {
            System.out.print("Ingrese un número: ");
            numero = scanner.nextDouble();
            if (numero > 0) {
                suma += numero;
                contador++;
            }
        } while (numero > 0);

        if (contador > 0) {
            double media = suma / contador;
            System.out.println("La media de los números positivos es: " + media);
        } else {
            System.out.println("No se ingresaron números positivos.");
        }
        scanner.close();
    }
}


import java.util.Scanner;
/*21. Realizar un algoritmo que lea un numero natural K e imprima la suma de todos los 
números naturales que sean menores a él.   */
public class SumaN {
    public  void SumaNaturales() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número natural : ");
        int k = scanner.nextInt();

        if (k <= 1) {
            System.out.println("No hay números naturales menores que " + k + " para sumar.");
        } else {
            int suma = 0;
            for (int i = 1; i < k; i++) {
                suma += i;
            }
            System.out.println("La suma de los números naturales menores que " + k + " es: " + suma);
        }
        scanner.close();
    }
}

/*24. Se desea calcular independientemente la suma de los números pares e impares 
comprendidos entre 1 y 200. */
public class SumaPar {
 public  void SumaNumPar() {
        int sumaPares = 0;
        int sumaImpares = 0;

        for (int i = 1; i <= 200; i++) {
            if (i % 2 == 0) {
                sumaPares += i;
            } else {
                sumaImpares += i;
            }
        }

        System.out.println("Suma de los números pares entre 1 y 200: " + sumaPares);
        System.out.println("Suma de los números impares entre 1 y 200: " + sumaImpares);
    }
}

/*
 * 13. Realizar la suma de todos los números pares entre 2 y 1000. 
 */
public class SumaPares {
    public  void SumadePares() {
        int suma = 0;
        for (int i = 2; i <= 1000; i += 2) {
            suma += i;
        }
        System.out.println("La suma de todos los números pares entre 2 y 1000 es: " + suma);
    }
}


import java.util.Scanner;
/*14. Realizar un algoritmo que permita convertir temperaturas dadas en grados Celsius 
a temperaturas en grados Fahrenheit. F=9/5 (C + 32)  */
public class Temperatura {
    public  void CelciusFahrenheit() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la temperatura en grados Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (9.0 / 5.0) * celsius + 32;
        System.out.println("La temperatura en grados Fahrenheit es: " + fahrenheit);
    }
}


import java.util.Scanner;
/*18. Diseñar un algoritmo que calcule el área de un triángulo en funcion de las 
longitudes de sus lados.  */
public class Triangulo {
    public void MetodoTringulo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la longitud del lado a: ");
        double a = scanner.nextDouble();
        System.out.print("Ingrese la longitud del lado b: ");
        double b = scanner.nextDouble();
        System.out.print("Ingrese la longitud del lado c: ");
        double c = scanner.nextDouble();
        
        // Se valida si es un triángulo válido
        if (a + b > c && a + c > b && b + c > a) {
            double p = (a + b + c) / 2;
            double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
            System.out.println("El área del triángulo es: " + area);
        } else {
            System.out.println("Las longitudes dadas no forman un triángulo válido.");
        }
        
        scanner.close();
    }
}


import java.util.Scanner;
/*27. Calcular el valor máximo de una serie de 10 números */
public class ValorMaximo {
    public  void MaxValor() {
        Scanner scanner = new Scanner(System.in);
        int maximo = Integer.MIN_VALUE;

        System.out.println("Ingrese 10 números enteros:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numero = scanner.nextInt();
            if (numero > maximo) {
                maximo = numero;
            }
        }
        System.out.println("El valor máximo de la serie es: " + maximo);

        scanner.close();
    }
}
}

