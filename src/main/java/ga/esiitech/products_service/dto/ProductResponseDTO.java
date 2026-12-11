package ga.esiitech.products_service.dto;

public record ProductResponseDTO(
        Long id,
        String name,
        String description,
        Double price,
        Long categoryId,
        String categoryName
) {
}