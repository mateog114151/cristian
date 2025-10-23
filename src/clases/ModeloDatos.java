package clases;

import java.util.*;

public class ModeloDatos {
    private Map<String, Paciente> pacientes;
    private Map<String, EmpleadoEventual> empleadosEventuales;
    private Map<String, EmpleadoPlanilla> empleadosPlanilla;
    private Map<String, Medico> medicos;
    private ArrayList<CitaMedica> citas;

    public ModeloDatos() {
        pacientes = new HashMap<>();
        empleadosEventuales = new HashMap<>();
        empleadosPlanilla = new HashMap<>();
        medicos = new HashMap<>();
        citas = new ArrayList<>();
    }

    // Sobrecarga de métodos registrar
    public void registrarPersona(Paciente p) { pacientes.put(p.getDni(), p); }
    public void registrarPersona(EmpleadoEventual e) { empleadosEventuales.put(e.getDni(), e); }
    public void registrarPersona(EmpleadoPlanilla e) { empleadosPlanilla.put(e.getDni(), e); }
    public void registrarPersona(Medico m) { medicos.put(m.getDni(), m); }

    public void registrarCitaMedica(CitaMedica c) { citas.add(c); }

    public Paciente buscarPaciente(String dni) { return pacientes.get(dni); }
    public Medico buscarMedico(String nombre) {
        for (Medico m : medicos.values()) {
            if (m.getNombre().equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }

    public void imprimirPacientes() {
        for (Paciente p : pacientes.values()) p.imprimirDatosPersona("");
    }
}
 