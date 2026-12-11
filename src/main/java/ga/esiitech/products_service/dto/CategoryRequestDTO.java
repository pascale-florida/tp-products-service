package ga.esiitech.products_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequestDTO(
        @NotBlank(message = "Le nom de la catégorie est obligatoire.")
        @Size(max = 100, message = "Le nom de la catégorie ne doit pas avoir plus de 100 caractères.")
        String name,

        @Size(max = 200, message = "La description de category ne doit pas avoir plus de 200 caractères.")
        String description
) {
}