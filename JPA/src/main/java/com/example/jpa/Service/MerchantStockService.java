package com.example.jpa.Service;

import com.example.jpa.Model.Merchant;
import com.example.jpa.Model.MerchantStock;
import com.example.jpa.Model.Product;
import com.example.jpa.Model.User;
import com.example.jpa.Repository.MerchantRepository;
import com.example.jpa.Repository.MerchantStockRepository;
import com.example.jpa.Repository.ProductRepository;
import com.example.jpa.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MerchantRepository merchantRepository;

    public List<MerchantStock> getMerchantStocks() {
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStock merchantStock) {
        merchantStockRepository.save(merchantStock);
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock) {

        MerchantStock old = merchantStockRepository.findById(id).orElse(null);
        if (old == null) {
            return false;
        }

        old.setProductId(merchantStock.getProductId());
        old.setMerchantId(merchantStock.getMerchantId());
        old.setStock(merchantStock.getStock());

        merchantStockRepository.save(old);
        return true;
    }

    public boolean deleteMerchantStock(String id) {

        MerchantStock old = merchantStockRepository.findById(id).orElse(null);
        if (old == null) {
            return false;
        }

        merchantStockRepository.delete(old);
        return true;
    }

    public boolean addStock(String productId, String merchantId, int amount) {

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                ms.setStock(ms.getStock() + amount);
                merchantStockRepository.save(ms);
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> compareMerchantsSimple(String productId) {

        ArrayList<String> result = new ArrayList<>();

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return result;
        }

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getProductId().equals(productId)) {

                String line = "Merchant: " + ms.getMerchantId()
                        + " | Stock: " + ms.getStock()
                        + " | Price: " + product.getPrice();

                result.add(line);
            }
        }
        return result;
    }

    public String freezeProduct(String userId, String productId, String merchantId) {

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "User not found";
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found";
        }

        Merchant merchant = merchantRepository.findById(merchantId).orElse(null);
        if (merchant == null) {
            return "Merchant not found";
        }

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                if (ms.getStock() <= 0) {
                    return "Out of stock";
                }

                ms.setStock(ms.getStock() - 1);
                merchantStockRepository.save(ms);

                return "Frozen successfully";
            }
        }
        return "Merchant not found";
    }

    public String unfreezeProduct(String userId, String productId, String merchantId) {

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "User not found";
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found";
        }

        Merchant merchant = merchantRepository.findById(merchantId).orElse(null);
        if (merchant == null) {
            return "Merchant not found";
        }

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                ms.setStock(ms.getStock() + 1);
                merchantStockRepository.save(ms);

                return "Unfrozen successfully";
            }
        }
        return "Merchant not found";
    }

    public Object createSharedCart(String user1, String user2, ArrayList<String> productIds) {

        User u1 = userRepository.findById(user1).orElse(null);
        if (u1 == null) {
            return "User 1 not found";
        }

        User u2 = userRepository.findById(user2).orElse(null);
        if (u2 == null) {
            return "User 2 not found";
        }

        ArrayList<Product> products = new ArrayList<>();

        for (int i = 0; i < productIds.size(); i++) {
            Product p = productRepository.findById(productIds.get(i)).orElse(null);

            if (p == null) {
                return "Invalid product in list";
            }

            products.add(p);
        }

        java.util.HashMap<String, Object> sharedCart = new java.util.HashMap<>();
        sharedCart.put("owner", user1);
        sharedCart.put("partner", user2);
        sharedCart.put("products", products);

        return sharedCart;
    }

    public String getMerchantCredibility(String merchantId) {

        int productCount = 0;
        int totalStock = 0;

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getMerchantId().equals(merchantId)) {
                productCount++;
                totalStock += ms.getStock();
            }
        }

        if (productCount == 0) {
            return "Merchant not found";
        }

        double avgStock = (double) totalStock / productCount;

        if (productCount >= 5 && avgStock <= 10) {
            return "High";
        }

        if (productCount >= 3 && avgStock <= 20) {
            return "Medium";
        }

        return "Low";
    }

    public ArrayList<Product> getProductsByMerchant(String merchantId) {

        ArrayList<Product> result = new ArrayList<>();

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {
            MerchantStock ms = all.get(i);

            if (ms.getMerchantId().equals(merchantId)) {

                Product p = productRepository.findById(ms.getProductId()).orElse(null);

                if (p != null) {
                    result.add(p);
                }
            }
        }

        return result;
    }
}
