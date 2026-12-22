package in.learning.springTestingDemo.service;

import in.learning.springTestingDemo.entity.Product;
import in.learning.springTestingDemo.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnProductWhenProductExists() {
        // Arrangement
        Product product = new Product(
                1L, "Laptop", 50000, 10
        );

        when(productRepository.findById(1L)).
        thenReturn(Optional.of(product));

        // Act
        Product actualResult = productService.findById(1L);

        // Assert
        assertEquals(1L, actualResult.getId());
        assertEquals("Laptop", actualResult.getName());

        verify(productRepository).findById(1L);

    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        // Arrange
        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        // Action

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> productService.findById(99L));

        // assertion
        assertEquals("Product Does Not Found", exception.getMessage());

        verify(productRepository).findById(99L);

    }

    
}
