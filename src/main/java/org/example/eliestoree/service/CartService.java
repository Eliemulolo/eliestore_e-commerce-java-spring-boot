package org.example.eliestoree.service;

import jakarta.transaction.Transactional;
import org.example.eliestoree.model.CartItem;
import org.example.eliestoree.model.Customer;
import org.example.eliestoree.model.Product;
import org.example.eliestoree.model.ShoppingCart;
import org.example.eliestoree.repository.CartItemRepository;
import org.example.eliestoree.repository.ProductRepository;
import org.example.eliestoree.repository.ShoppingCartRepository;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CartService {
    private final ShoppingCartRepository cartRepo;
    private final CartItemRepository itemRepo;
    private final ProductRepository productRepo;
    public CartService(ShoppingCartRepository cartRepo, CartItemRepository itemRepo, ProductRepository productRepo) {
        this.cartRepo = cartRepo; this.itemRepo = itemRepo; this.productRepo = productRepo;
    }

    public ShoppingCart getOrCreateCartForCustomer(Customer c) {
        // naive example: find cart by customer or create new
        return cartRepo.findAll().stream()
                .filter(cart->cart.getCustomer()!=null && cart.getCustomer().getId().equals(c.getId()))
                .findFirst().orElseGet(() -> {
                    ShoppingCart cart = new ShoppingCart();
                    cart.setCustomer(c);
                    return cartRepo.save(cart);
                });
    }

    public void addProduct(ShoppingCart cart, Long productId, int qty) {
        Product p = productRepo.findById(productId).orElseThrow();
        CartItem item = new CartItem();
        item.setProduct(p); item.setQuantity(qty); item.setCart(cart);
        cart.getItems().add(item);
        itemRepo.save(item);
        cartRepo.save(cart);
    }
}
