package ga.esiitech.products_service.service.implementation;

import ga.esiitech.products_service.dto.PageDTO;
import ga.esiitech.products_service.dto.ProductRequestDTO;
import ga.esiitech.products_service.dto.ProductResponseDTO;
import ga.esiitech.products_service.entity.Product;
import ga.esiitech.products_service.exception.ResourceNotFoundException;
import ga.esiitech.products_service.mapper.ProductMapperComponent;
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
    private final ProductMapperComponent productMapperComponent;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapperComponent productMapperComponent) {
        this.productRepository = productRepository;
        this.productMapperComponent = productMapperComponent;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = productMapperComponent.fromProductRequestDTO(dto);
        Product savedProduct = productRepository.save(product);
        log.info("Produit créé avec succès");
        return productMapperComponent.fromProduct(savedProduct);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        log.info("In updateProduct()");
        Product product = findProductById(id);
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        Product updatedProduct = productRepository.save(product);
        log.info("Le produit a été mis à jour");
        return productMapperComponent.fromProduct(updatedProduct);
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        log.info("In getProductById()");
        Product product = findProductById(id);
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
        log.info("In getAllProducts() paginé");
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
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
    public void deleteProductById(Long id) {
        log.info("In deleteProductById()");
        findProductById(id); // vérifie que le produit existe, sinon 404
        productRepository.deleteById(id);
    }

    @Override
    public void deleteAllProducts() {
        productRepository.deleteAll();
    }

    private Product findProductById(Long id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isEmpty()) {
            throw new ResourceNotFoundException("Le produit avec l'id " + id + " n'existe pas.");
        }
        return optionalProduct.get();
    }
}

