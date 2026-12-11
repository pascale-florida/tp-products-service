package ga.esiitech.products_service.repository;

import ga.esiitech.products_service.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    @Query("SELECT c FROM Category c " +
            "WHERE LOWER(c.name) LIKE LOWER(:keyword) OR LOWER(c.description) LIKE LOWER(:keyword) " +
            "ORDER BY c.name")
    Page<Category> search(@Param("keyword") String keyword, Pageable pageable);
}