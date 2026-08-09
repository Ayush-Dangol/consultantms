package com.example.consultantms.service;

import com.example.consultantms.entity.Consultant;
import com.example.consultantms.repository.ConsultantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsultantServiceTest {

    @Mock
    private ConsultantRepository consultantRepository;

    @InjectMocks
    private ConsultantService consultantService;

    @Test
    void save_persistsConsultant() {
        Consultant consultant = new Consultant();
        consultant.setName("Alice");
        when(consultantRepository.save(consultant)).thenReturn(consultant);

        Consultant saved = consultantService.save(consultant);

        assertEquals("Alice", saved.getName());
        verify(consultantRepository, times(1)).save(consultant);
    }

    @Test
    void getById_throwsWhenNotFound() {
        when(consultantRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> consultantService.getById(99L));
    }

    @Test
    void delete_throwsWhenIdDoesNotExist() {
        when(consultantRepository.existsById(5L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> consultantService.delete(5L));
        verify(consultantRepository, never()).deleteById(anyLong());
    }

    @Test
    void delete_removesExistingConsultant() {
        when(consultantRepository.existsById(1L)).thenReturn(true);

        consultantService.delete(1L);

        verify(consultantRepository, times(1)).deleteById(1L);
    }
}