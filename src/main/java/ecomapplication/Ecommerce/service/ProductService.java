package ecomapplication.Ecommerce.service;

import ecomapplication.Ecommerce.dto.*;
import ecomapplication.Ecommerce.model.Address;
import ecomapplication.Ecommerce.model.Product;
import ecomapplication.Ecommerce.model.User;
import ecomapplication.Ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<ProductResponseDTO> fetchAllProducts(){

        return productRepository.findAll().stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }
//    public void createProduct(ProductRequestDTO productRequestDTO){
//        Product product = new Product();
//        updateProductFromRequest(product,productRequestDTO);
//        productRepository.save(product);
//    }

    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO){
        Product product = new Product();
        updateProductFromRequest(product,productRequestDTO);
        Product savedProduct = productRepository.save(product);
        return mapToProductResponse(savedProduct);

    }
    private void updateProductFromRequest(Product product, ProductRequestDTO productRequestDTO) {
       product.setName(productRequestDTO.getName());
       product.setDescription(productRequestDTO.getDescription());
       product.setCategory(productRequestDTO.getCategory());
       product.setPrice(productRequestDTO.getPrice());
       product.setStockQuantity(productRequestDTO.getStockQuantity());
       product.setImageURL(productRequestDTO.getImageURL());
    }

    private ProductResponseDTO mapToProductResponse(Product product){
        ProductResponseDTO response = new ProductResponseDTO();
        response.setId(String.valueOf(product.getId()));
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setCategory(product.getCategory());
        response.setPrice(product.getPrice());
        response.setActive(product.getActive());
        response.setImageURL(product.getImageURL());
        response.setStockQuantity(product.getStockQuantity());

        return response;

    }


}
