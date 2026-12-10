package com.example.helloworld;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/names")
public class NameController {

    private final NameMappingService nameMappingService;

    public NameController(NameMappingService nameMappingService) {
        this.nameMappingService = nameMappingService;
    }

    @GetMapping
    public List<NameMappingResponse> listAll() {
        return nameMappingService.findAll().stream()
                .map(mapping -> new NameMappingResponse(mapping.getShortName(), mapping.getFullName()))
                .toList();
    }

    @GetMapping("/{shortName}")
    public ResponseEntity<NameMappingResponse> search(@PathVariable String shortName) {
        return nameMappingService.findFullName(shortName)
                .map(fullName -> ResponseEntity.ok(new NameMappingResponse(shortName, fullName)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<NameMappingResponse> add(@RequestBody NameMappingRequest request) {
        if (request.shortName() == null || request.shortName().isBlank()
                || request.fullName() == null || request.fullName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "shortName and fullName are required");
        }

        NameMapping saved = nameMappingService.addMapping(request.shortName().trim(), request.fullName().trim());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new NameMappingResponse(saved.getShortName(), saved.getFullName()));
    }

    @DeleteMapping("/{shortName}")
    public ResponseEntity<Void> delete(@PathVariable String shortName) {
        boolean deleted = nameMappingService.deleteByShortName(shortName);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
