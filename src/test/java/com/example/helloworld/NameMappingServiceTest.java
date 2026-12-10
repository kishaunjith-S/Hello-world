package com.example.helloworld;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NameMappingServiceTest {

    @Mock
    private NameMappingRepository nameMappingRepository;

    @InjectMocks
    private NameMappingService nameMappingService;

    @Test
    void findFullNameReturnsValueWhenMappingExists() {
        when(nameMappingRepository.findByShortNameIgnoreCase("Kishaun"))
                .thenReturn(Optional.of(new NameMapping("Kishaun", "Kishaunjith Senthiljith")));

        assertThat(nameMappingService.findFullName("Kishaun")).contains("Kishaunjith Senthiljith");
    }

    @Test
    void findFullNameReturnsEmptyWhenNoMapping() {
        when(nameMappingRepository.findByShortNameIgnoreCase("Unknown")).thenReturn(Optional.empty());

        assertThat(nameMappingService.findFullName("Unknown")).isEmpty();
    }

    @Test
    void addMappingSavesNewEntry() {
        when(nameMappingRepository.findByShortNameIgnoreCase("Navei")).thenReturn(Optional.empty());
        when(nameMappingRepository.save(org.mockito.ArgumentMatchers.any(NameMapping.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        NameMapping saved = nameMappingService.addMapping("Navei", "Naveijith Indrajith");

        assertThat(saved.getShortName()).isEqualTo("Navei");
        assertThat(saved.getFullName()).isEqualTo("Naveijith Indrajith");

        ArgumentCaptor<NameMapping> captor = ArgumentCaptor.forClass(NameMapping.class);
        verify(nameMappingRepository).save(captor.capture());
        assertThat(captor.getValue().getShortName()).isEqualTo("Navei");
    }

    @Test
    void addMappingThrowsWhenShortNameAlreadyExists() {
        when(nameMappingRepository.findByShortNameIgnoreCase("Kishaun"))
                .thenReturn(Optional.of(new NameMapping("Kishaun", "Kishaunjith Senthiljith")));

        assertThatThrownBy(() -> nameMappingService.addMapping("Kishaun", "Someone Else"))
                .isInstanceOf(DuplicateNameException.class);
    }

    @Test
    void findAllReturnsMappingsInShortNameOrder() {
        List<NameMapping> mappings = List.of(
                new NameMapping("Kishaun", "Kishaunjith Senthiljith"),
                new NameMapping("Navei", "Naveijith Indrajith"));
        when(nameMappingRepository.findAllByOrderByShortNameAsc()).thenReturn(mappings);

        assertThat(nameMappingService.findAll()).isEqualTo(mappings);
    }

    @Test
    void deleteByShortNameRemovesExistingMappingAndReturnsTrue() {
        NameMapping existing = new NameMapping("Kishaun", "Kishaunjith Senthiljith");
        when(nameMappingRepository.findByShortNameIgnoreCase("Kishaun")).thenReturn(Optional.of(existing));

        boolean deleted = nameMappingService.deleteByShortName("Kishaun");

        assertThat(deleted).isTrue();
        verify(nameMappingRepository).delete(existing);
    }

    @Test
    void deleteByShortNameReturnsFalseWhenNoMappingExists() {
        when(nameMappingRepository.findByShortNameIgnoreCase("Unknown")).thenReturn(Optional.empty());

        boolean deleted = nameMappingService.deleteByShortName("Unknown");

        assertThat(deleted).isFalse();
        verify(nameMappingRepository, never()).delete(org.mockito.ArgumentMatchers.any());
    }
}
