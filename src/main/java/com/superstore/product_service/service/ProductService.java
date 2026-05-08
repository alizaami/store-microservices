package com.superstore.product_service.service;

import com.superstore.product_service.dto.ProductDto;
import org.springframework.web.bind.annotation.RequestBody;

public interface ProductService {

    void createProduct(@RequestBody ProductDto product);


}
