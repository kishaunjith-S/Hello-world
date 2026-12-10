package com.example.helloworld;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class NameMappingRepositoryTest {

    @Autowired
    private NameMappingRepository nameMappingRepository;

    @Test
    void findsSeededMappingCaseInsensitively() {
        Optional<NameMapping> result = nameMappingRepository.findByShortNameIgnoreCase("kishaun");

        assertThat(result).isPresent();
        assertThat(result.get().getFullName()).isEqualTo("Kishaunjith Senthiljith");
    }

    @Test
    void returnsEmptyWhenNameNotSeeded() {
        Optional<NameMapping> result = nameMappingRepository.findByShortNameIgnoreCase("NoSuchName");

        assertThat(result).isEmpty();
    }
}
