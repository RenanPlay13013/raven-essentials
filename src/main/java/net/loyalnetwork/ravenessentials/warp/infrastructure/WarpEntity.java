package net.loyalnetwork.ravenessentials.warp.infrastructure;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.loyalnetwork.coffeelib.database.location.CoffeeLocation;

@Entity
@Table(name = "warps")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class WarpEntity {
    @Id
    @Column(length = 64)
    private String name;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "world", column = @Column(name = "dimension", nullable = false)),
            @AttributeOverride(name = "x", column = @Column(name = "x", nullable = false)),
            @AttributeOverride(name = "y", column = @Column(name = "y", nullable = false)),
            @AttributeOverride(name = "z", column = @Column(name = "z", nullable = false)),
            @AttributeOverride(name = "yaw", column = @Column(name = "yaw", nullable = false)),
            @AttributeOverride(name = "pitch", column = @Column(name = "pitch", nullable = false)),
            @AttributeOverride(name = "savedAt", column = @Column(name = "saved_at"))
    })
    private CoffeeLocation location;

    WarpEntity(String name, CoffeeLocation location) {
        this.name = name;
        this.location = location;
    }

    public String name() {
        return name;
    }

    public CoffeeLocation location() {
        return location;
    }

    void update(CoffeeLocation location) {
        this.location = location;
    }
}
