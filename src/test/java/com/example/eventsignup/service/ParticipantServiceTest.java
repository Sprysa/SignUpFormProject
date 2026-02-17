package com.example.eventsignup.service;

import com.example.eventsignup.entity.Participant;
import com.example.eventsignup.repository.ParticipantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ParticipantServiceTest {

    @Mock
    private ParticipantRepository participantRepository;

    @InjectMocks
    private ParticipantService participantService;

    private Participant testParticipant;

    @BeforeEach
    void setUp() {
        testParticipant = new Participant("John Doe", 25);
    }

    @Test
    @DisplayName("Should save participant when capacity is not full")
    void saveParticipant_WhenCapacityAvailable_ShouldSave() {
        // Arrange
        when(participantRepository.count()).thenReturn(5L);
        when(participantRepository.save(testParticipant)).thenReturn(testParticipant);

        // Act
        Participant saved = participantService.saveParticipant(testParticipant);

        // Assert
        assertNotNull(saved);
        assertEquals("John Doe", saved.getName());
        assertEquals(25, saved.getAge());
        verify(participantRepository, times(1)).save(testParticipant);
    }

    @Test
    @DisplayName("Should throw exception when event is full (10 participants)")
    void saveParticipant_WhenFull_ShouldThrowException() {
        // Arrange
        when(participantRepository.count()).thenReturn(10L);

        // Act & Assert
        IllegalStateException exception = assertThrows(
            IllegalStateException.class,
            () -> participantService.saveParticipant(testParticipant)
        );
        
        assertTrue(exception.getMessage().contains("Event is full"));
        verify(participantRepository, never()).save(any());
    }
}
