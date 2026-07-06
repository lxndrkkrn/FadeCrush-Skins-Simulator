package org.example.fadecrush.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import jakarta.websocket.server.ServerEndpoint;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.fadecrush.Enum.UserState;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;

@Entity
@Table(name = "users")
@Getter
@Setter
@ToString()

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

    @NotNull
    @PositiveOrZero
    private BigDecimal balance = new BigDecimal("0");

    @URL(message = "Недоступная ссылка")
    private String tradeUrl;

    private String tgAccount;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    private Profile profile;

    @NotNull
    @Enumerated(EnumType.STRING)
    private UserState state = UserState.ACTIVE;

    public void setProfile(Profile newProfile) {
        if (newProfile == null) {
            if (this.profile != null) {
                this.profile.setUser(null);
            }
        } else {
            newProfile.setUser(this);
        }
        this.profile = newProfile;
    }

    public void banUser() {
        this.state = UserState.BANNED;
    }

    public void pardonUser() {
        this.state = UserState.ACTIVE;
    }
}
