package edu.icet.ecom.model;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Order {
    String id;
    Date date;
    String customerId;
    String customerName;
}
