package clases;

public class CitaMedica {
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String hora;
    private String servicio;

    public CitaMedica(Paciente paciente, Medico medico, String fecha, String hora, String servicio) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.servicio = servicio;
    }

    public void imprimirInfoCita() {
        System.out.println("\n=== Información de la Cita Médica ===");
        System.out.println("Paciente: " + paciente.getNombre());
        System.out.println("Médico: " + medico.getNombre());
        System.out.println("Especialidad: " + medico.getEspecialidad());
        System.out.println("Consultorio: " + medico.getCodigoEmpleado());
        System.out.println("Servicio: " + servicio);
        System.out.println("Fecha: " + fecha + " | Hora: " + hora);
    }
}
