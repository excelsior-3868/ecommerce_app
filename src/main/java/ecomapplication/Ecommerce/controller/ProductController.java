package ecomapplication.Ecommerce.controller;

import ecomapplication.Ecommerce.dto.ProductRequestDTO;
import ecomapplication.Ecommerce.dto.ProductResponseDTO;
import ecomapplication.Ecommerce.dto.UserRequestDTO;
import ecomapplication.Ecommerce.dto.UserResponseDTO;
import ecomapplication.Ecommerce.model.Product;
import ecomapplication.Ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts(){
        return new ResponseEntity <> (productService.fetchAllProducts(),HttpStatus.OK);
    }

//    @PostMapping
//    public ResponseEntity<String> addProduct(@RequestBody ProductRequestDTO productRequestDTO){
//        productService.createProduct(productRequestDTO);
//        return ResponseEntity.ok("Product Added Successfully!!");
//    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> addProduct(@RequestBody ProductRequestDTO productRequestDTO){

        return new ResponseEntity<ProductResponseDTO>(productService.createProduct(productRequestDTO),HttpStatus.CREATED);
    }
}
