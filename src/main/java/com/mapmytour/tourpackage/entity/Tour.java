package com.mapmytour.tourpackage.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tours")
public class Tour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="image_link")
    private String image;

    @Column(name="discount_percentage")
    private Integer discountInPercentage;

    @Column(name="title", nullable = false, length = 100)
    private String title;

    @Column(name="description", nullable = false, length = 1000)
    private String description;

    @Column(name="duration", nullable = false)
    private String duration;

    @Column(name="actual_price", nullable = false)
    private BigDecimal actualPrice;

    @Column(name="discounted_price", nullable = false)
    private BigDecimal discountedPrice;
}
