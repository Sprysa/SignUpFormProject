package com.example.eventsignup.service;

import com.example.eventsignup.entity.Participant;
import com.example.eventsignup.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipantService {
    
    private static final int MAX_PARTICIPANTS = 10;
    
    @Autowired
    private ParticipantRepository participantRepository;
    
    public Participant saveParticipant(Participant participant) {
        if (!canAddParticipant()) {
            throw new IllegalStateException("Event is full. Maximum " + MAX_PARTICIPANTS + " participants allowed.");
        }
        return participantRepository.save(participant);
    }
    
    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }
    
    public long getParticipantCount() {
        return participantRepository.count();
    }
    
    private boolean canAddParticipant() {
        return participantRepository.count() < MAX_PARTICIPANTS;
    }
}
