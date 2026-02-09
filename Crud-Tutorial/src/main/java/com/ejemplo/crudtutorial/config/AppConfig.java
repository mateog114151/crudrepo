package com.ejemplo.crudtutorial.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * Clase de configuración que mapea las propiedades personalizadas del archivo application.yml
 * Lee todas las propiedades que comienzan con "app" y las convierte en objetos Java
 * Ubicación: src/main/java/com/ejemplo/crudtutorial/config/AppConfig.java
 */
@Component                                 // Marca esta clase como un componente de Spring
@ConfigurationProperties(prefix = "app")   // Lee propiedades que empiezan con "app" del YAML
@Data                                      // Lombok: genera getters y setters
public class AppConfig {
    
    // Estos campos se mapean directamente con las propiedades del YAML
    // Por ejemplo, app.nombre en YAML → private String nombre aquí
    
    private String nombre;                 // app.nombre
    private String version;                // app.version
    private String descripcion;            // app.descripcion
    private Contacto contacto;             // app.contacto.*
    private Limites limites;               // app.limites.*
    private Caracteristicas caracteristicas;  // app.caracteristicas.*
    private Mensajes mensajes;             // app.mensajes.*
    
    /**
     * Clase interna que mapea app.contacto del YAML
     * app.contacto.email → private String email
     * app.contacto.telefono → private String telefono
     */
    @Data
    public static class Contacto {
        private String email;
        private String telefono;
    }
    
    /**
     * Clase interna que mapea app.limites del YAML
     */
    @Data
    public static class Limites {
        private Integer maxProductos;      // app.limites.max-productos (el guión se convierte a camelCase)
        private Double maxPrecio;          // app.limites.max-precio
        private Integer itemsPorPagina;    // app.limites.items-por-pagina
    }
    
    /**
     * Clase interna que mapea app.caracteristicas del YAML
     */
    @Data
    public static class Caracteristicas {
        private Boolean permiteDescuentos;  // app.caracteristicas.permite-descuentos
        private Boolean usaCache;           // app.caracteristicas.usa-cache
        private Boolean validacionEstricta; // app.caracteristicas.validacion-estricta
    }
    
    /**
     * Clase interna que mapea app.mensajes del YAML
     */
    @Data
    public static class Mensajes {
        private String bienvenida;         // app.mensajes.bienvenida
        private String despedida;          // app.mensajes.despedida
        private String errorGenerico;      // app.mensajes.error-generico
    }
}