package com.alquileres.api.model; // Define el paquete donde se encuentra esta clase, lo que ayuda a organizar el código y evitar conflictos de nombres

import jakarta.persistence.*;   // Importamos las anotaciones de JPA para definir la entidad y sus relaciones
import java.util.ArrayList; // Importamos ArrayList para inicializar la lista de reservas
import java.util.List;  // Importamos List para definir la relación de uno a muchos con las reservas

@Entity //Indica que esta clase es una entidad JPA que se mapeará a una tabla en la base de datos
@Table(name = "departamentos") //Especifica el nombre de la tabla en la base de datos que se mapeará a esta entidad
public class Departamento {

    @Id //Indica que el campo "id" es la clave primaria de la entidad
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Indica que el campo "id" es la clave primaria y su valor se generará automáticamente por la base de datos
    private Long id;

    @Column(nullable = false, length = 100) // Define una columna "nombre" que no puede ser nula y tiene un máximo de 100 caracteres
    private String nombre;

    @Column(name = "precio_por_noche", nullable = false) // Define una columna "precio_por_noche" que no puede ser nula y se mapeará a la propiedad "precioPorNoche" de la clase
    private Double precioPorNoche;

    @OneToMany(mappedBy = "departamento", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)  // Define una relación de uno a muchos con la entidad Reserva, donde "departamento" es el campo que mapea esta relación en la clase Reserva. CascadeType.ALL indica que todas las operaciones (persistir, eliminar, etc.) se propagarán a las reservas asociadas. orphanRemoval = true asegura que si una reserva se desvincula del departamento, se eliminará automáticamente. fetch = FetchType.LAZY indica que las reservas se cargarán de forma perezosa, es decir, solo cuando se acceda a ellas.
    private List<Reserva> reservas = new ArrayList<>();

    // Constructor Vacío (Obligatorio por JPA)
    public Departamento() {
    }

    // Constructor parametrizado para buenas prácticas de inicialización
    public Departamento(String nombre, Double precioPorNoche) {
        this.nombre = nombre;
        this.precioPorNoche = precioPorNoche;
    }

    // Getters y Setters. Recuerda que JPA requiere estos métodos para acceder a las propiedades de la entidad.
    // El getter y setter para "id" permiten que JPA maneje la generación automática de la clave primaria.
    // Los getters y setters para "nombre" y "precioPorNoche" permiten acceder y modificar estos campos, que son esenciales para la lógica de negocio de la aplicación.
    public Long getId() { return id; } 
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecioPorNoche() { return precioPorNoche; }
    public void setPrecioPorNoche(Double precioPorNoche) { this.precioPorNoche = precioPorNoche; }

    public List<Reserva> getReservas() { return reservas; }
    public void setReservas(List<Reserva> reservas) { this.reservas = reservas; }
}