package com.re.session10_bai3.service;

import com.re.session10_bai3.model.entity.Product;
import com.re.session10_bai3.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private final ProductRepository productRepository;

    @Transactional
    public void importProduct(String sku, Long quantity, Long keeperId) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy SKU: " + sku));
        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);
        log.info("Import thành công: sku={}, quantity={}, keeperId={}", sku, quantity, keeperId);
    }

    @Transactional
    public void exportProduct(String sku, Long quantity, Long keeperId) {
        int updated = productRepository.exportProduct(sku, quantity);
        if (updated == 0) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
        log.info("Export thành công: sku={}, quantity={}, keeperId={}", sku, quantity, keeperId);
    }

    public List<Product> lowStockProducts() {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getQuantity() < 5)
                .toList();
    }
}
