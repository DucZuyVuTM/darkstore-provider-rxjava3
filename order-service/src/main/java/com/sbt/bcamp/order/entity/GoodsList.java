package com.sbt.bcamp.order.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "goods_list", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"order_id", "good_id"})
})
public class GoodsList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "order_id", nullable = false)
    private Integer orderId;

    @Column(name = "good_id", nullable = false)
    private Integer goodId;

    @Column(name = "count", nullable = false)
    private Integer count;
}
