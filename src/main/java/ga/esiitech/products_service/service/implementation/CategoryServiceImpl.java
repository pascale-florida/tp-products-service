package ga.esiitech.products_service.service.implementation;

import ga.esiitech.products_service.dto.CategoryRequestDTO;
import ga.esiitech.products_service.dto.CategoryResponseDTO;
import ga.esiitech.products_service.dto.PageDTO;
import ga.esiitech.products_service.entity.Category;
import ga.esiitech.products_service.exception.ResourceNotFoundException;
import ga.esiitech.products_service.mapper.CategoryMapperComponent;
import ga.esiitech.products_service.repository.CategoryRepository;
import ga.esiitech.products_service.service.CategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private static final Logger log = LoggerFactory.getLogger(CategoryServiceImpl.class);

    private final CategoryRepository categoryRepository;
    private final CategoryMapperComponent categoryMapperComponent;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapperComponent categoryMapperComponent) {
        this.categoryRepository = categoryRepository;
        this.categoryMapperComponent = categoryMapperComponent;
    }

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO dto) {
        log.info("In createCategory()");
        Category category = categoryMapperComponent.fromCategoryRequestDTO(dto);
        Category savedCategory = categoryRepository.save(category);
        log.info("catégorie créée avec succès");
        return categoryMapperComponent.fromCategory(savedCategory);
    }

    @Override
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto) {
        log.info("In updateCategory()");
        Category category = findCategoryById(id);
        category.setName(dto.name());
        category.setDescription(dto.description());
        Category updatedCategory = categoryRepository.save(category);
        log.info("La catégorie a été mise à jour");
        return categoryMapperComponent.fromCategory(updatedCategory);
    }

    @Override
    public CategoryResponseDTO getCategoryById(Long id) {
        log.info("In getCategoryById()");
        Category category = findCategoryById(id);
        log.info("catégorie trouvée");
        return categoryMapperComponent.fromCategory(category);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        log.info("In getAllCategories()");
        List<Category> categories = categoryRepository.findAll();
        log.info("{} categories found.", categories.size());
        return categoryMapperComponent.fromCategories(categories);
    }

    @Override
    public PageDTO<CategoryResponseDTO> getAllCategories(int page, int size) {
        log.info("In getAllCategories().");
        Pageable pageable = PageRequest.of(page, size);
        Page<Category> categories = categoryRepository.findAll(pageable);
        log.info("{} categories found", categories.getNumberOfElements());
        return categoryMapperComponent.fromCategories(categories);
    }

    @Override
    public PageDTO<CategoryResponseDTO> searchCategories(String keyword, int page, int size) {
        log.info("In searchCategories()");
        Pageable pageable = PageRequest.of(page, size);
        Page<Category> categories;
        if (keyword == null || keyword.isBlank()) {
            categories = categoryRepository.findAll(pageable);
        } else {
            String pattern = "%" + keyword + "%";
            categories = categoryRepository.search(pattern, pageable);
        }
        return categoryMapperComponent.fromCategories(categories);
    }

    @Override
    public void deleteCategoryById(Long id) {
        log.info("In deleteCategoryById()");
        // On vérifie d'abord que la catégorie existe, sinon on renvoie une erreur 404
        findCategoryById(id);
        categoryRepository.deleteById(id);
    }

    @Override
    public void deleteAllCategories() {
        categoryRepository.deleteAll();
    }

    private Category findCategoryById(Long id) {
        Optional<Category> optionalCategory = categoryRepository.findById(id);
        if (optionalCategory.isEmpty()) {
            String message = "La catégorie avec l'id " + id + " n'existe pas.";
            throw new ResourceNotFoundException(message);
        }
        return optionalCategory.get();
    }
}