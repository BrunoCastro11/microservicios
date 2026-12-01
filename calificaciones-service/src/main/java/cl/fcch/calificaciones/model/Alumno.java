package cl.fcch.calificaciones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alumnos")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String nombre;

    /** Correo del docente dueño del alumno. */
    @Column(nullable = false, length = 120)
    private String propietario;

    public Alumno() {}

    public Alumno(String nombre, String propietario) {
        this.nombre = nombre;
        this.propietario = propietario;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPropietario() { return propietario; }
    public void setPropietario(String propietario) { this.propietario = propietario; }
}
