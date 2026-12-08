package ru.stavarachi.handler;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import ru.stavarachi.domain.Participant;
import ru.stavarachi.sender.TelegramMessageSender;
import ru.stavarachi.service.ParticipantService;

public class CommandHandler {
    private final TelegramMessageSender sender;

    private final ParticipantService participantService;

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
                case "/start" -> {sender.sendMessage(bot, chatId, "Приветствую в боте тайный кундалини, здесь вы получите имя человека которому будете дарить подарок. Для участия введите команду /reg (ВАШЕ ИМЯ)");}
                case "/reg" -> {
                    if (commandSplit.length < 2) {
                        sender.sendMessage(bot, chatId, "Неверный вид команды! /reg (ВАШЕ ИМЯ)");
                        return;
                    }

                    Participant participant = new Participant(chatId, commandSplit[1], null, null, true);
                    participantService.save(participant);
                    sender.sendMessage(bot, chatId, "Вы записались на участие");
                }
                case "/ready" -> {
                    participantService.update();
                }
                case "/help" -> {}
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }
}
