package edu.icet.ecom.model;

import lombok.*;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Order {
    String id;
    LocalDate date;
    String customerId;
    String customerName;
}
