package com.ejemplo.crudtutorial.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ejemplo.crudtutorial.dto.ProductoDTO;
import com.ejemplo.crudtutorial.model.Producto;
import com.ejemplo.crudtutorial.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // Métodos de conversión (DTO <-> Entidad)
    public ProductoDTO convertirADTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        return dto;
    }

    public Producto convertirAEntidad(ProductoDTO dto) {
        Producto producto = new Producto();
        if (dto.getId() != null) {
            producto.setId(dto.getId());
        }
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        return producto;
    }

    // Lógica de negocio usando DTOs
    public List<ProductoDTO> obtenerTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public ProductoDTO guardar(ProductoDTO dto) {
        Producto entidad = convertirAEntidad(dto);
        Producto guardado = productoRepository.save(entidad);
        return convertirADTO(guardado);
    }
}