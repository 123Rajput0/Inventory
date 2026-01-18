package com.Catalogue.Repository;

import com.Catalogue.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Long>{

}