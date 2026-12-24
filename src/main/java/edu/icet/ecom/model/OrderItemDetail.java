package edu.icet.ecom.model;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor


public class OrderItemDetail {
    private String itemCode;
    private String description;
    private double unitPrice;
    private int orderQty;
    private int discount;

    public double getTotal() {
        double subtotal = unitPrice * orderQty;
        return subtotal - (subtotal * discount / 100);
    }
}
