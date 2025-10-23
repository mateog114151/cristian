package clases;

import java.util.ArrayList;

public class Paciente extends Persona {
    private String numHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> medicamentosAlergicos = new ArrayList<>();

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        System.out.print("Ingrese número de historia clínica: ");
        numHistoriaClinica = entrada.nextLine();
        System.out.print("Ingrese sexo: ");
        sexo = entrada.nextLine();
        System.out.print("Ingrese grupo sanguíneo: ");
        grupoSanguineo = entrada.nextLine();

        System.out.print("¿Es alérgico a algún medicamento? (s/n): ");
        String resp = entrada.nextLine();
        while (resp.equalsIgnoreCase("s")) {
            System.out.print("Ingrese nombre del medicamento: ");
            medicamentosAlergicos.add(entrada.nextLine());
            System.out.print("¿Agregar otro medicamento? (s/n): ");
            resp = entrada.nextLine();
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Historia Clínica: " + numHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);
        if (!medicamentosAlergicos.isEmpty()) {
            System.out.println("Medicamentos alérgicos: " + medicamentosAlergicos);
        }
    }

    // Getters y setters
    public String getNumHistoriaClinica() { return numHistoriaClinica; }
    public void setNumHistoriaClinica(String numHistoriaClinica) { this.numHistoriaClinica = numHistoriaClinica; }
}
