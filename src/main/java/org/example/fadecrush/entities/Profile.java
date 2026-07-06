package org.example.fadecrush.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@ToString()

public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotNull
    @Min(value = 0, message = "Невозможно иметь менее 0 открытых кейсов")
    private Integer caseCount = 0;

    @NotNull
    @Min(value = 0, message = "Невозможно иметь менее 0 сделанных апгрейдов")
    private Integer upgradeCount = 0;

    @NotNull
    @Min(value = 0, message = "Невозможно иметь менее 0 подписанных контрактов")
    private Integer contractCount = 0;

    @NotNull
    @Min(value = 0, message = "Невозможно иметь менее 0 полётов авиатора")
    private Integer aviatorCount = 0;

    @NotNull
    @Min(value = 0, message = "Невозможно иметь менее 0 попыток в игре 'Mine'")
    private Integer mineCount = 0;

    @NotNull
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "skin_ids", columnDefinition = "jsonb")
    private List<Long> skinIdList = new ArrayList<>();

    @NotNull
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "transaction_ids", columnDefinition = "jsonb")
    private List<Long> transactionIdList = new ArrayList<>();

    public void addSkinId(Long id) {
        if (id != null) {
            this.skinIdList.add(id);
        }
    }

    public void addTransactionId(Long id) {
        if (id != null) {
            this.transactionIdList.add(id);
        }
    }

    public void addCaseCount() {
        this.caseCount++;
    }

    public void addUpgradeCount() {
        this.upgradeCount++;
    }

    public void addContractCount() {
        this.contractCount++;
    }

    public void addAviatorCount() {
        this.aviatorCount++;
    }

    public void addMineCount() { this.mineCount++; }

}
