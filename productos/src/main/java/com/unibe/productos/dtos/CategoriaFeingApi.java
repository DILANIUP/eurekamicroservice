package com.unibe.productos.dtos;

import org.springframework.cloud.openfeign.FeignClient;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CATEGORIAS")
public interface CategoriaFeingApi {
    
    //obtener todas las categorias
    @GetMapping("/api/categorias")
    List<CategoriaDTO> getAllCategorias();

    //Obtener una categoria
    @GetMapping("/api/categorias/{id}")
    CategoriaDTO getCategoriaById(@PathVariable("id") Long id);
}
