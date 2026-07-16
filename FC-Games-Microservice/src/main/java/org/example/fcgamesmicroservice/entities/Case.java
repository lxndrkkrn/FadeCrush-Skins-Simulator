package org.example.fcgamesmicroservice.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.example.fcgamesmicroservice.enums.CaseStatus;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cases")
@ToString
@Getter
@Setter

@Slf4j

public class Case {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private String name;

    @NotNull
    private String collection;

    @NotNull
    @Positive(message = "Цена должна быть положительной")
    private BigDecimal price;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CaseStatus status;

    @NotNull
    @URL(message = "В поле caseImage должна быть ссылка на картинку")
    private String caseImage;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "case_skin",
            joinColumns = @JoinColumn(name = "case_id"),
            inverseJoinColumns = @JoinColumn(name = "skin_id")
    )
    @JsonManagedReference
    private List<GameSkin> gameSkinList = new ArrayList<>();

    public void addSkin(GameSkin skin) {
        this.gameSkinList.add(skin);
        skin.getCaseList().add(this);
    }

    public void removeSkin(GameSkin skin) {
        this.gameSkinList.remove(skin);
        skin.getCaseList().remove(this);
    }

}
