package com.ejemplo.crudtutorial.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa un Producto en la base de datos
 * Esta clase se mapeará a la tabla 'productos' en la BD
 * Ubicación: src/main/java/com/ejemplo/crudtutorial/model/Producto.java
 */
@Entity                                    // Indica que esta clase es una entidad JPA
@Table(name = "productos")                 // Nombre de la tabla en la base de datos
@Data                                      // Lombok: genera getters, setters, toString, equals, hashCode
@NoArgsConstructor                         // Lombok: genera constructor sin parámetros (requerido por JPA)
@AllArgsConstructor                        // Lombok: genera constructor con todos los parámetros
public class Producto {
    
    // ========== ATRIBUTOS ==========
    
    @Id                                              // Marca este campo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Autoincremento generado por la BD
    private Long id;
    
    @NotBlank(message = "El nombre es obligatorio")  // Validación: no puede estar vacío
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)          // Configuración de la columna en la BD
    private String nombre;
    
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(length = 500)
    private String descripcion;
    
    @NotNull(message = "El precio es obligatorio")   // Validación: no puede ser null
    @Positive(message = "El precio debe ser positivo")  // Validación: debe ser > 0
    @Column(nullable = false)
    private Double precio;
    
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    
    // ========== MÉTODOS DEL CICLO DE VIDA ==========
    
    /**
     * Este método se ejecuta automáticamente ANTES de guardar por primera vez
     * Establece las fechas de creación y actualización
     */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }
    
    /**
     * Este método se ejecuta automáticamente ANTES de actualizar
     * Actualiza la fecha de modificación
     */
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}