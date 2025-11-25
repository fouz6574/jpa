package com.example.jpa.Service;

import com.example.jpa.Model.User;
import com.example.jpa.Model.Product;
import com.example.jpa.Model.MerchantStock;
import com.example.jpa.Repository.UserRepository;
import com.example.jpa.Repository.ProductRepository;
import com.example.jpa.Repository.MerchantStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MerchantStockRepository merchantStockRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(String id, User user) {

        User oldUser = userRepository.findById(id).orElse(null);
        if (oldUser == null) {
            return false;
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());

        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(String id) {

        User oldUser = userRepository.findById(id).orElse(null);
        if (oldUser == null) {
            return false;
        }

        userRepository.delete(oldUser);
        return true;
    }

    public User getUserById(String id) {
        return userRepository.findById(id).orElse(null);
    }


    public String buyProduct(String userId, String productId, String merchantId) {

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "User not found";
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found";
        }

        List<MerchantStock> all = merchantStockRepository.findAll();

        for (int i = 0; i < all.size(); i++) {

            MerchantStock ms = all.get(i);

            if (ms.getProductId().equals(productId) &&
                    ms.getMerchantId().equals(merchantId)) {

                if (ms.getStock() <= 0) {
                    return "Out of stock";
                }

                if (user.getBalance() < product.getPrice()) {
                    return "Insufficient balance";
                }

                ms.setStock(ms.getStock() - 1);
                merchantStockRepository.save(ms);

                user.setBalance(user.getBalance() - product.getPrice());
                userRepository.save(user);

                return "Success";
            }
        }
        return "Merchant stock not found";
    }
}
