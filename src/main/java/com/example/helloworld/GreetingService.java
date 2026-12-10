package com.example.helloworld;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private final NameMappingRepository nameMappingRepository;

    public GreetingService(NameMappingRepository nameMappingRepository) {
        this.nameMappingRepository = nameMappingRepository;
    }

    public String resolveName(String name) {
        return nameMappingRepository.findByShortNameIgnoreCase(name)
                .map(NameMapping::getFullName)
                .orElse(name);
    }
}
