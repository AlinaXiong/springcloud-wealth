package com.wealth.product.controller;

import java.util.List;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.ProductView;
import com.wealth.product.dto.ProductUpsertRequest;
import com.wealth.product.entity.WealthProduct;
import com.wealth.product.repository.WealthProductRepository;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final WealthProductRepository wealthProductRepository;

    public ProductController(WealthProductRepository wealthProductRepository) {
        this.wealthProductRepository = wealthProductRepository;
    }

    @GetMapping
    @Cacheable("wealth-products")
    public ApiResponse<List<ProductView>> list() {
        return ApiResponse.success(wealthProductRepository.findAll().stream().map(this::toView).toList());
    }

    @GetMapping("/{id}")
    @Cacheable(value = "wealth-products", key = "#p0")
    public ApiResponse<ProductView> detail(@PathVariable("id") Long id) {
        return wealthProductRepository.findById(id)
                .map(product -> ApiResponse.success(toView(product)))
                .orElseGet(() -> ApiResponse.fail("product not found"));
    }

    @PostMapping
    @CacheEvict(value = "wealth-products", allEntries = true)
    public ApiResponse<ProductView> create(@Valid @RequestBody ProductUpsertRequest request) {
        WealthProduct saved = wealthProductRepository.save(toEntity(null, request));
        return ApiResponse.success("product created", toView(saved));
    }

    @PutMapping("/{id}")
    @CacheEvict(value = "wealth-products", allEntries = true)
    public ApiResponse<ProductView> update(@PathVariable("id") Long id, @Valid @RequestBody ProductUpsertRequest request) {
        if (!wealthProductRepository.existsById(id)) {
            return ApiResponse.fail("product not found");
        }
        WealthProduct saved = wealthProductRepository.save(toEntity(id, request));
        return ApiResponse.success("product updated", toView(saved));
    }

    @DeleteMapping("/{id}")
    @CacheEvict(value = "wealth-products", allEntries = true)
    public ApiResponse<Void> delete(@PathVariable("id") Long id) {
        if (!wealthProductRepository.existsById(id)) {
            return ApiResponse.fail("product not found");
        }
        wealthProductRepository.deleteById(id);
        return ApiResponse.success("product deleted", null);
    }

    private ProductView toView(WealthProduct product) {
        return new ProductView(
                product.getId(),
                product.getCode(),
                product.getName(),
                product.getCategory(),
                product.getRiskLevel(),
                product.getNav(),
                product.getAnnualYield(),
                product.getEnabled()
        );
    }

    private WealthProduct toEntity(Long id, ProductUpsertRequest request) {
        return new WealthProduct(
                id,
                request.code(),
                request.name(),
                request.category(),
                request.riskLevel(),
                request.nav(),
                request.annualYield(),
                request.enabled()
        );
    }
}
