package com.example.helloworld;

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

    public NameMapping addMapping(String shortName, String fullName) {
        if (nameMappingRepository.findByShortNameIgnoreCase(shortName).isPresent()) {
            throw new DuplicateNameException(shortName);
        }
        return nameMappingRepository.save(new NameMapping(shortName, fullName));
    }
}
