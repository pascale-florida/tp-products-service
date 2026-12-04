package ga.esiitech.products_service.mapper;

import ga.esiitech.products_service.dto.PageDTO;
import ga.esiitech.products_service.dto.ProductRequestDTO;
import ga.esiitech.products_service.dto.ProductResponseDTO;
import ga.esiitech.products_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapperComponent {

    public Product fromProductRequestDTO(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        return product;
    }

    public ProductResponseDTO fromProduct(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }

    public List<ProductResponseDTO> fromProducts(List<Product> products) {
        List<ProductResponseDTO> responseDTOS = new ArrayList<>();
        for (Product product : products) {
            responseDTOS.add(fromProduct(product));
        }
        return responseDTOS;
    }

    public PageDTO<ProductResponseDTO> fromProducts(Page<Product> products) {
        List<ProductResponseDTO> contents = fromProducts(products.getContent());
        return new PageDTO<>(products, contents);
    }
}
