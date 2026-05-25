package com.re.session10_bai3.controller;

import com.re.session10_bai3.model.entity.Product;
import com.re.session10_bai3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/import")
    public void importProduct(@RequestParam String sku, @RequestParam Long quantity, @RequestParam Long keeperId) {
        inventoryService.importProduct(sku, quantity, keeperId);
    }

    @PostMapping("/export")
    public void exportProduct(@RequestParam String sku, @RequestParam Long quantity, @RequestParam Long keeperId) {
        inventoryService.exportProduct(sku, quantity, keeperId);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStockProducts() {
        return inventoryService.lowStockProducts();
    }
}
