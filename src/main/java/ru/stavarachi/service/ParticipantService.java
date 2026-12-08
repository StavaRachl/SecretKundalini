package ru.stavarachi.service;

import org.jetbrains.annotations.NotNull;
import ru.stavarachi.domain.Participant;
import ru.stavarachi.persistance.PostgresSQLParticipantPersistanse;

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

        for (Participant participant : participantList) {
            Participant player = getParticipant(participantList, participant);

            participant.setRecipientId(player.getChatId());
            participant.setRecipientUsername(player.getUsername());

            Participant target = participantList.stream()
                    .filter(p -> p.equals(player))
                    .findFirst()
                    .orElse(null);

            target.setFree(false);
        }

        for (Participant participant : participantList) {
            postgresSQLParticipantPersistanse.update(participant);
        }
    }

    public Participant getParticipant(@NotNull List<Participant> participantList, @NotNull Participant targetPlayer) {
        Participant participant = participantList.get(
                ThreadLocalRandom
                        .current()
                        .nextInt(participantList.size())
        );

        if (participant.getUsername().equals(targetPlayer.getUsername()) || !participant.isFree()) {
            getParticipant(participantList, targetPlayer);
        }

        return participant;
    }
}
