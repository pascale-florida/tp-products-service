package ga.esiitech.products_service.service.implementation;

import ga.esiitech.products_service.dto.PageDTO;
import ga.esiitech.products_service.dto.ProductRequestDTO;
import ga.esiitech.products_service.dto.ProductResponseDTO;
import ga.esiitech.products_service.entity.Category;
import ga.esiitech.products_service.entity.Product;
import ga.esiitech.products_service.exception.ResourceNotFoundException;
import ga.esiitech.products_service.mapper.ProductMapperComponent;
import ga.esiitech.products_service.repository.CategoryRepository;
import ga.esiitech.products_service.repository.ProductRepository;
import ga.esiitech.products_service.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapperComponent productMapperComponent;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository, ProductMapperComponent productMapperComponent) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.productMapperComponent = productMapperComponent;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        log.info("In createProduct()");
        Category category = findCategoryById(dto.categoryId());
        Product product = productMapperComponent.fromProductRequestDTO(dto);
        product.setCategory(category);
        Product savedProduct = productRepository.save(product);
        log.info("produit crée avec succès");
        return productMapperComponent.fromProduct(savedProduct);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        log.info("In updateProduct()");
        Product product = findProductById(id);
        Category category = findCategoryById(dto.categoryId());
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setCategory(category);
        Product updatedProduct = productRepository.save(product);
        log.info("Le produit a été mise à jour");
        return productMapperComponent.fromProduct(updatedProduct);
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        log.info("In getProductById()");
        Product product = findProductById(id);
        log.info("produit trouvé");
        return productMapperComponent.fromProduct(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        log.info("In getAllProducts()");
        List<Product> products = productRepository.findAll();
        log.info("{} products found.", products.size());
        return productMapperComponent.fromProducts(products);
    }

    @Override
    public PageDTO<ProductResponseDTO> getAllProducts(int page, int size) {
        log.info("In getAllProducts().");
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
        log.info("{} products found", products.getNumberOfElements());
        return productMapperComponent.fromProducts(products);
    }

    @Override
    public PageDTO<ProductResponseDTO> searchProducts(String keyword, int page, int size) {
        log.info("In searchProducts()");
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products;
        if (keyword == null || keyword.isBlank()) {
            products = productRepository.findAll(pageable);
        } else {
            String pattern = "%" + keyword + "%";
            products = productRepository.search(pattern, pageable);
        }
        return productMapperComponent.fromProducts(products);
    }

    @Override
    public PageDTO<ProductResponseDTO> getProductsByCategory(Long categoryId, int page, int size) {
        log.info("In getProductsByCategory()");
        // On vérifie que la catégorie existe, sinon on renvoie une erreur 404
        findCategoryById(categoryId);
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findByCategoryId(categoryId, pageable);
        log.info("{} products found", products.getNumberOfElements());
        return productMapperComponent.fromProducts(products);
    }

    @Override
    public void deleteProductById(Long id) {
        log.info("In deleteProductById()");
        // On vérifie d'abord que le produit existe, sinon on renvoie une erreur 404
        findProductById(id);
        productRepository.deleteById(id);
    }

    @Override
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }

    private Product findProductById(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isEmpty()) {
            String message = "Le produit avec l'id " + id + " n'existe pas.";
            throw new ResourceNotFoundException(message);
        }
        return optionalProduct.get();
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