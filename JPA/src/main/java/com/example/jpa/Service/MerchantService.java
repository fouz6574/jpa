package com.example.jpa.Service;

import com.example.jpa.Model.Merchant;
import com.example.jpa.Repository.MerchantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public List<Merchant> getMerchants() {
        return merchantRepository.findAll();
    }


    public String addMerchant(Merchant merchant) {

        Merchant existing = merchantRepository.findById(merchant.getId()).orElse(null);

        if (existing != null) {
            return "its duoplicte";
        }

        merchantRepository.save(merchant);
        return "added";
    }

    public String updateMerchant(String id, Merchant merchant) {

        Merchant oldMerchant = merchantRepository.findById(id).orElse(null);

        if (oldMerchant == null) {
            return "not found";
        }

        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);

        return "updated";
    }


    public String deleteMerchant(String id) {

        Merchant oldMerchant = merchantRepository.findById(id).orElse(null);

        if (oldMerchant == null) {
            return "not found";
        }

        merchantRepository.delete(oldMerchant);
        return "deleted";
    }


    public Merchant getMerchantById(String id) {
        return merchantRepository.findById(id).orElse(null);
    }
}
