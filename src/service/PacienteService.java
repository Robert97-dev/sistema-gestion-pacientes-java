package service;

import model.Paciente;
import java.util.ArrayList;

public class PacienteService {

    private ArrayList<Paciente> pacientes;

    public PacienteService() {
        pacientes = new ArrayList<>();
    }

    public boolean registrarPaciente(Paciente paciente) {
        for (Paciente p : pacientes) {
            if (p.getDni().equals(paciente.getDni())) {
                return false; // ya existe
            }
        }
        pacientes.add(paciente);
        return true; // registrado correctamente
    }

    public void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }

        for (Paciente p : pacientes) {
            System.out.println(p);
        }
    }

    public Paciente buscarPorDni(String dni) {
        for (Paciente p : pacientes) {
            if (p.getDni().equals(dni)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarPaciente(String dni) {
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getDni().equals(dni)) {
                pacientes.remove(i);
                return true;
            }
        }
        return false;
    }

    public void contabilizarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados!");
        } else {
            System.out.println("Total de pacientes registrados: " + pacientes.size());
        }
    }

    // busqueda parcial
    public void buscarPorNombre(String nombre) {
        boolean encontrado = false;

        for (Paciente p : pacientes) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                System.out.println(p);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron pacientes con ese nombre.");
        }
    }

    public void mostrarPromedioEdad() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }

        double suma = 0;

        for (Paciente p : pacientes) {
            suma += p.getEdad();
        }

        double promedio = suma / pacientes.size();
        System.out.println("Edad promedio de los pacientes: " + promedio);
    }
}
