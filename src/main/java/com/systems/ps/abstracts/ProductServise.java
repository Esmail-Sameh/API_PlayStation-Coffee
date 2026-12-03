package com.systems.ps.abstracts;

import com.systems.ps.dto.product.ProductCreate;
import com.systems.ps.dto.product.ProductUpdate;
import com.systems.ps.entities.Drink;

import java.util.List;
import java.util.UUID;

public interface ProductServise {

    public List<Drink> getAllProducts();

    public Drink getOneProduct(UUID productId);

    public Drink createProduct(ProductCreate product);

    public Drink updateProduct(UUID productId, ProductUpdate product);

    public String deleteProduct(UUID productId);


}
