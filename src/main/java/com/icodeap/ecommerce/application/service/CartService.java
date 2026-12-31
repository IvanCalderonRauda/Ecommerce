package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.domain.ItemCart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CartService {
    private final List<ItemCart> itemCarts = new ArrayList<>();

    public List<ItemCart> addItemCart(ItemCart itemCart) {
        if (itemCart == null || itemCart.getQuantity() == null || itemCart.getQuantity() <= 0) {
            return itemCarts;
        }
        for (ItemCart item : itemCarts) {
            if (Objects.equals(item.getIdProduct(), itemCart.getIdProduct())) {
                item.setQuantity(item.getQuantity() + itemCart.getQuantity());
                return itemCarts;
            }
        }
        itemCarts.add(itemCart);
        return itemCarts;
    }

    public BigDecimal getTotalCart() {
        return itemCarts.stream()
                .map(ItemCart::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<ItemCart> removeAllItems() {
        itemCarts.clear();
        return itemCarts;
    }

    public List<ItemCart> removeItemCart(Integer idProduct) {
        itemCarts.removeIf(item -> Objects.equals(item.getIdProduct(), idProduct));
        return itemCarts;
    }

    public List<ItemCart> getItemCarts() {
        return itemCarts;
    }
}
