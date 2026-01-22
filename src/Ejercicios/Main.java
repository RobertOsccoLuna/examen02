package Ejercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        ArrayList<Empleado> empleados = new ArrayList<>();

	        System.out.print("¿Cuántos empleados desea registrar?: ");
	        int cantidad = sc.nextInt();
	        sc.nextLine(); // limpiar buffer

	        for (int i = 1; i <= cantidad; i++) {
	            System.out.println("\nEmpleado " + i);

	            System.out.print("ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Nombre: ");
	            String nombre = sc.nextLine();

	            System.out.print("Salario: ");
	            double salario = sc.nextDouble();
	            sc.nextLine();

	            System.out.print("Área: ");
	            String area = sc.nextLine();

	            empleados.add(new Empleado(id, nombre, salario, area));
	        }

	        System.out.println("\n--- LISTA DE EMPLEADOS REGISTRADOS ---");
	        for (Empleado emp : empleados) {
	            System.out.println(emp);
	        }

	        sc.close();
	    }

}
