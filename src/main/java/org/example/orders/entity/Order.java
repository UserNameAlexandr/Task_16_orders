package org.example.orders.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Order {
    private Long id;
    private String name;
    private String address;
    private String status;
}
