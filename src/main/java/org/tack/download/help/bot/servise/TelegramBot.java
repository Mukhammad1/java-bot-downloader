
package org.tack.download.help.bot.servise;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.tack.download.help.bot.config.BotConfig;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.interfaces.LongPollingUpdateConsumer;
import org.telegram.telegrambots.longpolling.starter.SpringLongPollingBot;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Slf4j
@Component
public class TelegramBot implements SpringLongPollingBot, LongPollingSingleThreadUpdateConsumer {

    private final BotConfig config;
    private final TelegramClient telegramClient;

    public TelegramBot(BotConfig config) {
        this.config = config;
        this.telegramClient = new OkHttpTelegramClient(config.getToken());
    }

    @Override
    public String getBotToken() {
        return config.getToken();
    }

    @Override
    public LongPollingUpdateConsumer getUpdatesConsumer() {
        return this;
    }

    @Override
    public void consume(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            switch (messageText) {
                case "/start":
                    startCommandReceived(chatId, update.getMessage().getChat().getFirstName());
                    break;

                case "/DownForYoutube":
                    break;

                default:
                    sendMessage(chatId, "Извините, эта команда мне не известна");
            }
        }
    }

    private void startCommandReceived(long chatId, String name) {
        String answer1 = "Привет " + name + ", рад приветствовать вас!";
        String answer2 = "Список команд: \n"
                + "/DownForYoutube \n"
                + "/DownForTikTok \n"
                + "/DownForInsta";

        log.info("Replied to user " + name);

        sendMessage(chatId, answer1);
        sendMessage(chatId, answer2);
    }

    private void sendMessage(long chatId, String textToSend) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(textToSend)
                .build();

        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            log.error("Error occurred: " + e.getMessage());
        }
    }
}
