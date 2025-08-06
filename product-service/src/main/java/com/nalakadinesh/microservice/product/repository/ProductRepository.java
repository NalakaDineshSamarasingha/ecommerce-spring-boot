package com.nalakadinesh.microservice.product.repository;

import com.nalakadinesh.microservice.product.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
