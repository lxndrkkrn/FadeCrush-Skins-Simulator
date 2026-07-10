package org.example.fadecrush.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fadecrush.enums.UserState;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;

@Entity
@Table(name = "users")
@Getter
@Setter
@ToString()

@Slf4j

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @NotNull
    @Email(message = "Недоступная почта")
    private String email;

    @NotNull
    @Size(min = 6, message = "Пароль должен содержать не менее 6 символов")
    private String password;

    @URL(message = "Недоступная ссылка")
    private String tradeUrl;

    private String tgAccount;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    private Profile profile;

    @NotNull
    @Enumerated(EnumType.STRING)
    private UserState state = UserState.PENDING;

    public void changeProfile(Profile newProfile) {
        if (newProfile == null) {
            if (this.profile != null) {
                this.profile.setUser(null);
            }
        } else {
            newProfile.setUser(this);
        }
        this.profile = newProfile;
        log.info("Пользователю (ID: {}) установлён профиль (ID: {})", this.id, this.profile.getId());
    }

    public void changeState(UserState state) {
        this.state = state;
        log.info("Пользователю {} выдан статус {}", this.id, state);
    }
}
