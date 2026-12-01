package cl.fcch.calificaciones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "calificaciones")
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long alumnoId;

    @Column(nullable = false, length = 40)
    private String evaluacion;

    @Column(nullable = false)
    private double nota;

    @Column(length = 120)
    private String comentario;

    @Column(nullable = false, length = 20)
    private String fecha;

    public Calificacion() {}

    public Calificacion(Long alumnoId, String evaluacion, double nota, String comentario, String fecha) {
        this.alumnoId = alumnoId;
        this.evaluacion = evaluacion;
        this.nota = nota;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAlumnoId() { return alumnoId; }
    public void setAlumnoId(Long alumnoId) { this.alumnoId = alumnoId; }
    public String getEvaluacion() { return evaluacion; }
    public void setEvaluacion(String evaluacion) { this.evaluacion = evaluacion; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
