package org.example.fcgamesmicroservice.services.domain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.fcgamesmicroservice.repositories.CaseRepository;
import org.example.fcgamesmicroservice.repositories.GameSkinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor

public class CaseService {

    private final CaseRepository caseRepository;
    private final GameSkinRepository gameSkinRepository;

    @Transactional
    public Case

}
