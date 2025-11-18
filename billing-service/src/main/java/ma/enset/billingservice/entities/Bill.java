package ma.enset.billingservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.billingservice.model.Customer;
import org.hibernate.cache.spi.support.CacheUtils;

import java.util.Date;
import java.util.List;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class Bill {
   @Id @GeneratedValue
    private Long id;
    private Date BilingDate;
    private Long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductItem> productItems;
    @Transient // pour dire que cet objet n'est une ebntité jpa dand la bdd
    private Customer customer;
}
