package edu.icet.ecom.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Item {

    private String code;
    private String description;
    private String packSize;
    private double unitPrice;
    private int QtyOnHand;


}
