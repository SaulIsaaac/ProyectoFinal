import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tarea implements Comparable<Tarea> {
    private static int contador = 1; // Genera IDs incrementales
    private final int id; // ID unico por tarea
    private String titulo;
    private String descripcion;
    private int urgencia; // Mayor número = más urgente
    private String departamento;
    private LocalDate fechaEntrega;

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Tarea(String titulo, String descripcion, int urgencia, String departamento, LocalDate fechaEntrega) {
        this.id = contador++; // Asigna ID automáticamente
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.urgencia = urgencia;
        this.departamento = departamento;
        this.fechaEntrega = fechaEntrega;
    }

    // Getters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public int getUrgencia() { return urgencia; }
    public String getDepartamento() { return departamento; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }

    @Override
    public String toString() {
        // Representacion corta de la tarea
        return String.format("Tarea{id=%d, titulo='%s', urgencia=%d, dept='%s', entrega=%s}", 
                id, titulo, urgencia, departamento, fechaEntrega.format(fmt));
    }

    // Orden: urgencia desc → departamento asc → fecha asc
    @Override
    public int compareTo(Tarea other) {
        if (this.urgencia != other.urgencia) {
            return Integer.compare(other.urgencia, this.urgencia); // Mayor urgencia primero
        }
        int dept = this.departamento.compareToIgnoreCase(other.departamento);
        if (dept != 0) return dept; // Orden alfabético
        return this.fechaEntrega.compareTo(other.fechaEntrega); // Fecha más próxima primero
    }
}
