package com.alquileres.api.model; // Define el paquete donde se encuentra esta clase, lo que ayuda a organizar el código y evitar conflictos de nombres

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservas")
public class Reserva {
 // Campos de la entidad Reserva, con anotaciones JPA para definir la estructura de la tabla y las relaciones con otras entidades.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(nullable = false)
    private String inquilinoNombre;

    @ManyToOne(fetch = FetchType.LAZY) // Define una relación de muchos a uno con la entidad Departamento. fetch = FetchType.LAZY indica que el departamento se cargará de forma perezosa, es decir, solo cuando se acceda a él.
    @JoinColumn(name = "departamento_id", nullable = false) // Especifica la columna "departamento_id" en la tabla "reservas" que se usará para la relación con el departamento. nullable = false indica que esta relación es obligatoria, es decir, cada reserva debe estar asociada a un departamento.
    private Departamento departamento;

    // Constructor Vacío
    public Reserva() {
    }
    // Constructor parametrizado para facilitar la creación de objetos Reserva con todos los campos necesarios.
    public Reserva(LocalDate fechaInicio, LocalDate fechaFin, String inquilinoNombre, Departamento departamento) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.inquilinoNombre = inquilinoNombre;
        this.departamento = departamento;
    }

    // Getters y Setters 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public String getInquilinoNombre() { return inquilinoNombre; }
    public void setInquilinoNombre(String inquilinoNombre) { this.inquilinoNombre = inquilinoNombre; }

    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }
}