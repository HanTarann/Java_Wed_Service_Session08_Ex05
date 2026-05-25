package ra.edu.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "account_balance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountBalance {
    @Id
    private String username;

    private Double cashAvailable;
}