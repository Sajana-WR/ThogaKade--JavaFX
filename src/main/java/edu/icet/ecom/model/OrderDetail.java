package edu.icet.ecom.model;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class OrderDetail {
    String oid;
    String itemCode;
    int OrderQTY;
    int Discount;

}
