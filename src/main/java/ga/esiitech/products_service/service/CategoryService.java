package ga.esiitech.products_service.service;

import ga.esiitech.products_service.dto.CategoryRequestDTO;
import ga.esiitech.products_service.dto.CategoryResponseDTO;
import ga.esiitech.products_service.dto.PageDTO;

import java.util.List;

public interface CategoryService {

    CategoryResponseDTO createCategory(CategoryRequestDTO dto);
    CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto);
    CategoryResponseDTO getCategoryById(Long id);
    List<CategoryResponseDTO> getAllCategories();
    PageDTO<CategoryResponseDTO> getAllCategories(int page, int size);
    PageDTO<CategoryResponseDTO> searchCategories(String keyword, int page, int size);
    void deleteCategoryById(Long id);
    void deleteAllCategories();
}