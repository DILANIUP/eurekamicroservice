package com.unibe.productos.producto;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.unibe.productos.dtos.CategoriaDTO;
import com.unibe.productos.dtos.CategoriaFeingApi;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaFeingApi categoriaFeingApi;

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public Producto findById(@NonNull Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado " + id));
    }

    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    //obtener todas las categorias
    public List<CategoriaDTO> getAllCategorias() {
        return categoriaFeingApi.getAllCategorias();
    }

    //obtener una categoria
    public CategoriaDTO getCategoriaById(@NonNull Long id) {
        return categoriaFeingApi.getCategoriaById(id);
    }
}