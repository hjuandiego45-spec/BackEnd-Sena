package com.juan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.juan.dto.ProductoDTO;
import com.juan.model.Producto;
import com.juan.service.ProductoService;

@RestController
@RequestMapping("/productos")
@CrossOrigin("*")
public class ProductoController {

    @Autowired
    private ProductoService service;

    // LISTAR
    @GetMapping
    public List<Producto> listarProductos() {
        return service.listarProductos();
    }

    // OBTENER POR ID
    @GetMapping("/{id}")
    public Producto obtenerProducto(@PathVariable Long id) {
        return service.obtenerProducto(id);
    }

    // GUARDAR
    @PostMapping
    public Producto guardarProducto(@RequestBody ProductoDTO dto) {
        return service.guardarProducto(dto);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id,
                                       @RequestBody ProductoDTO dto) {

        return service.actualizarProducto(id, dto);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        service.eliminarProducto(id);
    }
}
