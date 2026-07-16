package org.example.fcgamesmicroservice.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "case_skin")
@ToString(exclude = "caseList")
@Getter
@Setter

@Slf4j

public class GameSkin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Long skinId;

    @ManyToMany(mappedBy = "gameSkinList")
    @JsonBackReference
    private List<Case> caseList = new ArrayList<>();

}
