package org.example.examen_blanc.metier;

import org.example.examen_blanc.dao.entities.Conference;

import java.util.List;

public interface IConferenceService {
    Conference addConference(Conference conference);
    List<Conference> getConferencesBySpeaker(Integer speakerId);
}
