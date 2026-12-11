package ga.esiitech.products_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequestDTO(
        @NotBlank(message = "Le nom du produit est obligatoire.")
        @Size(max = 100, message = "Le nom du produit ne doit pas avoir plus de 100 caractères.")
        String name,

        @Size(max = 200, message = "La description du produit ne doit pas avoir plus de 200 caractères.")
        String description,

        @NotNull(message = "Le prix du produit est obligatoire")
        Double price,

        @NotNull(message = "L'identifiant de la catégorie produit est obligatoire")
        Long categoryId
) {
}