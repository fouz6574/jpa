package com.example.jpa.Service;

import com.example.jpa.Model.Product;
import com.example.jpa.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public void addProduct(Product product) {
        productRepository.save(product);
    }

    public boolean updateProduct(String id, Product product) {

        Product oldProduct = productRepository.findById(id).orElse(null);
        if (oldProduct == null) {
            return false;
        }

        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryId(product.getCategoryId());

        productRepository.save(oldProduct);
        return true;
    }

    public boolean deleteProduct(String id) {

        Product oldProduct = productRepository.findById(id).orElse(null);
        if (oldProduct == null) {
            return false;
        }

        productRepository.delete(oldProduct);
        return true;
    }

    public Product getProductById(String id) {
        return productRepository.findById(id).orElse(null);
    }

    public ArrayList<Product> getProductsByBudget(double budget) {

        ArrayList<Product> result = new ArrayList<>();
        List<Product> all = productRepository.findAll();

        for (int i = 0; i < all.size(); i++) {

            Product p = all.get(i);

            if (p.getPrice() <= budget) {
                result.add(p);
            }
        }

        return result;
    }

    public ArrayList<Product> getProductsByCategory(String categoryId) {

        ArrayList<Product> result = new ArrayList<>();
        List<Product> all = productRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            Product p = all.get(i);

            if (p.getCategoryId().equals(categoryId)) {
                result.add(p);
            }
        }

        return result;
    }

    public ArrayList<Product> getProductsSortedByPrice() {

        ArrayList<Product> sorted = new ArrayList<>(productRepository.findAll());

        sorted.sort((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));

        return sorted;
    }
}
