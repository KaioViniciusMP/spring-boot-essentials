package br.com.kaiodev.spring_boot_essentials.service;

import br.com.kaiodev.spring_boot_essentials.database.model.ProductEntity;
import br.com.kaiodev.spring_boot_essentials.dto.ProductDto;
import br.com.kaiodev.spring_boot_essentials.exception.NotFoundException;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private  static final List<ProductEntity> PRODUCTS = new ArrayList<>();

    static {
        PRODUCTS.add(ProductEntity.builder()
                .id(1)
                .name("Notebook")
                .price(new BigDecimal("2000"))
                .amount(10)
                .build());

        PRODUCTS.add(ProductEntity.builder()
                 .id(2)
                 .name("Mouse")
                 .price(new BigDecimal("150"))
                 .amount(50)
                 .build());

        PRODUCTS.add(ProductEntity.builder()
                 .id(3)
                 .name("Teclado")
                 .price(new BigDecimal("300"))
                 .amount(30)
                 .build());
    }


    public List<ProductEntity> findAll() {
        return new ArrayList<>(PRODUCTS);
    }

    public ProductEntity createdProduct(ProductDto productDto) {
        Integer indentify = PRODUCTS.stream()
                .mapToInt(ProductEntity::getId)
                .max()
                .orElse(0) + 1;

        ProductEntity newProduct = ProductEntity.builder()
                .id(indentify)
                .name(productDto.getName())
                .price(productDto.getPrice())
                .amount(productDto.getAmount())
                .build();

        PRODUCTS.add(newProduct);

        return newProduct;
    }

    public ProductEntity updateProduct(ProductDto productDto, Integer id) throws NotFoundException {
        ProductEntity product = PRODUCTS.stream()
                .filter(productEntity -> productEntity.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFoundException("Product not found"));

        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setAmount(productDto.getAmount());

        return product;
    }

    public void deleteProduct(Integer id) {
        PRODUCTS.removeIf(productEntity -> productEntity.getId().equals(id));
    }
}
