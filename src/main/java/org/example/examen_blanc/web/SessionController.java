package org.example.examen_blanc.web;

import org.example.examen_blanc.dao.entities.Moderateur;
import org.example.examen_blanc.dao.entities.Salle;
import org.example.examen_blanc.dao.entities.Session;
import org.example.examen_blanc.dao.repositories.ModerateurRepository;
import org.example.examen_blanc.dao.repositories.SalleRepository;
import org.example.examen_blanc.dao.repositories.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class SessionController {

    @Autowired
    private SessionRepository sessionRepository;

    @Autowired
    private SalleRepository salleRepository;

    @Autowired
    private ModerateurRepository moderateurRepository;

    // LIST
    @GetMapping("/getSessionsList")
    public String getAllSessions(Model model) {
        List<Session> sessions = sessionRepository.findAll();
        model.addAttribute("listSessions", sessions);
        return "listSession";
    }

    // FORM ADD
    @GetMapping("/ajoutersession")
    public String ajouterSession(Model model) {
        model.addAttribute("listSalles", salleRepository.findAll());
        model.addAttribute("listModerateurs", moderateurRepository.findAll());
        return "addSession";
    }

    // ADD
    @PostMapping("/ajoutersession")
    public String ajouterSessionDB(Model model,
                                   @RequestParam(name = "nom") String nom,
                                   @RequestParam(name = "salleId") Integer salleId,
                                   @RequestParam(name = "moderateurId") Integer moderateurId) {

        Salle salle = salleRepository.findById(salleId).orElse(null);
        Moderateur moderateur = moderateurRepository.findById(moderateurId).orElse(null);

        Session session = new Session();
        session.setNom(nom);
        session.setSalle(salle);
        session.setModerateur(moderateur);

        sessionRepository.save(session);
        return getAllSessions(model);
    }

    // FORM EDIT
    @GetMapping("/editsession")
    public String editSession(Model model, @RequestParam(name = "id") Integer id) {
        Session session = sessionRepository.findById(id).orElse(null);
        model.addAttribute("session", session);
        model.addAttribute("listSalles", salleRepository.findAll());
        model.addAttribute("listModerateurs", moderateurRepository.findAll());
        return "editSession";
    }

    // UPDATE
    @PostMapping("/updatesession")
    public String updateSession(Model model,
                                @RequestParam(name = "id") Integer id,
                                @RequestParam(name = "nom") String nom,
                                @RequestParam(name = "salleId") Integer salleId,
                                @RequestParam(name = "moderateurId") Integer moderateurId) {

        Salle salle = salleRepository.findById(salleId).orElse(null);
        Moderateur moderateur = moderateurRepository.findById(moderateurId).orElse(null);

        Session session = sessionRepository.findById(id).orElse(null);
        if (session != null) {
            session.setNom(nom);
            session.setSalle(salle);
            session.setModerateur(moderateur);
            sessionRepository.save(session);
        }
        return getAllSessions(model);
    }

    // DELETE
    @GetMapping("/deletesession")
    public String deleteSession(Model model, @RequestParam(name = "id") Integer id) {
        sessionRepository.deleteById(id);
        return getAllSessions(model);
    }
}