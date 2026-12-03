package com.systems.ps.servise;

import com.systems.ps.abstracts.ProductServise;
import com.systems.ps.dto.product.ProductCreate;
import com.systems.ps.dto.product.ProductUpdate;
import com.systems.ps.entities.Drink;
import com.systems.ps.repositpories.ProductRepo;
import com.systems.ps.shared.error.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductServiseImpl implements ProductServise {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<Drink> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Drink getOneProduct(UUID productId) {
        Drink drink = productRepo.findById(productId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Product with id" + productId + " not found"));
        return drink;
    }

    @Override
    public Drink createProduct(ProductCreate productCreate) {
        Drink drink = new Drink();
        drink.setName(productCreate.name());
        drink.setPrice(productCreate.price());
        drink.setActive(productCreate.isActive());
        productRepo.save(drink);
        return drink;
    }

    @Override
    public Drink updateProduct(UUID productId, ProductUpdate productUpdate) {
        Drink drink = productRepo.findById(productId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Product with id" + productId + " not found"));
        drink.setName(productUpdate.name());
        drink.setPrice(productUpdate.price());
        drink.setActive(productUpdate.isActive());
        productRepo.save(drink);

        return drink;
    }

    @Override
    public String deleteProduct(UUID productId) {

        Drink drink = productRepo.findById(productId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Product with id" + productId + " not found"));
        productRepo.delete(drink);

        return "device is deleted";
    }
}
