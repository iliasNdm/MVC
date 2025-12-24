package org.example.examen_blanc.metier;

import org.example.examen_blanc.dao.entities.Conference;
import org.example.examen_blanc.dao.repositories.ConferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConferenceService implements IConferenceService {

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Override
    public Conference addConference(Conference conference) {

        if (conference.getHeureDebut() != null && conference.getHeureFin() != null
                && conference.getHeureFin().isAfter(conference.getHeureDebut())) {
            return conferenceRepository.save(conference);
        } else {
            System.out.println("Erreur");
            return null;
        }
    }

    @Override
    public List<Conference> getConferencesBySpeaker(Integer speakerId) {
        return conferenceRepository.findBySpeakerId(speakerId);
    }
}