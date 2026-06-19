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
@Table(name = "color")
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String hex;

    //  طرف معکوس رابطه + جلوگیری از حلقه JSON
    @ManyToMany(mappedBy = "colors", fetch = FetchType.LAZY)
    //چون از DTO استفاده کردیم دیگر به خط زیر نیازی نیست
    //@JsonIgnore //  این خط کلیدیه! از حلقه بی‌نهایت جلوگیری می‌کنه
    private List<Product> products;
}