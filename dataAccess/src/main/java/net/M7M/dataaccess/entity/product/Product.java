package net.M7M.dataaccess.entity.product;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "product") // مشخص کردن نام جدول
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String SKU;
    private String brand;
    private String model;
    private Long price;

    //  رابطه ManyToMany اصلاح شده
    @ManyToMany(fetch = FetchType.LAZY) // LAZY برای کارایی بهتر
    @JoinTable(
            name = "product_color", // نام استاندارد
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "color_id")
    )
    private List<Color> colors;
}