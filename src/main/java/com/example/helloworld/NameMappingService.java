package com.example.helloworld;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class NameMappingService {

    private final NameMappingRepository nameMappingRepository;

    public NameMappingService(NameMappingRepository nameMappingRepository) {
        this.nameMappingRepository = nameMappingRepository;
    }

    public Optional<String> findFullName(String shortName) {
        return nameMappingRepository.findByShortNameIgnoreCase(shortName)
                .map(NameMapping::getFullName);
    }

    public List<NameMapping> findAll() {
        return nameMappingRepository.findAllByOrderByShortNameAsc();
    }

    public NameMapping addMapping(String shortName, String fullName) {
        if (nameMappingRepository.findByShortNameIgnoreCase(shortName).isPresent()) {
            throw new DuplicateNameException(shortName);
        }
        return nameMappingRepository.save(new NameMapping(shortName, fullName));
    }

    public boolean deleteByShortName(String shortName) {
        Optional<NameMapping> existing = nameMappingRepository.findByShortNameIgnoreCase(shortName);
        existing.ifPresent(nameMappingRepository::delete);
        return existing.isPresent();
    }
}
