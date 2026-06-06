package com.bai2;

import com.bai2.entity.Product;
import com.bai2.repository.ProductRepository;
import com.bai2.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldIncreaseStockSuccessfully() {

        Product product = new Product("P01", 100);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result = productService.updateStock("P01", 20);

        assertThat(result).isEqualTo(120);

        verify(productRepository).save(product);
    }

    @Test
    void shouldDecreaseStockSuccessfully() {

        Product product = new Product("P01", 100);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result = productService.updateStock("P01", -30);

        assertThat(result).isEqualTo(70);

        verify(productRepository).save(product);
    }

    @Test
    void shouldThrowExceptionWhenStockWouldBecomeNegative() {

        Product product = new Product("P01", 10);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(
                () -> productService.updateStock("P01", -20)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");

        verify(productRepository, never())
                .save(any());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(productRepository.findById("P99"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(
                () -> productService.updateStock("P99", 10)
        )
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: P99");

        verify(productRepository, never())
                .save(any());
    }

    @Test
    void shouldCallSaveExactlyOneTimeAfterUpdate() {

        Product product = new Product("P01", 50);

        when(productRepository.findById("P01"))
                .thenReturn(Optional.of(product));

        productService.updateStock("P01", 10);

        verify(productRepository, times(1))
                .save(product);
    }
}