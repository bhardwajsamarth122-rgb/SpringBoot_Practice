package in.learning.springTestingDemo.controller;

import in.learning.springTestingDemo.entity.Product;
import in.learning.springTestingDemo.entity.ProductResponseDto;
import in.learning.springTestingDemo.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDto> createProduct(
            @RequestBody Product product) {
        ProductResponseDto response = productService.createProduct(product);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return ResponseEntity.status(200).body(
                productService.findById(id)
        );
    }
}
