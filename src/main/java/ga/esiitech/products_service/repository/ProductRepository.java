package ga.esiitech.products_service.repository;

import ga.esiitech.products_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // JPQL : on écrit "Product" et "p.name" (classe et attributs Java), pas les noms SQL
    @Query("SELECT p FROM Product p " +
            "WHERE LOWER(p.name) LIKE LOWER(:keyword) OR LOWER(p.description) LIKE LOWER(:keyword) " +
            "ORDER BY p.name")
    Page<Product> search(@Param("keyword") String keyword, Pageable pageable);

    // Spring Data devine la requête à partir du nom : where category_id = ?
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    // Compte les produits d'une catégorie
    long countByCategoryId(Long categoryId);
}
