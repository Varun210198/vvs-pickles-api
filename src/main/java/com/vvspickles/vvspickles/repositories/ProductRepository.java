package com.vvspickles.vvspickles.repositories;

import com.vvspickles.vvspickles.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
