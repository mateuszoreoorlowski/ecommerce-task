package pl.edu.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pl.edu.ecommerce.model.Product;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    @Query("""
            SELECT DISTINCT p
            FROM Product p
            JOIN FETCH p.producer pr
            LEFT JOIN FETCH p.productAttributes a
            WHERE (:producerId IS NULL OR pr.id = :producerId)
            AND (:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')))
            ORDER BY p.id
            """)
    List<Product> findAllWithDetails(
            @Param("producerId") Long producerId,
            @Param("name") String name
    );


    @Query("""
            SELECT DISTINCT p
            FROM Product p
            JOIN FETCH p.producer
            LEFT JOIN FETCH p.productAttributes
            WHERE p.id = :id
            """)
    Optional<Product> findByIdWithDetails(@Param("id") Long id);


}
