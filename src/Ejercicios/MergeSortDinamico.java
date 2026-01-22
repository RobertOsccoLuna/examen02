package Ejercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class MergeSortDinamico {
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> listaDatos = new ArrayList<>();


        ingresarDatos(listaDatos, scanner);

        System.out.println("\nLista original: " + listaDatos);

        
        int[] arreglo = listaDatos.stream().mapToInt(i -> i).toArray();
        
        mergeSort(arreglo, 0, arreglo.length - 1);

        System.out.print("Lista ordenada de menor a mayor: [");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i == arreglo.length - 1 ? "" : ", "));
        }
        System.out.println("]");

        scanner.close();
    }

    
    public static void ingresarDatos(ArrayList<Integer> lista, Scanner sc) {
        boolean continuar = true;

        while (continuar) {
            System.out.print("\n¿Cuántos elementos desea ingresar ahora? ");
            int cantidad = sc.nextInt();

            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingrese el valor " + (i + 1) + ": ");
                lista.add(sc.nextInt());
            }

            System.out.print("¿Desea agregar más elementos? (s/n): ");
            char respuesta = sc.next().toLowerCase().charAt(0);
            if (respuesta != 's') {
                continuar = false;
            }
        }
    }

   
    public static void mergeSort(int[] arr, int izquierda, int derecha) {
        if (izquierda < derecha) {
   
            int medio = izquierda + (derecha - izquierda) / 2;

            mergeSort(arr, izquierda, medio);
            mergeSort(arr, medio + 1, derecha);

            merge(arr, izquierda, medio, derecha);
        }
    }

  
    public static void merge(int[] arr, int izquierda, int medio, int derecha) {
     
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        int[] izqArr = new int[n1];
        int[] derArr = new int[n2];

        for (int i = 0; i < n1; ++i) izqArr[i] = arr[izquierda + i];
        for (int j = 0; j < n2; ++j) derArr[j] = arr[medio + 1 + j];

        int i = 0, j = 0;
        int k = izquierda;

        while (i < n1 && j < n2) {
            if (izqArr[i] <= derArr[j]) {
                arr[k] = izqArr[i];
                i++;
            } else {
                arr[k] = derArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = izqArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = derArr[j];
            j++;
            k++;
        }
    }

}
