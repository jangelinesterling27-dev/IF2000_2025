/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Jange
 */
public class Ejercicios_Semana2_Lab1 {
    
 import java.util.Scanner;
/*12) Escribir un algoritmo que calcule el área de un triángulo en función de base y altura */
public class AreaTriangulo {
    public  void areaTriangulo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la base del triángulo:");
        double base = scanner.nextDouble();
        System.out.println("Ingresa la altura del triángulo:");
        double altura = scanner.nextDouble();
        double area = (base * altura) / 2;
        System.out.println("El área del triángulo es: " + area);
        scanner.close();
    }

    
}

import java.util.Scanner;
/*
 5) Hace un DF que lea 2 números: si son iguales que los multiplique, si el primero es mayor que el 
segundo que los reste y si no que los sume. Debe imprimir el resultado final.  
 
 */
public class Calcula2Numeros {
    public  void Calcula2Nums() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        double num1 = scanner.nextDouble();
        System.out.println("Ingresa el segundo número:");
        double num2 = scanner.nextDouble();
        double resultado;

        if (num1 == num2) {
            resultado = num1 * num2;
        } else if (num1 > num2) {
            resultado = num1 - num2;
        } else {
            resultado = num1 + num2;
        }
        System.out.println("El resultado de la operación es: " + resultado);
        scanner.close();
    
    }
}
import java.util.Scanner;
public class DescuentoComputadoras {
    public  void Descuento () {
        Scanner scanner = new Scanner(System.in);
        double precioComputadora = 11000.0;
        double descuento = 0.0;

        System.out.println("Ingresa la cantidad de computadoras a comprar:");
        int cantidad = scanner.nextInt();
        double precioSinDescuento = cantidad * precioComputadora;

        if (cantidad >= 10) {
            descuento = precioSinDescuento * 0.40;
        } else if (cantidad >= 5) {
            descuento = precioSinDescuento * 0.20;
        } else if (cantidad > 0) {
            descuento = precioSinDescuento * 0.10;
        }

        double precioTotal = precioSinDescuento - descuento;
        System.out.println("Cantidad de computadoras compradas: " + cantidad);
        System.out.println("Precio total sin descuento: ₡" + precioSinDescuento);
        System.out.println("Monto del descuento: ₡" + descuento);
        System.out.println("Monto total a pagar: ₡" + precioTotal);

        scanner.close();
    }
}


import java.util.Scanner;
/*11) Diseñe un DF que genere la lista de los números primos, que existen entre el número 2 y un 
número natural N leído del teclado.  */
public class ListaPrimos {
    public  void ListPrimos() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número natural N:");
        int n = scanner.nextInt();

        System.out.println("Números primos entre 2 y " + n + ":");
        for (int i = 2; i <= n; i++) {
            boolean esPrimo = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        scanner.close();
    }
}

import java.util.Scanner;
/*6) Programa que lee un número de notas con valores de 0 a 10, termina cuando se le introduce 
una nota con el valor -1 y nos dice si hubo o no alguna con el valor 10 */
public class Notas {
    public  void Nota10() {
        Scanner scanner = new Scanner(System.in);
        boolean huboDiez = false;
        int nota;

        do {
            System.out.println("Ingresa una nota (0-10) o -1 para terminar:");
            nota = scanner.nextInt();
            if (nota == 10) {
                huboDiez = true;
            }
        } while (nota != -1);

        if (huboDiez) {
            System.out.println("Sí hubo alguna nota con el valor 10.");
        } else {
            System.out.println("No hubo ninguna nota con el valor 10.");
        }
        scanner.close();
    }
}

import java.util.Scanner;
/*9) Diseñar un algoritmo para determinar si un número N es primo (un número es primo si 
únicamente es divisible por el mismo y por la unidad)  */
public class NumeroPrimo {
    public static void NumPrimo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número para saber si es primo:");
        int n = scanner.nextInt();
        boolean esPrimo = true;

        if (n <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }
        if (esPrimo) {
            System.out.println(n + " es un número primo.");
        } else {
            System.out.println(n + " no es un número primo.");
        }
        scanner.close();
    }
}

import java.util.Scanner;

public class Ordena3Numeros {
/*Escriba un algoritmo que lea tres números y los imprima en orden ascendente. */

