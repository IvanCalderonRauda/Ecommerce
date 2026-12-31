package com.icodeap.ecommerce.application.service;

import com.icodeap.ecommerce.domain.ItemCart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CartServiceTest {

    private CartService cartService;

    @BeforeEach
    void setUp() {
        cartService = new CartService();
    }

    @Test
    void addItemCartAddsNewProductAndMergesExistingOne() {
        cartService.addItemCart(item(1, "Televisor", 1, "500.00"));
        cartService.addItemCart(item(2, "Mouse", 2, "25.50"));
        cartService.addItemCart(item(1, "Televisor", 2, "500.00"));

        List<ItemCart> items = cartService.getItemCarts();

        assertThat(items).hasSize(2);
        assertThat(items.get(0).getQuantity()).isEqualTo(3);
        assertThat(items.get(0).getTotalPrice()).isEqualByComparingTo("1500.00");
        assertThat(items.get(1).getQuantity()).isEqualTo(2);
        assertThat(items.get(1).getTotalPrice()).isEqualByComparingTo("51.00");
    }

    @Test
    void addItemCartIgnoresInvalidQuantity() {
        cartService.addItemCart(item(1, "Televisor", 0, "500.00"));
        cartService.addItemCart(item(1, "Televisor", null, "500.00"));
        cartService.addItemCart(null);

        assertThat(cartService.getItemCarts()).isEmpty();
    }

    @Test
    void getTotalCartReturnsZeroWhenEmpty() {
        assertThat(cartService.getTotalCart()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    void getTotalCartSumsAllItems() {
        cartService.addItemCart(item(1, "Televisor", 3, "500.00"));
        cartService.addItemCart(item(2, "Mouse", 2, "25.50"));

        assertThat(cartService.getTotalCart()).isEqualByComparingTo("1551.00");
    }

    @Test
    void removeItemCartRemovesOnlySelectedProduct() {
        cartService.addItemCart(item(1, "Televisor", 1, "500.00"));
        cartService.addItemCart(item(2, "Mouse", 2, "25.50"));

        cartService.removeItemCart(1);

        assertThat(cartService.getItemCarts())
                .extracting(ItemCart::getIdProduct)
                .containsExactly(2);
        assertThat(cartService.getTotalCart()).isEqualByComparingTo("51.00");
    }

    @Test
    void removeAllItemsClearsCart() {
        cartService.addItemCart(item(1, "Televisor", 1, "500.00"));
        cartService.addItemCart(item(2, "Mouse", 2, "25.50"));

        cartService.removeAllItems();

        assertThat(cartService.getItemCarts()).isEmpty();
        assertThat(cartService.getTotalCart()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    private ItemCart item(Integer idProduct, String nameProduct, Integer quantity, String price) {
        return new ItemCart(idProduct, nameProduct, quantity, new BigDecimal(price));
    }
}
