package main;

import model.Paciente;
import service.PacienteService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PacienteService service = new PacienteService();

        int opcion;

        do {
            System.out.println("\n=== SISTEMA CLÍNICO ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Listar pacientes");
            System.out.println("3. Buscar paciente por DNI");
            System.out.println("4. Buscar paciente por nombre");
            System.out.println("5. Eliminar paciente");
            System.out.println("6. Mostrar total de pacientes");
            System.out.println("7. Mostrar la edad promedio de los pacientes");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();

                    boolean registrado = service.registrarPaciente(new Paciente(dni, nombre, edad));

                    if (!registrado) {
                        System.out.println("No se puede registrar pacientes con DNI duplicado.");
                    } else {
                        System.out.println("Paciente registrado.");
                    }
                    break;

                case 2:
                    service.listarPacientes();
                    break;

                case 3:
                    System.out.print("Ingrese DNI: ");
                    String buscarDni = sc.nextLine();
                    Paciente p = service.buscarPorDni(buscarDni);

                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("Paciente con DNI: " + buscarDni + ", no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese nombre: ");
                    String buscarNombre = sc.nextLine();
                    service.buscarPorNombre(buscarNombre);
                    break;

                case 5:
                    System.out.print("DNI a eliminar: ");
                    String eliminarDni = sc.nextLine();
                    boolean eliminado = service.eliminarPaciente(eliminarDni);

                    if (eliminado) {
                        System.out.println("Paciente eliminado.");
                    } else {
                        System.out.println("No se encontró el paciente.");
                    }
                    break;

                case 6:
                    service.contabilizarPacientes();
                    break;

                case 7:
                    service.mostrarPromedioEdad();
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}
