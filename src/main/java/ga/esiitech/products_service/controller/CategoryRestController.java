package ga.esiitech.products_service.controller;

import ga.esiitech.products_service.dto.CategoryRequestDTO;
import ga.esiitech.products_service.dto.CategoryResponseDTO;
import ga.esiitech.products_service.dto.PageDTO;
import ga.esiitech.products_service.dto.ProductResponseDTO;
import ga.esiitech.products_service.service.CategoryService;
import ga.esiitech.products_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryRestController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public CategoryRestController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // POST /api/v1/categories : créer une catégorie (201 Created)
    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO dto) {
        CategoryResponseDTO createdCategory = categoryService.createCategory(dto);
        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    // PUT /api/v1/categories/{id} : modifier une catégorie
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long id,
                                                              @Valid @RequestBody CategoryRequestDTO dto) {
        CategoryResponseDTO updatedCategory = categoryService.updateCategory(id, dto);
        return ResponseEntity.ok(updatedCategory);
    }

    // GET /api/v1/categories/{id} : lire une catégorie
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Long id) {
        CategoryResponseDTO category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(category);
    }

    // GET /api/v1/categories?page=0&size=20 : lire une page de catégories
    @GetMapping
    public ResponseEntity<PageDTO<CategoryResponseDTO>> getAllCategories(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PageDTO<CategoryResponseDTO> categoriesPage = categoryService.getAllCategories(page, size);
        return ResponseEntity.ok(categoriesPage);
    }

    // GET /api/v1/categories/all : lire TOUTES les catégories
    @GetMapping("/all")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        List<CategoryResponseDTO> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    // GET /api/v1/categories/search?keyword=info : rechercher par mot-clé
    @GetMapping("/search")
    public ResponseEntity<PageDTO<CategoryResponseDTO>> searchCategories(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PageDTO<CategoryResponseDTO> categoriesPage = categoryService.searchCategories(keyword, page, size);
        return ResponseEntity.ok(categoriesPage);
    }

    // GET /api/v1/categories/{categoryId}/products : les produits d'une catégorie
    @GetMapping("/{categoryId}/products")
    public ResponseEntity<PageDTO<ProductResponseDTO>> getProductsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        PageDTO<ProductResponseDTO> productsPage = productService.getProductsByCategory(categoryId, page, size);
        return ResponseEntity.ok(productsPage);
    }

    // DELETE /api/v1/categories/{id} : supprimer une catégorie ET ses produits (cascade)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategoryById(@PathVariable Long id) {
        categoryService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }

    // DELETE /api/v1/categories : supprimer TOUTES les catégories (démonstration uniquement)
    @DeleteMapping
    public ResponseEntity<Void> deleteAllCategories() {
        categoryService.deleteAllCategories();
        return ResponseEntity.noContent().build();
    }
}