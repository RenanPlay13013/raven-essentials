package net.loyalnetwork.ravenessentials.economy.infrastructure;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "economy_accounts")
public class EconomyAccountEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String currency;

    @Column(name = "player_id", nullable = false)
    private String playerId;

    @Column(nullable = false, precision = 38, scale = 18)
    private BigDecimal balance;

    public EconomyAccountEntity(String id, String currency, String playerId, BigDecimal balance) {
        this.id = id;
        this.currency = currency;
        this.playerId = playerId;
        this.balance = balance;
    }
}
