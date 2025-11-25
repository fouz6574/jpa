package com.example.jpa.Repository;

import com.example.jpa.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantStockRepository extends JpaRepository<MerchantStock, String> {
}
