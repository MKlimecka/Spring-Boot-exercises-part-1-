package com.marta.store.repositories;

import com.marta.store.dtos.ProductSummary;
import com.marta.store.dtos.ProductSummaryDTO;
import com.marta.store.entities.Category;
import com.marta.store.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, ProductCriteriaRepository, JpaSpecificationExecutor<Product> {
    List<Product> findByName(String name);

    @Procedure("findProductByPrice")
    List<Product> findProducts(BigDecimal min, BigDecimal max);

    @Query("select count(*) from Product p where p.price between :min and :max")
    long countProducts(@Param("min")BigDecimal min, @Param("max")BigDecimal max);

    @Modifying
    @Query("update Product p set p.price = :newPrice where p.category.id = :categoryId" )
    void updateProductByCategory(BigDecimal newPrice, Long categoryId);


    @Query("select p.id from Product p where p.category = :category")
    List<ProductSummary> findByCategory(@Param("category") Category category);
}