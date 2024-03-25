package org.tack.download.help.bot.servise;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.tack.download.help.bot.config.BotConfig;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
@Slf4j
@Component
public class TelegramBot extends TelegramLongPollingBot {
    final BotConfig config;

    public TelegramBot(BotConfig config) {
        this.config = config;
    }

    @Override
    public String getBotUsername() {
        return config.getBotName();
    }

    @Override
    public String getBotToken() {
        return config.getToken();
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            switch (messageText) {
                case "/start":

                    startCommandReseived(chatId, update.getMessage().getChat().getFirstName());
                    break;
                case "/DownForYoutube":


                    break;


                default:
                    sendMessage(chatId, "Извините, эта команда мне не известна");
            }
        }

    }

    private void startCommandReseived(long chatId, String name) {
        String an1 = ("Привет " + name + ", рад приветствовать вас!");
        String an2 = ("Список команд: \n" + "/DownForYoutube \n" + "/DownForTikTok \n" + "/DownForInsta");
        log.info("Replied to user" + name);
        sendMessage(chatId, an1);
        sendMessage(chatId, an2);

    }


    private void sendMessage(long chatId, String textToSend) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(textToSend);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            log.error("Error occurred: " + e.getMessage());
        }
    }
}