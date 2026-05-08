package com.superstore.product_service.controller;

import com.superstore.product_service.dto.ProductDto;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/product")
public class ProductController {

    private Log logger = LogFactory.getLog(ProductController.class);

    @PostMapping("/save")
    public void createProduct(@RequestBody ProductDto product) {

    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable long id) {

    }

    @GetMapping("/products")
    public Page<ProductDto> productList(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size,
                                        @RequestParam(defaultValue = "id") String sortBy) {
        logger.info("*****  productList *********");
        logger.info("Page: " + page);
        logger.info("Size: " + size);
        logger.info("SortBy: " + sortBy);
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return null;
    }

    @GetMapping("/products/{id}")
    public ProductDto getProductById(@PathVariable long id) {
        return null;
    }

    @PutMapping("/update")
    public void updateProduct(@RequestBody ProductDto product) {

    }

}
