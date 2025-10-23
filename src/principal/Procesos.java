package principal;

import clases.*;
import java.util.Scanner;

public class Procesos {
    Scanner entrada = new Scanner(System.in);
    ModeloDatos miModeloDatos = new ModeloDatos();

    public Procesos() {
        menuPrincipal();
    }

    public void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Empleado");
            System.out.println("3. Registrar Cita Médica");
            System.out.println("4. Imprimir Pacientes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(entrada.nextLine());

            switch (opcion) {
                case 1 -> registrarPaciente();
                case 2 -> registrarEmpleado();
                case 3 -> registrarCitaMedica();
                case 4 -> miModeloDatos.imprimirPacientes();
            }
        } while (opcion != 5);
    }

    public void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        miModeloDatos.registrarPersona(p);
    }

    public void registrarEmpleado() {
        System.out.println("1. Empleado Eventual\n2. Empleado por Planilla\n3. Médico");
        int tipo = Integer.parseInt(entrada.nextLine());

        switch (tipo) {
            case 1 -> {
                EmpleadoEventual e = new EmpleadoEventual();
                e.registrarDatos();
                miModeloDatos.registrarPersona(e);
            }
            case 2 -> {
                EmpleadoPlanilla e = new EmpleadoPlanilla();
                e.registrarDatos();
                miModeloDatos.registrarPersona(e);
            }
            case 3 -> {
                Medico m = new Medico();
                m.registrarDatos();
                miModeloDatos.registrarPersona(m);
            }
        }
    }

    public void registrarCitaMedica() {
        System.out.print("Ingrese DNI del paciente: ");
        String dni = entrada.nextLine();
        Paciente p = miModeloDatos.buscarPaciente(dni);
        if (p == null) {
            System.out.println("Paciente no encontrado.");
            return;
        }

        System.out.print("Ingrese nombre del médico: ");
        String nombreMedico = entrada.nextLine();
        Medico m = miModeloDatos.buscarMedico(nombreMedico);
        if (m == null) {
            System.out.println("Médico no encontrado.");
            return;
        }

        System.out.print("Ingrese fecha de la cita: ");
        String fecha = entrada.nextLine();
        System.out.print("Ingrese hora de la cita: ");
        String hora = entrada.nextLine();
        System.out.print("Ingrese servicio: ");
        String servicio = entrada.nextLine();

        CitaMedica c = new CitaMedica(p, m, fecha, hora, servicio);
        miModeloDatos.registrarCitaMedica(c);
        c.imprimirInfoCita();
    }
}
