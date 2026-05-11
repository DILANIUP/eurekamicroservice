package com.unibe.categorias.categoria;

import java.util.List;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    // GET ALL
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    // GET BY ID
    public Categoria findById(@NonNull Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada " + id));
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
}
