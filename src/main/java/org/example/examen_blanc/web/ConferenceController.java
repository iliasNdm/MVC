package org.example.examen_blanc.web;

import org.example.examen_blanc.dao.entities.Conference;
import org.example.examen_blanc.dao.entities.Session;
import org.example.examen_blanc.dao.entities.Speaker;
import org.example.examen_blanc.dao.repositories.ConferenceRepository;
import org.example.examen_blanc.dao.repositories.SessionRepository;
import org.example.examen_blanc.dao.repositories.SpeakerRepository;
import org.example.examen_blanc.metier.IConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
public class ConferenceController {

    @Autowired
    private IConferenceService conferenceService;

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private SpeakerRepository speakerRepository;

    // LIST
    @GetMapping("/getConferencesList")
    public String getAllConferences(Model model) {
        List<Conference> conferences = conferenceRepository.findAll();
        model.addAttribute("listConferences", conferences);
        return "listConference";
    }

    // dyal form
    @GetMapping("/ajouterconference")
    public String ajouterConference(Model model) {
        model.addAttribute("listSessions", sessionRepository.findAll());
        model.addAttribute("listSpeakers", speakerRepository.findAll());
        return "addConference";
    }

    // ADD
    @PostMapping("/ajouterconference")
    public String ajouterConferenceDB(Model model,
                                      @RequestParam(name = "titre") String titre,
                                      @RequestParam(name = "date") String date,
                                      @RequestParam(name = "heureDebut") String heureDebut,
                                      @RequestParam(name = "heureFin") String heureFin,
                                      @RequestParam(name = "description") String description,
                                      @RequestParam(name = "sessionId") Integer sessionId,
                                      @RequestParam(name = "speakerId") Integer speakerId) {

        Session session = sessionRepository.findById(sessionId).orElse(null);
        Speaker speaker = speakerRepository.findById(speakerId).orElse(null);

        Conference c = new Conference();
        c.setTitre(titre);
        c.setDate(LocalDate.parse(date));
        c.setHeureDebut(LocalTime.parse(heureDebut));
        c.setHeureFin(LocalTime.parse(heureFin));
        c.setDescription(description);
        c.setSession(session);
        c.setSpeaker(speaker);

        conferenceService.addConference(c);
        return getAllConferences(model);
    }

    // hadi dyal form
    @GetMapping("/editconference")
    public String editConference(Model model, @RequestParam(name = "id") Integer id) {
        Conference c = conferenceRepository.findById(id).orElse(null);
        model.addAttribute("conference", c);
        model.addAttribute("listSessions", sessionRepository.findAll());
        model.addAttribute("listSpeakers", speakerRepository.findAll());
        return "editConference";
    }

    // mise a jour
    @PostMapping("/updateconference")
    public String updateConference(Model model,
                                   @RequestParam(name = "id") Integer id,
                                   @RequestParam(name = "titre") String titre,
                                   @RequestParam(name = "date") String date,
                                   @RequestParam(name = "heureDebut") String heureDebut,
                                   @RequestParam(name = "heureFin") String heureFin,
                                   @RequestParam(name = "description") String description,
                                   @RequestParam(name = "sessionId") Integer sessionId,
                                   @RequestParam(name = "speakerId") Integer speakerId) {

        Session session = sessionRepository.findById(sessionId).orElse(null);
        Speaker speaker = speakerRepository.findById(speakerId).orElse(null);

        Conference c = conferenceRepository.findById(id).orElse(null);
        if (c != null) {
            c.setTitre(titre);
            c.setDate(LocalDate.parse(date));
            c.setHeureDebut(LocalTime.parse(heureDebut));
            c.setHeureFin(LocalTime.parse(heureFin));
            c.setDescription(description);
            c.setSession(session);
            c.setSpeaker(speaker);

            conferenceRepository.save(c);
        }
        return getAllConferences(model);
    }

    // DELETE
    @GetMapping("/deleteconference")
    public String deleteConference(Model model, @RequestParam(name = "id") Integer id) {
        conferenceRepository.deleteById(id);
        return getAllConferences(model);
    }

    // CONFERENCES BY SPEAKER
    @GetMapping("/conferencesBySpeaker")
    public String conferencesBySpeaker(Model model, @RequestParam(name = "speakerId") Integer speakerId) {
        List<Conference> confs = conferenceService.getConferencesBySpeaker(speakerId);
        model.addAttribute("listConferences", confs);
        return "listConference";
    }
}