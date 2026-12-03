package com.systems.ps.controller;

import com.systems.ps.abstracts.ProductServise;
import com.systems.ps.dto.product.ProductCreate;
import com.systems.ps.dto.product.ProductUpdate;
import com.systems.ps.entities.Drink;
import com.systems.ps.shared.error.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/product")
public class ProductController {

    @Autowired
    private ProductServise productServise;

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Drink>>> getAllProducts() {
        List<Drink> drink = productServise.getAllProducts();
        return new ResponseEntity<>(new GlobalResponse<>(drink), HttpStatus.OK);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<GlobalResponse<Drink>> getOneProduct(
            @PathVariable @Valid UUID productId) {
        Drink drink = productServise.getOneProduct(productId);
        return new ResponseEntity<>(new GlobalResponse<>(drink), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Drink>> createProduct(
            @RequestBody @Valid ProductCreate productCreate
    ) {
        Drink drink = productServise.createProduct(productCreate);
        return new ResponseEntity<>(new GlobalResponse<>(drink), HttpStatus.CREATED);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<GlobalResponse<Drink>> updateProduct(
            @PathVariable @Valid UUID productId,
            @RequestBody @Valid ProductUpdate productUpdate
    ) {
        Drink drink = productServise.updateProduct(productId, productUpdate);
        return new ResponseEntity<>(new GlobalResponse<>(drink), HttpStatus.OK);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<GlobalResponse<String>> deleteProduct(
            @PathVariable @Valid UUID productId
    ) {
        String message = productServise.deleteProduct(productId);
        return new ResponseEntity<>(new GlobalResponse<>(message), HttpStatus.OK);

    }


}
