package com.csc340.prestopaws.DTO;

import com.csc340.prestopaws.entity.Item;

public class CartLine {

    private final Item item;
    private final int quantity;
    private final double lineTotal;

    public CartLine(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.lineTotal = item.getPrice() * quantity;
    }

    public Item getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getLineTotal() {
        return lineTotal;
    }
}
