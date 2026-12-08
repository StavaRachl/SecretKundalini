package ru.stavarachi.bootstrap;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.stavarachi.database.DatabaseManager;
import ru.stavarachi.handler.CommandHandler;
import ru.stavarachi.persistance.PostgresSQLParticipantPersistanse;
import ru.stavarachi.sender.TelegramMessageSender;
import ru.stavarachi.service.ParticipantService;

public class BotApplication extends TelegramLongPollingBot {
    private final String username;

    private final DatabaseManager databaseManager = new DatabaseManager();
    private final TelegramMessageSender sender = new TelegramMessageSender();

    private final PostgresSQLParticipantPersistanse postgresSQLParticipantPersistanse = new PostgresSQLParticipantPersistanse(databaseManager);
    private final ParticipantService participantService = new ParticipantService(postgresSQLParticipantPersistanse);

    private final CommandHandler commandHandler = new CommandHandler(sender, participantService);

    public BotApplication(String token, String username) {
        super(token);

        this.username = username;
    }

    @Override
    public void onUpdateReceived(Update update) {
        commandHandler.handle(update, this);
    }

    @Override
    public String getBotUsername() {
        return username;
    }
}
