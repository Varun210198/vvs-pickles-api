package com.vvspickles.vvspickles.controllers;

import com.vvspickles.vvspickles.Commons.AuthenticationCommons;
import com.vvspickles.vvspickles.DTOs.UserDto;
import com.vvspickles.vvspickles.Exceptions.UnauthorizedRequestException;
import com.vvspickles.vvspickles.FeignClient.UserServiceClient;
import com.vvspickles.vvspickles.models.Product;
import com.vvspickles.vvspickles.services.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final AuthenticationCommons authenticationCommons;
    private final UserServiceClient userServiceClient;


    public ProductController(ProductService service, AuthenticationCommons authenticationCommons, UserServiceClient userServiceClient) {
        this.productService = service;
        this.authenticationCommons = authenticationCommons;
        this.userServiceClient = userServiceClient;
    }

    @GetMapping
    public ResponseEntity<Page<Product>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<Product> products =  productService.getAllProducts(page, size);
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @GetMapping("/{id}")
    // if token is not passed it will throw an BadRequestException  400
    // if token passed and not a valid token, 401 UnauthorizedException
    public ResponseEntity<Product> get(@PathVariable Long id, @RequestHeader("Authorization") String token) {
        if(userServiceClient.validate(token)) {
            return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
        }
        throw new  UnauthorizedRequestException("Unauthorized Exception");

        //        if(!authenticationCommons.validateToken(token)){
//            throw new  UnauthorizedRequestException("Unauthorized Exception");
//        }
//        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }


    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product updatedProduct
    ) {
        return productService.updateProduct(id, updatedProduct);
    }
}
