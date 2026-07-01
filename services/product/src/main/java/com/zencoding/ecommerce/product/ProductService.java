package com.zencoding.ecommerce.product;

import com.zencoding.ecommerce.exception.ProductPurchaseException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public Integer create(ProductRequest request) {
        var product = productMapper.toEntity(request);
        return productRepository.save(product).getId();
    }

    public List<ProductPurchaseResponse> purchase(List<ProductPurchaseRequest> requests) {
        List<Integer> productIds = requests
                .stream()
                .map(ProductPurchaseRequest::getProductId)
                .toList();

        List<Product> products = productRepository.findAllByIdInOrderById(productIds);

        if (productIds.size() != products.size()) {
            throw new ProductPurchaseException("One or more products does not exists");
        }

        List<ProductPurchaseRequest> storedRequests = requests
                                                        .stream()
                                                        .sorted(Comparator.comparing(ProductPurchaseRequest::getProductId))
                                                        .toList();

        List<ProductPurchaseResponse> purchasedProduct = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            ProductPurchaseRequest productRequest = storedRequests.get(i);

            if (product.getQuantity() < productRequest.getQuantity()) {
                throw new ProductPurchaseException("Insufficient stock quantity for product with ID:: " + productRequest.getProductId());
            }

            double newQuantity = product.getQuantity() - productRequest.getQuantity();
            product.setQuantity(newQuantity);
            productRepository.save(product);

            purchasedProduct.add(productMapper.toProductPurchaseResponse(product, productRequest.getQuantity()));
        }

        return null;
    }

    public ProductResponse findById(Integer id) {
        return productRepository.findById(id)
                .map(productMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }
}
