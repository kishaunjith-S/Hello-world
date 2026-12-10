package com.example.helloworld;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NameMappingRepository extends JpaRepository<NameMapping, Long> {

    Optional<NameMapping> findByShortNameIgnoreCase(String shortName);

    List<NameMapping> findAllByOrderByShortNameAsc();
}
