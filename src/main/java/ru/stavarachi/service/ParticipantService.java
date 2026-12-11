package ru.stavarachi.service;

import org.jetbrains.annotations.NotNull;
import ru.stavarachi.domain.Participant;
import ru.stavarachi.persistance.PostgresSQLParticipantPersistanse;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ParticipantService {
    private final PostgresSQLParticipantPersistanse postgresSQLParticipantPersistanse;

    public ParticipantService(PostgresSQLParticipantPersistanse postgresSQLParticipantPersistanse) {
        this.postgresSQLParticipantPersistanse = postgresSQLParticipantPersistanse;
    }

    public List<Participant> getAll() {
        return postgresSQLParticipantPersistanse.findAll();
    }

    public void save(Participant participant) {
        System.out.println("ParticipantService.save() вызван");

        if (participant == null) {
            throw new NullPointerException("Entity is null");
        }
        postgresSQLParticipantPersistanse.save(participant);

        System.out.println("ParticipantService.save() завершен");
    }

    public void update() {
        List<Participant> participantList = postgresSQLParticipantPersistanse.findAll();

        Collections.shuffle(participantList);

        for (int i = 0; i < participantList.size(); i++) {
            Participant participant = participantList.get(i);

            Participant recipient = participantList.get((i + 1) % participantList.size());
            participant.setRecipientId(recipient.getChatId());
            participant.setRecipientUsername(recipient.getUsername());
        }

        for (Participant participant : participantList) {
            postgresSQLParticipantPersistanse.update(participant);
        }
    }
}
