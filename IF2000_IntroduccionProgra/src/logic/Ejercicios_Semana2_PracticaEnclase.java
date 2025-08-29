/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author Jange
 */
public class Ejercicios_Semana2_PracticaEnclase {
    
    
    import java.util.Random;
/*E. Realice un algoritmo que genere 100 números enteros en forma aleatoria y se almacenen en un 
Arreglo de tamaño 100 y luego ordenar descendentemente el mismo, al final deberá realizar la 
impresión del arreglo para mostrar el resultado. */
public class Aleatorio100 {

    public int[] generarNumerosAleatorios(int cantidad) {
        int[] numeros = new int[cantidad];
        Random random = new Random();
        for (int i = 0; i < cantidad; i++) {
            numeros[i] = random.nextInt(1000); 
        }
        return numeros;
    }

    public void ordenarDescendentemente(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public  String testAleatorio100() {
        String salida=" ";
        Aleatorio100 sorter = new Aleatorio100();

        // 1. Generar los números
        int[] numeros = sorter.generarNumerosAleatorios(100);
        salida+="Arreglo Original:";

   
        // Imprimir el arreglo original
        for (int numero : numeros) {
          
                 salida+=" "+numero + " ";
        }
        
         salida+="\n";

        // 2. Ordenar el arreglo
        sorter.ordenarDescendentemente(numeros);

         salida+="Arreglo ordenado descendentemente:";
        // Imprimir el arreglo ordenado
        for (int numero : numeros) {
           
            salida+=" "+numero + " ";
        }
    
         return salida;
    }
   
}
    
    
/*A. Realice un algoritmo que permita formar la siguiente figura: 
*    *    *    *    *  
*                       *  
*                       *  
*                       *  
*    *    *    *    *  */
public class Figura1 {
    public void DibujarRectangulo() {
        int filas = 5;
        int columnas = 5;
        for (int i = 1; i <= filas; i++) {
            for (int j = 1; j <= columnas; j++) {
                if (i == 1 || i == filas || j == 1 || j == columnas) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); 
                }
            }
            System.out.println();
        }
    }
}

/*
 B. Realice un algoritmo que permite formar la siguiente figura: 
 ************ 
*********** 
********** 
********* 
******** 
******* 
****** 
***** 
**** 
*** 
** 
* 
 */
public class Figura2 {
   public void DibujarFigura2() {
        int filas = 12;
        for (int i = filas; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


/*
 C. Realice un algoritmo que permita formar la siguiente figura: 
********** 
  ********* 
    ******** 
      ******* 
        ****** 
          ***** 
            **** 
              *** 
                ** 
                  * 
 */
public class Figura3 {
   public void DibujarFigura3() {
       int filas = 10;
        for (int i = 0; i < filas; i++) {
          
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
        
            for (int k = 0; k < filas - i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}



import java.util.Scanner;
/*D. Realice un algoritmo que permita ingresar 10 números enteros en forma desordenada en un 
Arreglo de tamaño 10 y luego ordenar ascendentemente el mismo, al final deberá realizar la 
impresión del arreglo para mostrar el resultado.  */
public class Ordena10numeros {
    public void OrdenamientoNumeros() {
        int[] numbers = new int[10];
        Scanner input = new Scanner(System.in);
        System.out.println("Ingresa 10 numeros enteros:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingresa un número " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Algoritmo de ordenamiento: Bubble Sort
        int n = numbers.length;
        int temp;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    // Intercambiar elementos
                    temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        System.out.println("Ordenado Ascendentemente");
        // Imprimir el arreglo ordenado
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        input.close();
    }
}

/*
 F. Realice un algoritmo que permita mostrar una partida inicial de “Tablero” con ayuda de una 
matriz, las fichas negras se podrán representar con la letra “N” y las rojas con la letra “R”, al final 
deberá mostrar algo como lo siguiente. 
1    2    3    4    5    6    7    8   
 */
public class Tablero {
    public  void tablero() {
        char[][] tablero = new char[8][8];

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                tablero[i][j] = ' ';
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 != 0) {
                    tablero[i][j] = 'N';
                }
            }
        }

        for (int i = 5; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 != 0) {
                    tablero[i][j] = 'R';
                }
            }
        }

        System.out.print("  ");
        for (int i = 1; i <= 8; i++) {
            System.out.print(" " + i + "  ");
        }
        System.out.println();

       
        char letra = 'A';
        for (int i = 0; i < 8; i++) {
            System.out.print(letra + " ");
            for (int j = 0; j < 8; j++) {
                System.out.print("[" + tablero[i][j] + "] ");
            }
            System.out.println();
            letra++;
        }
    }
}























    
}
