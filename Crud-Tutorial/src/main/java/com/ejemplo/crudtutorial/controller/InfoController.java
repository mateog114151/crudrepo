package com.ejemplo.crudtutorial.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.crudtutorial.config.AppConfig;

/**
 * Controlador para obtener información de la aplicación
 * Expone las configuraciones del YAML
 * Ubicación: src/main/java/com/ejemplo/crudtutorial/controller/InfoController.java
 */
@RestController
@RequestMapping("/api/info")
@CrossOrigin(origins = "*")
public class InfoController {
    
    @Autowired
    private AppConfig appConfig;  // Configuración del YAML
    
    @Autowired
    private Environment env;      // Información del entorno de Spring
    
    /**
     * Obtiene información general de la aplicación
     * GET http://localhost:8080/api/info
     * 
     * @return Información de la aplicación
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> obtenerInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("nombre", appConfig.getNombre());
        info.put("version", appConfig.getVersion());
        info.put("descripcion", appConfig.getDescripcion());
        info.put("contacto", appConfig.getContacto());
        info.put("mensaje", appConfig.getMensajes().getBienvenida());
        return ResponseEntity.ok(info);
    }
    
    /**
     * Obtiene los límites configurados
     * GET http://localhost:8080/api/info/limites
     * 
     * @return Límites de la aplicación
     */
    @GetMapping("/limites")
    public ResponseEntity<AppConfig.Limites> obtenerLimites() {
        return ResponseEntity.ok(appConfig.getLimites());
    }
    
    /**
     * Obtiene los perfiles activos de Spring
     * GET http://localhost:8080/api/info/perfiles
     * 
     * @return Perfiles activos y por defecto
     */
    @GetMapping("/perfiles")
    public ResponseEntity<Map<String, Object>> obtenerPerfiles() {
        Map<String, Object> perfiles = new HashMap<>();
        perfiles.put("activos", Arrays.asList(env.getActiveProfiles()));
        perfiles.put("por-defecto", Arrays.asList(env.getDefaultProfiles()));
        return ResponseEntity.ok(perfiles);
    }
}