    public  void TresNumerosOrdenados() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        int a = scanner.nextInt();
        System.out.println("Ingresa el segundo número:");
        int b = scanner.nextInt();
        System.out.println("Ingresa el tercer número:");
        int c = scanner.nextInt();

        int temp;
        if (a > b) {
            temp = a;
            a = b;
            b = temp;
        }
        if (a > c) {
            temp = a;
            a = c;
            c = temp;
        }
        if (b > c) {
            temp = b;
            b = c;
            c = temp;
        }
        System.out.println("Los números en orden ascendente son: " + a + ", " + b + ", " + c);
        scanner.close();
    }
}
import java.util.Scanner;
/*1) Diseñe un DF que reciba un número entero y determine si es par o impar */
public class ParImpar {
    public  void ParImparParaEnteros() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número entero:");
        int numero = scanner.nextInt();
        if (numero % 2 == 0) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }
        scanner.close();
    }
}

import java.util.Scanner;
/*7) Calcular el número de pulsaciones que debe tener una persona por cada 10 segundos de 
ejercicio aeróbico, la formula se aplica de acuerdo al sexo es: 
a. Femenino: numero_pulsaciones = (220 - edad)/10 
b. Masculino: numero_pulsaciones = (210 - edad)/10  */
public class Pulsaciones {
    public  void Pulsc() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu edad:");
        int edad = scanner.nextInt();
        System.out.println("Ingresa tu sexo (F para Femenino, M para Masculino):");
        char sexo = scanner.next().charAt(0);
        double pulsaciones;

        if (sexo == 'F' || sexo == 'f') {
            pulsaciones = (220 - edad) / 10.0;
        } else if (sexo == 'M' || sexo == 'm') {
            pulsaciones = (210 - edad) / 10.0;
        } else {
            System.out.println("Sexo no reconocido.");
            return;
        }
        System.out.println("El número de pulsaciones por cada 10 segundos es: " + pulsaciones);
   
    }
}

/*3) Diseñar un DF que imprima y sume la serie de números 3, 6, 9, 12, 15, … ,99  */
public  class SumaSerie {
    public  void SumSerie() {
        int suma = 0;
        System.out.println("Serie de números:");
        for (int i = 3; i <= 99; i += 3) {
            System.out.print(i + " ");
            suma += i;
        }
        System.out.println("\nLa suma total de la serie es: " + suma);
    }
} 
    
   import java.util.Scanner;
/* 8) Calcular la utilidad que un trabajador recibe en el reparto anual de utilidades si este se le asigna 
como un porcentaje de su salario mensual que depende de su antigüedad en la empresa de 
acuerdo con la siguiente tabla: 
Tiempo:                                                        
Menos de 1 año                                          
1 año o más y menos de 2 años               
2 años o más y menos de 5 años             
5 años o más y menos de 10 años           
10 años o más                                              
Utilidad: 
5% del salario 
7% del salario 
10% del salario 
15% del salario 
20% del salario 
 */
public class utilidadeAntiguedad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu salario mensual:");
        double salario = scanner.nextDouble();
        System.out.println("Ingresa tu antigüedad en años:");
        int antiguedad = scanner.nextInt();
        double utilidad;

        if (antiguedad < 1) {
            utilidad = salario * 0.05;
        } else if (antiguedad >= 1 && antiguedad < 2) {
            utilidad = salario * 0.07;
        } else if (antiguedad >= 2 && antiguedad < 5) {
            utilidad = salario * 0.10;
        } else if (antiguedad >= 5 && antiguedad < 10) {
            utilidad = salario * 0.15;
        } else {
            utilidad = salario * 0.20;
        }
        System.out.println("La utilidad que recibirás es de: ₡" + utilidad);
        scanner.close();
    }
 
}
import java.util.Scanner;
/*2) Hacer un DF que calcula e imprime el valor absoluto de un número.  */
public class ValorAbsoluto {
     public  void ValorAbsolutoNum() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número:");
        double numero = scanner.nextDouble();
        double valorAbsoluto;
        if (numero >= 0) {
            valorAbsoluto = numero;
        } else {
            valorAbsoluto = -numero;
        }
        System.out.println("El valor absoluto es: " + valorAbsoluto);
        scanner.close();
    }
}




}
