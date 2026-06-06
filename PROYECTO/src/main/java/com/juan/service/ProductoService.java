package com.juan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.juan.dto.ProductoDTO;
import com.juan.model.Producto;
import com.juan.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    // LISTAR
    public List<Producto> listarProductos() {
        return repository.findAll();
    }

    // OBTENER POR ID
    public Producto obtenerProducto(Long id) {
        return repository.findById(id).orElse(null);
    }

    // GUARDAR
    public Producto guardarProducto(ProductoDTO dto) {

        if (repository.existsByCodigo(dto.getCodigo())) {
            throw new RuntimeException("El código ya existe");
        }

        Producto producto = new Producto();

        producto.setCodigo(dto.getCodigo());
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setCantidad(dto.getCantidad());
        producto.setEstado(dto.getEstado());

        return repository.save(producto);
    }

    // ACTUALIZAR
    public Producto actualizarProducto(Long id, ProductoDTO dto) {

        Producto producto = repository.findById(id).orElse(null);

        if (producto != null) {

            producto.setCodigo(dto.getCodigo());
            producto.setNombre(dto.getNombre());
            producto.setDescripcion(dto.getDescripcion());
            producto.setPrecio(dto.getPrecio());
            producto.setCantidad(dto.getCantidad());
            producto.setEstado(dto.getEstado());

            return repository.save(producto);
        }

        return null;
    }

    // ELIMINAR
    public void eliminarProducto(Long id) {
        repository.deleteById(id);
    }
}