package com.unibe.categorias.categoria;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "categorias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "Entre 2 y 100 caracteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @Size(min = 1, max = 100, message = "Máximo 100 caracteres")
    private String descripcion;

    @NotBlank(message = "La observación no puede estar vacía")
    private String observation;

    @PastOrPresent(message = "La fecha no puede ser futura")
    private LocalDate createDate;

    @Positive(message = "El valor debe ser positivo")
    private Integer valueCategory;

    @Pattern(regexp = "^#([A-Fa-f0-9]{6})$", message = "Debe ser un color hexadecimal válido ej: #FF5733")
    private String colorHex;
}