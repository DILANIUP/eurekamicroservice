package com.unibe.productos.producto;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.unibe.productos.dtos.CategoriaDTO;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<Producto> getAllProductos() {
        return productoService.findAll();
    }

    @GetMapping("/{id}")
    public Producto getProductoById(@PathVariable Long id) {
        return productoService.findById(id);
    }

    @PostMapping
    public Producto addProducto(@Valid @RequestBody Producto producto) {
        return productoService.save(producto);
    }

    //obtener las categorias
    @GetMapping("/categorias")
    public List<CategoriaDTO> getAllCategorias() {
        return productoService.getAllCategorias();
    }

    
}