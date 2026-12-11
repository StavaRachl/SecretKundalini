package ru.stavarachi.handler;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.stavarachi.config.DotEnvLoader;
import ru.stavarachi.domain.Participant;
import ru.stavarachi.sender.TelegramMessageSender;
import ru.stavarachi.service.ParticipantService;

import java.util.List;

public class CommandHandler {
    private final TelegramMessageSender sender;

    private final ParticipantService participantService;
    private static final Long ADMIN_ID = DotEnvLoader.getAdminId();

    public CommandHandler(TelegramMessageSender sender, ParticipantService participantService) {
        this.sender = sender;
        this.participantService = participantService;
    }

    public void handle(Update update, TelegramLongPollingBot bot) {
        try {
            Message message = update.getMessage();
            String text = message.getText();

            Long chatId = message.getChatId();

            String[] commandSplit = text.split(" ", 2);

            String cmd = commandSplit[0];

            switch (cmd) {
                case "/start" -> {sender.sendMessage(bot, chatId, "🖐️Приветствую в боте тайный кундалини, здесь вы получите имя человека которому будете дарить подарок. Для участия введите команду /reg (ВАШЕ ИМЯ)");}
                case "/reg" -> {
                    if (commandSplit.length < 2) {
                        sender.sendMessage(bot, chatId, "❌Неверный вид команды! /reg (ВАШЕ ИМЯ)");
                        return;
                    }

                    Participant participant = new Participant(chatId, commandSplit[1], null, null);
                    participantService.save(participant);
                    sender.sendMessage(bot, chatId, "✅Вы записались на участие");
                }
                case "/ready" -> {
                    if (chatId.equals(ADMIN_ID)) {
                        sender.sendMessage(bot, chatId, "⚙️Распределяю участников...");

                        participantService.update();

                        Thread.sleep(2000);

                        List<Participant> participantList = participantService.getAll();

                        for (Participant participant : participantList) {
                            sender.sendMessage(bot, participant.getChatId(), "🎁Вы дарите подарок пользователю - " + participant.getRecipientUsername());
                        }
                    } else {
                        sender.sendMessage(bot, chatId, "❌У вас недостаточно прав!");
                    }
                }
                default -> {}
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }
}
