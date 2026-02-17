package com.example.eventsignup.controller;

import com.example.eventsignup.entity.Participant;
import com.example.eventsignup.service.ParticipantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SignUpController {
    
    @Autowired
    private ParticipantService participantService;
    
    @GetMapping("/signup")
    public String showSignUpForm(Model model) {
        model.addAttribute("participant", new Participant());
        model.addAttribute("participantCount", participantService.getParticipantCount());
        return "signup";
    }
    
    @PostMapping("/signup")
    public String submitSignUp(@Valid @ModelAttribute("participant") Participant participant,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("participantCount", participantService.getParticipantCount());
            return "signup";
        }
        
        try {
            participantService.saveParticipant(participant);
            return "success";
        } catch (IllegalStateException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "error";
        }
    }
    
    @GetMapping("/participants")
    public String showParticipants(Model model) {
        model.addAttribute("participants", participantService.getAllParticipants());
        model.addAttribute("participantCount", participantService.getParticipantCount());
        return "participants";
    }
    
    @GetMapping("/")
    public String home() {
        return "redirect:/signup";
    }
}
