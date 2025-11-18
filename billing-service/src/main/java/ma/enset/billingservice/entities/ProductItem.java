package ma.enset.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.billingservice.model.Product;

@Entity
@AllArgsConstructor @NoArgsConstructor @Builder @Setter @Getter
public class ProductItem {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private int quantity;
    private double price;
    @ManyToOne
    private Bill bill;
    @Transient
    private Product product;
}
