package in.learning.springTestingDemo.service;

import in.learning.springTestingDemo.entity.Product;
import in.learning.springTestingDemo.entity.ProductResponseDto;
import in.learning.springTestingDemo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {

   private final ProductRepository productRepository;

   public ProductService(ProductRepository productRepository) {
       this.productRepository = productRepository;
   }

   public Product findById(Long id) {
       Optional<Product> product = productRepository.findById(id);
       if(product.isEmpty()) {
           throw new RuntimeException("Product Does Not Found");
       }
       return product.get();
   }

   public ProductResponseDto createProduct(Product product) {

       boolean isExist = productRepository.existsByName(product.getName());
       ProductResponseDto response = new ProductResponseDto();

       if(isExist) {
           response.setName(null);
           response.setMessage("Product Already Exists");
           return response;
       }
       productRepository.save(product);
       response.setName(product.getName());
       response.setMessage("Product Created Successfully");

       return response;
   }

}
