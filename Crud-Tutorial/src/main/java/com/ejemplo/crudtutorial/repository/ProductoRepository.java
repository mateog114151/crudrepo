package com.ejemplo.crudtutorial.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ejemplo.crudtutorial.model.Producto;

/**
 * Repositorio para la entidad Producto
 * Maneja todas las operaciones de base de datos para productos
 * Ubicación: src/main/java/com/ejemplo/crudtutorial/repository/ProductoRepository.java
 */
@Repository  // Marca esta interfaz como un repositorio de Spring
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    // ========== MÉTODOS CRUD HEREDADOS AUTOMÁTICAMENTE DE JpaRepository ==========
    // NO necesitas implementar estos métodos, Spring Data JPA los genera automáticamente:
    //
    // save(Producto producto)              - Guarda o actualiza un producto
    // findById(Long id)                    - Busca un producto por ID
    // findAll()                            - Obtiene todos los productos
    // deleteById(Long id)                  - Elimina un producto por ID
    // count()                              - Cuenta el total de productos
    // existsById(Long id)                  - Verifica si existe un producto con ese ID
    
    // ========== MÉTODOS DE CONSULTA PERSONALIZADOS ==========
    // Spring Data JPA genera automáticamente las consultas basándose en el nombre del método
    
    /**
     * Busca productos cuyo nombre contenga el texto especificado (case-insensitive)
     * Ejemplo: findByNombreContaining("laptop") encontrará "Laptop HP", "laptop Dell", etc.
     * 
     * @param nombre Texto a buscar en el nombre
     * @return Lista de productos que coinciden
     */
    List<Producto> findByNombreContaining(String nombre);
    
    /**
     * Busca productos con precio menor al especificado
     * Ejemplo: findByPrecioLessThan(100.0) encontrará productos con precio < 100
     * 
     * @param precio Precio máximo
     * @return Lista de productos con precio menor
     */
    List<Producto> findByPrecioLessThan(Double precio);
    
    /**
     * Busca productos con precio entre dos valores
     * Ejemplo: findByPrecioBetween(50.0, 200.0) encontrará productos entre $50 y $200
     * 
     * @param min Precio mínimo
     * @param max Precio máximo
     * @return Lista de productos en ese rango
     */
    List<Producto> findByPrecioBetween(Double min, Double max);
    
    /**
     * Consulta personalizada usando JPQL (Java Persistence Query Language)
     * Esta consulta busca productos con precio mayor al especificado y los ordena por precio descendente
     * 
     * @param precio Precio mínimo
     * @return Lista de productos ordenados por precio de mayor a menor
     */
    @Query("SELECT p FROM Producto p WHERE p.precio > :precio ORDER BY p.precio DESC")
    List<Producto> findProductosCaros(@Param("precio") Double precio);
    
    /**
     * Verifica si existe un producto con el nombre especificado
     * Útil para evitar duplicados
     * 
     * @param nombre Nombre a verificar
     * @return true si existe, false si no
     */
    boolean existsByNombre(String nombre);
}